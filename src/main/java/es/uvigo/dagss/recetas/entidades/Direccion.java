package es.uvigo.dagss.recetas.entidades;

import java.io.Serializable;
import jakarta.persistence.Embeddable;

@Embeddable
public class Direccion implements Serializable {

    private String domicilio;

    private String localidad;

    private String codPostal;

    private String provincia;
    
    public Direccion() {}
    
    public String getDomicilio() {
        return this.domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getLocalidad() {
        return this.localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getCodPostal() {
        return this.codPostal;
    }

    public void setCodPostal(String codPostal) {
        this.codPostal = codPostal;
    }

    public String getProvincia() {
        return this.provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }
}