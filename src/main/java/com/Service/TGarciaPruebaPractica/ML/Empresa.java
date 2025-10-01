
package com.Service.TGarciaPruebaPractica.ML;


public class Empresa {
   
    private int IdEmpresa;
    private String NombreE;
    
    public Empresa(){}
    
    public Empresa(int idEmpresa, String nombreE){
        this.IdEmpresa = idEmpresa;
        this.NombreE = nombreE;
    }
   


    public int getIdEmpresa() {
        return IdEmpresa;
    }

    public void setIdEmpresa(int IdEmpresa) {
        this.IdEmpresa = IdEmpresa;
    }

    public String getNombreE() {
        return NombreE;
    }

    public void setNombreE(String NombreE) {
        this.NombreE = NombreE;
    }
    
}
