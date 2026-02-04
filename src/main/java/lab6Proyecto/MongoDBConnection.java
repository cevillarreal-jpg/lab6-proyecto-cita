package lab6Proyecto;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class MongoDBConnection {
    private static MongoDBConnection instance;
    private MongoClient mongoClient;
    private MongoDatabase database;
    
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "sistema_citas";
    private static final String APPOINTMENTS_COLLECTION = "citas";
    private static final String USERS_COLLECTION = "usuarios";
    
    private MongoDBConnection() {
        try {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            database = mongoClient.getDatabase(DATABASE_NAME);
            System.out.println("Conexión a MongoDB establecida exitosamente");
            
            // Crear índices si no existen
            createIndexes();
        } catch (Exception e) {
            System.err.println("Error al conectar a MongoDB: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static synchronized MongoDBConnection getInstance() {
        if (instance == null) {
            instance = new MongoDBConnection();
        }
        return instance;
    }
    
    private void createIndexes() {
        try {
            // Índice para citas por fecha
            database.getCollection(APPOINTMENTS_COLLECTION)
                .createIndex(new Document("fecha", 1));
            
            // Índice para citas por estado
            database.getCollection(APPOINTMENTS_COLLECTION)
                .createIndex(new Document("estado", 1));
            
            // Índice compuesto para usuarios
            database.getCollection(USERS_COLLECTION).
            	createIndex(new Document("email", 1));
            
            System.out.println("Índices creados exitosamente");
        } catch (Exception e) {
            System.err.println("Error al crear índices: " + e.getMessage());
        }
    }
    
    public MongoCollection<Document> getAppointmentsCollection() {
        return database.getCollection(APPOINTMENTS_COLLECTION);
    }
    
    public MongoCollection<Document> getUsersCollection() {
        return database.getCollection(USERS_COLLECTION);
    }
    
    public void close() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("Conexión a MongoDB cerrada");
        }
    }
    
    public boolean isConnected() {
        try {
            // Intentar ejecutar un comando simple para verificar la conexión
            database.runCommand(new Document("ping", 1));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}