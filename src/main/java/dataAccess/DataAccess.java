package dataAccess;

import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Calendar;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import configuration.ConfigXML;
import configuration.UtilDate;
import domain.Cardenal;
import domain.Conclave;
import domain.Persona;
import domain.Votacion;

public class DataAccess {
    private EntityManager db;
    private EntityManagerFactory emf;
    
    private static final String dbServerDir = "src/main/resources/db/";

    ConfigXML c = ConfigXML.getInstance();

    public DataAccess() {
        if (c.isDatabaseInitialized()) {
            String fileName = c.getDbFilename();
            if (!c.isDatabaseLocal()) fileName = dbServerDir + fileName;
            File fileToDelete = new File(fileName);
            if(fileToDelete.delete()){
                File fileToDeleteTemp = new File(fileName + "$");
                fileToDeleteTemp.delete();
            }
        }
        open();
        if (c.isDatabaseInitialized()) initializeDB();
        close();
    }
     
    public DataAccess(EntityManager db) {
        this.db = db;
    }
	
    public void initializeDB() {
        db.getTransaction().begin();
        try { 
            // Fechas de prueba para calcular la edad (80 anios limite)
            Date fechaElector = UtilDate.newDate(1955, 5, 10); 
            Date fechaJoven = UtilDate.newDate(1965, 8, 15);   
            Date fechaNoElector = UtilDate.newDate(1938, 3, 22); 
            
            // Cardenales aptos para votar
            db.persist(new Cardenal("Carlos Ruiz", fechaElector, "Arzobispo"));
            db.persist(new Cardenal("Luis Gomez", fechaElector, "Cardenal Presbitero"));
            db.persist(new Cardenal("Pedro Perez", fechaElector, "Arzobispo"));
            db.persist(new Cardenal("Juan Diaz", fechaJoven, "Obispo"));
            db.persist(new Cardenal("Miguel Sanz", fechaElector, "Arzobispo"));
            db.persist(new Cardenal("Jose Vega", fechaElector, "Secretario")); 
            db.persist(new Cardenal("Angel Soto", fechaElector, "Arzobispo"));
            db.persist(new Cardenal("David Gil", fechaJoven, "Obispo"));
            db.persist(new Cardenal("Oscar Roca", fechaElector, "Cardenal Diacono"));
            db.persist(new Cardenal("Hugo Paz", fechaElector, "Cardenal Presbitero"));
            db.persist(new Cardenal("Ivan Cruz", fechaJoven, "Arzobispo"));
            db.persist(new Cardenal("Raul Mora", fechaElector, "Obispo"));
            db.persist(new Cardenal("Alex Cano", fechaJoven, "Arzobispo"));
            
            // Cardenales excluidos por edad
            db.persist(new Cardenal("Tomas Roldan", fechaNoElector, "Cardenal Presbitero")); 
            db.persist(new Cardenal("Fidel Muro", fechaNoElector, "Decano")); 
            db.persist(new Cardenal("Ramon Arce", fechaNoElector, "Cardenal Presbitero")); 
    
            db.getTransaction().commit();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
	
    public Conclave crearConclave(Date fechaInicio) {
        try {
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.YEAR, -80);
            Date fechaLimite = cal.getTime();

            TypedQuery<Cardenal> query = db.createQuery("SELECT c FROM Cardenal c WHERE c.fechaNacimiento > :limite", Cardenal.class);
            query.setParameter("limite", fechaLimite);
            List<Cardenal> listaCardenales = query.getResultList();
            
            Conclave c = new Conclave(fechaInicio);
            c.setElectores(listaCardenales);
            
            db.getTransaction().begin();
            db.persist(c);
            db.getTransaction().commit();
            return c;
        } catch (Exception e) {
            if (db.getTransaction().isActive()) db.getTransaction().rollback();
            return null;
        }
    }

    public Votacion crearVotacion(Date horaInicio) {
        try {
            TypedQuery<Integer> query = db.createQuery("SELECT MAX(v.numeroVotacion) FROM Votacion v", Integer.class);
            Integer maxNumero = query.getSingleResult();
            
            int nuevoNumero = (maxNumero == null) ? 1 : maxNumero + 1;
            Votacion v = new Votacion(nuevoNumero, horaInicio);
            
            db.getTransaction().begin();
            db.persist(v);
            db.getTransaction().commit();
            return v;
        } catch (Exception e) {
            if (db.getTransaction().isActive()) db.getTransaction().rollback();
            return null;
        }
    }

    public boolean registrarVoto(String nombreCandidato, String idCardenal) {
        try {
            Cardenal c = db.find(Cardenal.class, idCardenal);
            if (c == null || comprobarParticipacion(c)) return false;

            TypedQuery<domain.Votacion> queryV = db.createQuery("SELECT v FROM Votacion v ORDER BY v.numeroVotacion DESC", domain.Votacion.class);
            domain.Votacion actual = queryV.getResultList().get(0);

            Persona p = db.find(Persona.class, nombreCandidato);
            if (p == null) {
                p = new Persona(nombreCandidato, null); 
                db.getTransaction().begin();
                db.persist(p);
                db.getTransaction().commit();
            }
            
            domain.Voto vo = new domain.Voto(p, actual); // Le pasamos la votación actual
            
            db.getTransaction().begin();
            vincularVotoYParticipante(vo, c);
            db.getTransaction().commit();
            return true; 
        } catch (Exception e) {
            if (db.getTransaction().isActive()) db.getTransaction().rollback();
            return false;
        }
    }

    private boolean comprobarParticipacion(Cardenal c) {
        TypedQuery<domain.Votacion> query = db.createQuery("SELECT v FROM Votacion v ORDER BY v.numeroVotacion DESC", domain.Votacion.class);
        List<domain.Votacion> resultados = query.getResultList();
        if (resultados.isEmpty()) return false;
        
        domain.Votacion actual = resultados.get(0);
        
        TypedQuery<Long> checkQuery = db.createQuery("SELECT COUNT(v) FROM Votacion v JOIN v.participantes p WHERE v = :votacion AND p = :cardenal", Long.class);
        checkQuery.setParameter("votacion", actual);
        checkQuery.setParameter("cardenal", c);
        
        return checkQuery.getSingleResult() > 0;
    }

    private void vincularVotoYParticipante(domain.Voto vo, Cardenal c) {
        TypedQuery<domain.Votacion> query = db.createQuery("SELECT v FROM Votacion v ORDER BY v.numeroVotacion DESC", domain.Votacion.class);
        domain.Votacion actual = query.getResultList().get(0);
        
        db.persist(vo); 
        actual.getParticipantes().add(c);
        c.addVotacionParticipada(actual);
        db.merge(actual); 
    }

    public void finalizarVotacion() {
        try {
            db.getTransaction().begin();
            TypedQuery<domain.Votacion> query = db.createQuery("SELECT v FROM Votacion v ORDER BY v.numeroVotacion DESC", domain.Votacion.class);
            List<domain.Votacion> resultados = query.getResultList();
            
            if (!resultados.isEmpty()) {
                domain.Votacion actual = resultados.get(0);
                actual.setHoraCierre(new Date()); 
                db.merge(actual);
            }
            db.getTransaction().commit();
        } catch (Exception e) {
            if (db.getTransaction().isActive()) db.getTransaction().rollback();
        }
    }

    public long obtenerRecuentoVotos() {
        TypedQuery<domain.Votacion> queryV = db.createQuery("SELECT v FROM Votacion v ORDER BY v.numeroVotacion DESC", domain.Votacion.class);
        if (queryV.getResultList().isEmpty()) return 0;
        domain.Votacion actual = queryV.getResultList().get(0);

        // Cuenta solo los votos de LA RONDA ACTUAL
        TypedQuery<Long> query = db.createQuery("SELECT COUNT(v) FROM domain.Voto v WHERE v.votacion = :vot", Long.class);
        query.setParameter("vot", actual);
        return query.getSingleResult();
    }

    public long obtenerTotalElectores() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.YEAR, -80);
        Date fechaLimite = cal.getTime();
        TypedQuery<Long> query = db.createQuery("SELECT COUNT(c) FROM Cardenal c WHERE c.fechaNacimiento > :limite", Long.class);
        query.setParameter("limite", fechaLimite);
        return query.getSingleResult();
    }

    public boolean sePuedeCerrarVotacion() {
        TypedQuery<domain.Votacion> query = db.createQuery("SELECT v FROM Votacion v ORDER BY v.numeroVotacion DESC", domain.Votacion.class);
        List<domain.Votacion> resultados = query.getResultList();
        if (resultados.isEmpty()) return false;
        
        domain.Votacion actual = resultados.get(0);
        long tiempoTranscurrido = new Date().getTime() - actual.getHoraInicio().getTime();
        long unaHoraEnMilisegundos = 60 * 60 * 1000;
        return tiempoTranscurrido >= unaHoraEnMilisegundos;
    }

    public void adelantarUnaHora() {
        try {
            db.getTransaction().begin();
            TypedQuery<domain.Votacion> query = db.createQuery("SELECT v FROM Votacion v ORDER BY v.numeroVotacion DESC", domain.Votacion.class);
            List<domain.Votacion> resultados = query.getResultList();
            if (!resultados.isEmpty()) {
                domain.Votacion actual = resultados.get(0);
                long nuevaHora = actual.getHoraInicio().getTime() - (60 * 60 * 1000);
                actual.setHoraInicio(new Date(nuevaHora));
                db.merge(actual); 
            }
            db.getTransaction().commit();
        } catch (Exception e) {
            if (db.getTransaction().isActive()) db.getTransaction().rollback();
        }
    }

    public List<domain.Cardenal> getCardenales() {
        TypedQuery<domain.Cardenal> query = db.createQuery("SELECT c FROM Cardenal c", domain.Cardenal.class);
        return query.getResultList();
    }

    public void open(){
        String fileName = c.getDbFilename();
        if (c.isDatabaseLocal()) {
            emf = Persistence.createEntityManagerFactory("objectdb:" + fileName);
            db = emf.createEntityManager();
        } else {
            Map<String, String> properties = new HashMap<String, String>();
            properties.put("javax.persistence.jdbc.user", c.getUser());
            properties.put("javax.persistence.jdbc.password", c.getPassword());
            emf = Persistence.createEntityManagerFactory("objectdb://" + c.getDatabaseNode() + ":" + c.getDatabasePort() + "/" + fileName, properties);
            db = emf.createEntityManager();
        }
    }

    public void close(){ db.close(); }
}