package domain;

import java.io.Serializable;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;

@Entity
public class Conclave implements Serializable {
    
    @Id @GeneratedValue
    private Integer id; 
    private Date fechaInicio;
    
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Cardenal> electores = new ArrayList<>();
    
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Votacion> votaciones = new ArrayList<>();
    
    @OneToOne(cascade = CascadeType.ALL)
    private Papa papa;

    public Conclave() {
        super();
    }

    public Conclave(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Integer getId() { return id; }
    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }
    
    public List<Cardenal> getElectores() { return electores; }
    public void setElectores(List<Cardenal> electores) { this.electores = electores; }
    
    public List<Votacion> getVotaciones() { return votaciones; }
    public void addVotacion(Votacion v) { this.votaciones.add(v); }
    
    public Papa getPapa() { return papa; }
    public void setPapa(Papa papa) { this.papa = papa; }
}