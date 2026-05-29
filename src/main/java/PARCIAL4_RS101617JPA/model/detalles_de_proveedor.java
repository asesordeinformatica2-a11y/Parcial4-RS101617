package PARCIAL4_RS101617JPA.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "detalles_de_proveedor")
public class detalles_de_proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_detalle_proveedor;

    private Double precio_compra;

    private Integer tiempo_entrega_dias;

    @ManyToOne
    @JoinColumn(name = "id_proveedor")
    private proveedores proveedor;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private productos producto;

    @Override
    public String toString() {
        return "DetalleProveedor [id_detalle_proveedor=" + id_detalle_proveedor
                + ", precio_compra=" + precio_compra
                + ", tiempo_entrega_dias=" + tiempo_entrega_dias
                + ", proveedor=" + proveedor
                + ", producto=" + producto + "]";
    }

    public Integer getId_detalle_proveedor() {
        return id_detalle_proveedor;
    }

    public void setId_detalle_proveedor(Integer id_detalle_proveedor) {
        this.id_detalle_proveedor = id_detalle_proveedor;
    }

    public Double getPrecio_compra() {
        return precio_compra;
    }

    public void setPrecio_compra(Double precio_compra) {
        this.precio_compra = precio_compra;
    }

    public Integer getTiempo_entrega_dias() {
        return tiempo_entrega_dias;
    }

    public void setTiempo_entrega_dias(Integer tiempo_entrega_dias) {
        this.tiempo_entrega_dias = tiempo_entrega_dias;
    }

    public proveedores getProveedor() {
        return proveedor;
    }

    public void setProveedor(proveedores proveedor) {
        this.proveedor = proveedor;
    }

    public productos getProducto() {
        return producto;
    }

    public void setProducto(productos producto) {
        this.producto = producto;
    }

}