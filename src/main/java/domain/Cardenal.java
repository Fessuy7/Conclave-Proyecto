package domain;

import java.io.Serializable;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;

@Entity
public class Cardenal extends Persona implements Serializable {
    
    private String cargo;
    
    @ManyToMany(mappedBy = "participantes")
    private List<Votacion> votacionesParticipadas = new ArrayList<>();

    public Cardenal() {
        super();
    }

    public Cardenal(String nombre, Date fechaNacimiento, String cargo) {
        super(nombre, fechaNacimiento);
        this.cargo = cargo;
    }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    
    public List<Votacion> getVotacionesParticipadas() { return votacionesParticipadas; }
    public void addVotacionParticipada(Votacion v) {
        if(!this.votacionesParticipadas.contains(v)) {
            this.votacionesParticipadas.add(v);
        }
    }
}