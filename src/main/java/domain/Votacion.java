package domain;

import java.io.Serializable;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;

@Entity
public class Votacion implements Serializable {
    
    @Id
    private int numeroVotacion;
    private Date horaInicio;
    private Date horaCierre;

    @ManyToMany
    private List<Cardenal> participantes = new ArrayList<>();

    public Votacion() {
        super();
    }

    public Votacion(int numeroVotacion, Date horaInicio) {
        this.numeroVotacion = numeroVotacion;
        this.horaInicio = horaInicio;
    }

    public int getNumeroVotacion() { return numeroVotacion; }
    public void setNumeroVotacion(int numeroVotacion) { this.numeroVotacion = numeroVotacion; }

    public Date getHoraInicio() { return horaInicio; }
    public void setHoraInicio(Date horaInicio) { this.horaInicio = horaInicio; }

    public Date getHoraCierre() { return horaCierre; }
    public void setHoraCierre(Date horaCierre) { this.horaCierre = horaCierre; }

    public List<Cardenal> getParticipantes() { return participantes; }
    public void setParticipantes(List<Cardenal> participantes) { this.participantes = participantes; }
}