package configuration;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class ConfigXML {
	
    private String configFile = "src/main/resources/config.xml";
    private String businessLogicNode;
    private String businessLogicPort;
    private String businessLogicName;
    private static String dbFilename;
    private boolean isDatabaseInitialized;
    private boolean businessLogicLocal;
    private boolean databaseLocal;
    private String databaseNode;
    private int databasePort;
    private String user;
    private String password;
    private String locale;

    private static ConfigXML theInstance = new ConfigXML();

    private ConfigXML() {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(new File(configFile));
            doc.getDocumentElement().normalize();

            NodeList list = doc.getElementsByTagName("config");
            Element config = (Element) list.item(0);

            String value = ((Element)config.getElementsByTagName("businessLogic").item(0)).getAttribute("local");
            businessLogicLocal = value.equals("true");

            businessLogicNode = getTagValue("businessLogicNode", config);
            businessLogicPort = getTagValue("businessLogicPort", config);
            businessLogicName = getTagValue("businessLogicName", config);
            locale = getTagValue("locale", config);
            dbFilename = getTagValue("dbFilename", config);

            value = ((Element)config.getElementsByTagName("database").item(0)).getAttribute("local");
            databaseLocal = value.equals("true");
			
            String dbOpenValue = ((Element)config.getElementsByTagName("database").item(0)).getAttribute("initialize");
            isDatabaseInitialized = dbOpenValue.equals("true");

            databaseNode = getTagValue("databaseNode", config);
            databasePort = Integer.parseInt(getTagValue("databasePort", config));
            user = getTagValue("user", config);
            password = getTagValue("password", config);

            // Log limpio y directo para ver qué lee del XML
            System.out.println("ConfigXML cargado -> localBL: " + businessLogicLocal + " | localDB: " + databaseLocal + " | initDB: " + isDatabaseInitialized);
				
        } catch (Exception e) {
            System.out.println("Error leyendo el archivo: " + configFile);
            e.printStackTrace();
        }		
    }

    private static String getTagValue(String sTag, Element eElement) {
        NodeList nlList = eElement.getElementsByTagName(sTag).item(0).getChildNodes();
        Node nValue = (Node) nlList.item(0);
        return nValue.getNodeValue();
    }
	
    // Getters
    public static ConfigXML getInstance() { return theInstance; }
    public String getLocale() { return locale; }
    public int getDatabasePort() { return databasePort; }
    public String getUser() { return user; }
    public String getPassword() { return password; }
    public boolean isDatabaseLocal() { return databaseLocal; }
    public boolean isBusinessLogicLocal() { return businessLogicLocal; }
    public String getBusinessLogicNode() { return businessLogicNode; }
    public String getBusinessLogicPort() { return businessLogicPort; }
    public String getBusinessLogicName() { return businessLogicName; }
    public String getDbFilename() { return dbFilename; }
    public boolean isDatabaseInitialized() { return isDatabaseInitialized; }
    public String getDatabaseNode() { return databaseNode; }
}