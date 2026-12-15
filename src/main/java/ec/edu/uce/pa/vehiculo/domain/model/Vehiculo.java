package ec.edu.uce.pa.vehiculo.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculos")
public class Vehiculo {

  @Id
  @Column(name = "vehi_id")
  @SequenceGenerator(name = "vehi_seq", sequenceName = "vehi_seq_db", allocationSize = 1)
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "vehi_seq")
  private Integer id;

  @Column(name = "vehi_placa")
  private String placa;

  @Column(name = "vehi_marca")
  private String marca;

  @Column(name = "vehi_precio")
  private Double precio;

  @Column(name = "vehi_año_fabricacion")
  private Integer añoFabricacion;

  @Column(name = "vehi_fecha_registro")
  private LocalDateTime fechaRegistro;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getPlaca() {
    return placa;
  }

  public void setPlaca(String placa) {
    this.placa = placa;
  }

  public String getMarca() {
    return marca;
  }

  public void setMarca(String marca) {
    this.marca = marca;
  }

  public Double getPrecio() {
    return precio;
  }

  public void setPrecio(Double precio) {
    this.precio = precio;
  }

  public Integer getAñoFabricacion() {
    return añoFabricacion;
  }

  public void setAñoFabricacion(Integer añoFabricacion) {
    this.añoFabricacion = añoFabricacion;
  }

  public LocalDateTime getFechaRegistro() {
    return fechaRegistro;
  }

  public void setFechaRegistro(LocalDateTime fechaRegistro) {
    this.fechaRegistro = fechaRegistro;
  }

  @Override
  public String toString() {
    return "Vehiculo [id=" + id + ", placa=" + placa + ", marca=" + marca + ", precio=" + precio
        + ", añoFabricacion=" + añoFabricacion + ", fechaRegistro=" + fechaRegistro + "]";
  }

}
