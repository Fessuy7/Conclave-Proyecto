package businessLogic;

import java.util.Date;
import javax.jws.WebMethod;
import javax.jws.WebService;

import dataAccess.DataAccess;
import domain.Conclave;
import domain.Votacion;

@WebService(endpointInterface = "businessLogic.BLFacade")
public class BLFacadeImplementation implements BLFacade {
	
    DataAccess dbManager;

    public BLFacadeImplementation()  {		
        System.out.println("Creating BLFacadeImplementation instance");
        dbManager=new DataAccess();		
    }
	
    public BLFacadeImplementation(DataAccess da)  {
        System.out.println("Creating BLFacadeImplementation instance with DataAccess parameter");
        dbManager=da;		
    }

    @WebMethod
    public Conclave crearConclave(Date fechaInicio) {
        dbManager.open();
        Conclave c = dbManager.crearConclave(fechaInicio);		
        dbManager.close();
        return c;
    }
    
    @WebMethod
    public Votacion abrirNuevaVotacion(Date horaInicio) {
        dbManager.open();
        Votacion v = dbManager.crearVotacion(horaInicio);
        dbManager.close();
        return v;
    }
    
    @WebMethod
    public boolean registrarVoto(String nombreCandidato, String idCardenal) {
        dbManager.open();
        boolean exito = dbManager.registrarVoto(nombreCandidato, idCardenal);
        dbManager.close();
        return exito;
    }
    
    @WebMethod
    public String procesarCierreVotacion() {
        dbManager.open();
        dbManager.finalizarVotacion();
        
        long numVotos = dbManager.obtenerRecuentoVotos();
        long totalElectores = dbManager.obtenerTotalElectores();
        
        dbManager.close();
        
        String resultado;
        
        // Comprobamos si llega a la mayoria de 2/3
        if (numVotos < (totalElectores * 2.0 / 3.0)) {
            resultado = "Fumata negra";
        } else {
            resultado = "Fumata blanca";
        }
        
        System.out.println("Resultado: " + resultado);
        return resultado;
    }
    
    @WebMethod
    public boolean sePuedeCerrarVotacion() {
        dbManager.open();
        boolean resultado = dbManager.sePuedeCerrarVotacion();
        dbManager.close();
        return resultado;
    }

    @WebMethod
    public void adelantarUnaHora() {
        dbManager.open();
        dbManager.adelantarUnaHora();
        dbManager.close();
    }
    
    @WebMethod
    public java.util.List<domain.Cardenal> getCardenales() {
        dbManager.open();
        java.util.List<domain.Cardenal> lista = dbManager.getCardenales();
        dbManager.close();
        return lista;
    }
}