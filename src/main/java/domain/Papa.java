package domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Entity
public class Papa implements Serializable {
    
    @Id @GeneratedValue
    private Integer id;
    private String nombreEscogido;
    private Date fechaEleccion;
    private int numeroPapa;
    
    @OneToOne
    private Persona personaOriginal; 

    public Papa() {
        super();
    }

    public Papa(String nombreEscogido, Date fechaEleccion, int numeroPapa, Persona personaOriginal) {
        this.nombreEscogido = nombreEscogido;
        this.fechaEleccion = fechaEleccion;
        this.numeroPapa = numeroPapa;
        this.personaOriginal = personaOriginal;
    }

    public Integer getId() { return id; }
    public String getNombreEscogido() { return nombreEscogido; }
    public void setNombreEscogido(String nombreEscogido) { this.nombreEscogido = nombreEscogido; }
    public Date getFechaEleccion() { return fechaEleccion; }
    public void setFechaEleccion(Date fechaEleccion) { this.fechaEleccion = fechaEleccion; }
    public int getNumeroPapa() { return numeroPapa; }
    public void setNumeroPapa(int numeroPapa) { this.numeroPapa = numeroPapa; }
    public Persona getPersonaOriginal() { return personaOriginal; }
    public void setPersonaOriginal(Persona personaOriginal) { this.personaOriginal = personaOriginal; }
}