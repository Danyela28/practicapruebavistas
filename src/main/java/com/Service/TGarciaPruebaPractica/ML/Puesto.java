
package com.Service.TGarciaPruebaPractica.ML;


public class Puesto {
    
    private int IdPuesto;
    private String NombreP;
    
    public Puesto(){}
    
    public Puesto(int idPuesto, String nombreP){
        this.IdPuesto = idPuesto;
        this.NombreP = nombreP;
    }


    public int getIdPuesto() {
        return IdPuesto;
    }

    public void setIdPuesto(int IdPuesto) {
        this.IdPuesto = IdPuesto;
    }

    public String getNombreP() {
        return NombreP;
    }

    public void setNombreP(String NombreP) {
        this.NombreP = NombreP;
    }
    
}
