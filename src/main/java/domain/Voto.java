package domain;

import java.io.Serializable;
import javax.persistence.*;

@Entity
public class Voto implements Serializable {
    
    @Id
    @GeneratedValue
    private Integer id;
    
    @ManyToOne
    private Persona candidatoVotado;
    
    @ManyToOne
    private Votacion votacion; 

    public Voto() {
        super();
    }
    
    public Voto(Persona p, Votacion v) {
        this.candidatoVotado = p;
        this.votacion = v;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Persona getCandidatoVotado() { return candidatoVotado; }
    public void setCandidatoVotado(Persona candidatoVotado) { this.candidatoVotado = candidatoVotado; }

    public Votacion getVotacion() { return votacion; }
    public void setVotacion(Votacion votacion) { this.votacion = votacion; }
}