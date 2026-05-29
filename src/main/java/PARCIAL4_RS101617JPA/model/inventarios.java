package PARCIAL4_RS101617JPA.model;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "inventarios")
public class inventarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_inventario;

    private Integer stock_actual;

    private Integer stock_minimo;

    private Integer stock_maximo;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date last_update;

    private String comentarios;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private productos producto;

    @ManyToOne
    @JoinColumn(name = "id_bodega")
    private bodegas bodega;

    @Override
    public String toString() {
        return "Inventario [id_inventario=" + id_inventario
                + ", stock_actual=" + stock_actual
                + ", stock_minimo=" + stock_minimo
                + ", stock_maximo=" + stock_maximo
                + ", last_update=" + last_update
                + ", comentarios=" + comentarios
                + ", producto=" + producto
                + ", bodega=" + bodega + "]";
    }

    public Integer getId_inventario() {
        return id_inventario;
    }

    public void setId_inventario(Integer id_inventario) {
        this.id_inventario = id_inventario;
    }

    public Integer getStock_actual() {
        return stock_actual;
    }

    public void setStock_actual(Integer stock_actual) {
        this.stock_actual = stock_actual;
    }

    public Integer getStock_minimo() {
        return stock_minimo;
    }

    public void setStock_minimo(Integer stock_minimo) {
        this.stock_minimo = stock_minimo;
    }

    public Integer getStock_maximo() {
        return stock_maximo;
    }

    public void setStock_maximo(Integer stock_maximo) {
        this.stock_maximo = stock_maximo;
    }

    public Date getLast_update() {
        return last_update;
    }

    public void setLast_update(Date last_update) {
        this.last_update = last_update;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    public productos getProducto() {
        return producto;
    }

    public void setProducto(productos producto) {
        this.producto = producto;
    }

    public bodegas getBodega() {
        return bodega;
    }

    public void setBodega(bodegas bodega) {
        this.bodega = bodega;
    }

}