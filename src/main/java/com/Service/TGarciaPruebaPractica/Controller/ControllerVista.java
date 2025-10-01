package com.Service.TGarciaPruebaPractica.Controller;

import com.Service.TGarciaPruebaPractica.ML.Empleado;
import com.Service.TGarciaPruebaPractica.ML.Empresa;
import com.Service.TGarciaPruebaPractica.ML.Puesto;
import com.Service.TGarciaPruebaPractica.ML.Result;
import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;

@Controller
@RequestMapping("empleado")
public class ControllerVista {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping
    public String Index(Model model) {

        ResponseEntity<Result<List<Empleado>>> responseEntity = restTemplate.exchange("http://localhost:8081/api/empleado",
                HttpMethod.GET,
                HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<List<Empleado>>>() {
        });
        if (responseEntity.getStatusCode() == HttpStatus.OK) {
            Result<List<Empleado>> result = responseEntity.getBody();
            if (result != null && result.correct) {
                model.addAttribute("empleados", result.object);
            } else {
                model.addAttribute("empleados", null);
            }
        }
        model.addAttribute("busqueda", new Empleado());
        return "Index";
    }

    @GetMapping("/buscar")
    public String buscar(@ModelAttribute("busqueda") Empleado busqueda, Model model) {
       
        ResponseEntity<Result<List<Empleado>>> responseEntity = restTemplate.exchange(
                "http://localhost:8081/api/empleado",
                HttpMethod.GET,
                HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<List<Empleado>>>() {
        }
        );

        List<Empleado> empleados = new ArrayList<>();
        if (responseEntity.getStatusCode() == HttpStatus.OK) {
            Result<List<Empleado>> result = responseEntity.getBody();
            if (result != null && result.correct) {
                empleados = result.object;
            }
        }

        
        String filtroEmpresa = (busqueda.getEmpresa() != null && busqueda.getEmpresa().getNombreE() != null)
                ? busqueda.getEmpresa().getNombreE().toLowerCase()
                : "";
        String filtroUser = (busqueda.getUserName() != null)
                ? busqueda.getUserName().toLowerCase()
                : "";

        
        List<Empleado> filtrados = empleados.stream()
                .filter(e -> filtroEmpresa.isEmpty()
                || (e.getEmpresa() != null && e.getEmpresa().getNombreE() != null
                && e.getEmpresa().getNombreE().toLowerCase().contains(filtroEmpresa)))
                .filter(e -> filtroUser.isEmpty()
                || (e.getUserName() != null
                && e.getUserName().toLowerCase().contains(filtroUser)))
                .toList();

        
        model.addAttribute("empleados", filtrados);
        model.addAttribute("busqueda", busqueda);

        return "Index";
    }

    @GetMapping("/action/{IdEmpleado}")
    public String Action(Model model, @PathVariable("IdEmpleado") int IdEmpleado) {

        RestTemplate restTemplate = new RestTemplate();

        // ------- Nuevo -------
        if (IdEmpleado == 0) {
            cargarCatalogos(model, restTemplate);
            model.addAttribute("empleado", new Empleado());
            return "form";

            // ------- Editar -------
        } else {
            ResponseEntity<Result<Empleado>> responseEmpleado = restTemplate.exchange(
                    "http://localhost:8081/api/empleado/" + IdEmpleado,
                    HttpMethod.GET,
                    HttpEntity.EMPTY,
                    new ParameterizedTypeReference<Result<Empleado>>() {
            }
            );

            if (responseEmpleado.getStatusCode() == HttpStatus.OK) {
                Result<Empleado> resultEmpleado = responseEmpleado.getBody();
                if (resultEmpleado != null && resultEmpleado.correct) {
                    model.addAttribute("empleado", resultEmpleado.object);
                }
            }

            cargarCatalogos(model, restTemplate);
            return "form";
        }
    }

    @PostMapping("/agregar")
    public String Save(@ModelAttribute Empleado empleado) {
        RestTemplate restTemplate = new RestTemplate();

        HttpEntity<Empleado> request = new HttpEntity<>(empleado);

        if (empleado.getIdEmpleado() == 0) {
            //agregar
            restTemplate.exchange(
                    "http://localhost:8081/api/empleado",
                    HttpMethod.POST,
                    request,
                    new ParameterizedTypeReference<Result<Empleado>>() {
            }
            );
        } else {
            // editar
            restTemplate.exchange(
                    "http://localhost:8081/api/empleado/" + empleado.getIdEmpleado(),
                    HttpMethod.PUT,
                    request,
                    new ParameterizedTypeReference<Result<Empleado>>() {
            }
            );
        }

        return "redirect:/empleado";
    }

    @GetMapping("delete/{IdEmpleado}")
    public String Delete(@PathVariable("IdEmpleado") int IdEmpleado) {

        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<Result<Empleado>> responseEmpleado = restTemplate.exchange("http://localhost:8081/api/empleado/" + IdEmpleado,
                HttpMethod.DELETE,
                HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<Empleado>>() {
        });
        if (responseEmpleado.getStatusCode() == HttpStatusCode.valueOf(200)) {
            return "redirect:/empleado";
        } else {

            System.out.println("Error al eliminar al empleado. Código de estado: " + responseEmpleado.getStatusCode());
            return "redirect:/Empleado";
        }
    }

    @GetMapping("/detail/{IdEmpleado}")
    public String Detail(Model model, @PathVariable("IdEmpleado") int IdEmpleado) {
        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<Result<Empleado>> responseEmpleado = restTemplate.exchange(
                "http://localhost:8081/api/empleado/" + IdEmpleado,
                HttpMethod.GET,
                HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<Empleado>>() {
        }
        );

        if (responseEmpleado.getStatusCode() == HttpStatus.OK) {
            Result<Empleado> resultEmpleado = responseEmpleado.getBody();
            if (resultEmpleado != null && resultEmpleado.correct) {
                model.addAttribute("empleado", resultEmpleado.object);
                return "Detail";
            }
        }

        return "redirect:/empleado";
    }

    private void cargarCatalogos(Model model, RestTemplate restTemplate) {

        ResponseEntity<Result<List<Puesto>>> responsePuestos = restTemplate.exchange(
                "http://localhost:8081/api/puesto",
                HttpMethod.GET,
                HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<List<Puesto>>>() {
        }
        );

        if (responsePuestos.getStatusCode() == HttpStatus.OK) {
            Result<List<Puesto>> resultPuestos = responsePuestos.getBody();
            if (resultPuestos != null && resultPuestos.correct) {
                model.addAttribute("puestos", resultPuestos.object);
            }
        }

        // Catálogo de Empresas
        ResponseEntity<Result<List<Empresa>>> responseEmpresas = restTemplate.exchange(
                "http://localhost:8081/api/empresa",
                HttpMethod.GET,
                HttpEntity.EMPTY,
                new ParameterizedTypeReference<Result<List<Empresa>>>() {
        }
        );

        if (responseEmpresas.getStatusCode() == HttpStatus.OK) {
            Result<List<Empresa>> resultEmpresas = responseEmpresas.getBody();
            if (resultEmpresas != null && resultEmpresas.correct) {
                model.addAttribute("empresas", resultEmpresas.object);
            }
        }
    }

}
