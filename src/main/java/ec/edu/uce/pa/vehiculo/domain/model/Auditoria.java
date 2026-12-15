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
@Table (name = "auditorias")
public class Auditoria {

    @Id 
    @Column (name = "audi_id")
    @SequenceGenerator (name = "", sequenceName = "", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "")
    private Integer id;

    @Column (name = "audi_nombre_metodo")
    private String nombreMetodo;

    @Column (name = "audi_fecha_ejecucion")
    private LocalDateTime fechaEjecucion;

    @Column (name = "audi_tiempo_ejecucion")
    private Long tiempoEjecucion;



    // GETTERS Y SETTERS
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreMetodo() {
        return nombreMetodo;
    }

    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }

    public Long getTiempoEjecucion() {
        return tiempoEjecucion;
    }

    public void setTiempoEjecucion(Long tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }

    public LocalDateTime getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(LocalDateTime fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }


    

    


}
