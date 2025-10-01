
package com.Service.TGarciaPruebaPractica.ML;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;


public class Empleado {
    
    private int IdEmpleado;
    private String Nombre;
    private String ApellidoPaterno;
    private String ApellidoMaterno;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date FechaNacimiento;
    private String Curp;
    private String Celular;
    private String UserName;
    private String CorreoEmpresa;
    private String Password;
    
    public Empresa Empresa;
    public Puesto puesto;
    
    public void setIdEmpleado(int IdEmpleado){
        this.IdEmpleado = IdEmpleado;
    }
    public int getIdEmpleado(){
        return IdEmpleado;
    }
    public void setNombre(String Nombre){
        this.Nombre =Nombre;
    }
    public String getNombre(){
        return Nombre;
    }
    public void setApellidoPaterno(String ApellidoPaterno){
        this.ApellidoPaterno = ApellidoPaterno;
    }
    public String getApellidoPaterno(){
        return ApellidoPaterno;
    }
    public void setApellidoMaterno(String ApellidoMaterno){
        this.ApellidoMaterno = ApellidoMaterno;
    }
    public String getApellidoMaterno(){
        return ApellidoMaterno;
    }
    public void setFechaNacimiento(Date FechaNacimiento){
        this.FechaNacimiento = FechaNacimiento;
    }
    public Date getFechaNacimiento(){
        return FechaNacimiento;
    }
    public void setCurp(String Curp){
        this.Curp = Curp;
    }
    public String getCurp(){
        return Curp;
    }
    public void setCelular(String Celular){
        this.Celular = Celular;
    }
    public String getCelular(){
        return Celular;
    }
    public void setUserName(String UserName){
        this.UserName = UserName;
    }
    public String getUserName(){
        return UserName;
    }
    public void setPassword(String Password){
        this.Password = Password;
    }
    public String getPassword(){
        return Password;
    } 

    public String getCorreoEmpresa() {
        return CorreoEmpresa;
    }

    public void setCorreoEmpresa(String CorreoEmpresa) {
        this.CorreoEmpresa = CorreoEmpresa;
    }

    public Empresa getEmpresa() {
        return Empresa;
    }

    public void setEmpresa(Empresa Empresa) {
        this.Empresa = Empresa;
    }

    public Puesto getPuesto() {
        return puesto;
    }

    public void setPuesto(Puesto puesto) {
        this.puesto = puesto;
    }
    
    
}
