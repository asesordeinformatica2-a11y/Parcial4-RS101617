package PARCIAL4_RS101617JPA.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bodegas")
public class bodegas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_bodega;

    private String nombre_bodega;

    private String ubicacion;

    private Integer capacidad_max;

    private String estado_bodega;

    @Override
    public String toString() {
        return "Bodega [id_bodega=" + id_bodega
                + ", nombre_bodega=" + nombre_bodega
                + ", ubicacion=" + ubicacion
                + ", capacidad_max=" + capacidad_max
                + ", estado_bodega=" + estado_bodega + "]";
    }

    public Integer getId_bodega() {
        return id_bodega;
    }

    public void setId_bodega(Integer id_bodega) {
        this.id_bodega = id_bodega;
    }

    public String getNombre_bodega() {
        return nombre_bodega;
    }

    public void setNombre_bodega(String nombre_bodega) {
        this.nombre_bodega = nombre_bodega;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Integer getCapacidad_max() {
        return capacidad_max;
    }

    public void setCapacidad_max(Integer capacidad_max) {
        this.capacidad_max = capacidad_max;
    }

    public String getEstado_bodega() {
        return estado_bodega;
    }

    public void setEstado_bodega(String estado_bodega) {
        this.estado_bodega = estado_bodega;
    }

}