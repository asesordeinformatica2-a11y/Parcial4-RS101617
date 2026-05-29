package PARCIAL4_RS101617JPA.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "productos")
public class productos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_producto;

    private String cod_producto;

    private String nombre_producto;

    private String descripcion;

    private Double precio_compra;

    private Double precio_venta;

    private String unidad_medida;

    private String estado_producto;

    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private categorias_producto categoria;

    @Override
    public String toString() {
        return "Producto [id_producto=" + id_producto
                + ", cod_producto=" + cod_producto
                + ", nombre_producto=" + nombre_producto
                + ", descripcion=" + descripcion
                + ", precio_compra=" + precio_compra
                + ", precio_venta=" + precio_venta
                + ", unidad_medida=" + unidad_medida
                + ", estado_producto=" + estado_producto
                + ", categoria=" + categoria + "]";
    }

    public Integer getId_producto() {
        return id_producto;
    }

    public void setId_producto(Integer id_producto) {
        this.id_producto = id_producto;
    }

    public String getCod_producto() {
        return cod_producto;
    }

    public void setCod_producto(String cod_producto) {
        this.cod_producto = cod_producto;
    }

    public String getNombre_producto() {
        return nombre_producto;
    }

    public void setNombre_producto(String nombre_producto) {
        this.nombre_producto = nombre_producto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio_compra() {
        return precio_compra;
    }

    public void setPrecio_compra(Double precio_compra) {
        this.precio_compra = precio_compra;
    }

    public Double getPrecio_venta() {
        return precio_venta;
    }

    public void setPrecio_venta(Double precio_venta) {
        this.precio_venta = precio_venta;
    }

    public String getUnidad_medida() {
        return unidad_medida;
    }

    public void setUnidad_medida(String unidad_medida) {
        this.unidad_medida = unidad_medida;
    }

    public String getEstado_producto() {
        return estado_producto;
    }

    public void setEstado_producto(String estado_producto) {
        this.estado_producto = estado_producto;
    }

    public categorias_producto getCategoria() {
        return categoria;
    }

    public void setCategoria(categorias_producto categoria) {
        this.categoria = categoria;
    }

}