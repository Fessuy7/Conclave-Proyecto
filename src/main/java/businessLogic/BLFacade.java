package businessLogic;

import java.util.Date;
import javax.jws.WebMethod;
import javax.jws.WebService;
import domain.Conclave;
import domain.Votacion;

@WebService
public interface BLFacade  {
	
    @WebMethod
    public Conclave crearConclave(Date fechaInicio);
    
    @WebMethod
    public Votacion abrirNuevaVotacion(Date horaInicio);
    
    // Registra el voto comprobando si el elector ya ha votado
    @WebMethod
    public boolean registrarVoto(String nombreCandidato, String idCardenal);
    
    // Cierra la ronda y devuelve Fumata blanca o negra
    @WebMethod
    public String procesarCierreVotacion();
    
    @WebMethod
    public boolean sePuedeCerrarVotacion();

    @WebMethod
    public void adelantarUnaHora();
    
    @WebMethod
    public java.util.List<domain.Cardenal> getCardenales();
	
}