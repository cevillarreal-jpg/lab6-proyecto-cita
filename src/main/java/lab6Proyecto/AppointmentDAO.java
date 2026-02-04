package lab6Proyecto;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AppointmentDAO {
    private final MongoCollection<Document> collection;
    
    public AppointmentDAO() {
        this.collection = MongoDBConnection.getInstance().getAppointmentsCollection();
    }
    
    // CREATE: Insertar nueva cita
    public String createAppointment(Appointment appointment) {
        try {
            Document doc = appointment.toDocument();
            InsertOneResult result = collection.insertOne(doc);
            
            if (result.getInsertedId() != null) {
                return result.getInsertedId().asObjectId().getValue().toString();
            }
            return null;
        } catch (Exception e) {
            System.err.println("Error al crear cita: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    // READ: Obtener cita por ID
    public Appointment getAppointmentById(String id) {
        try {
            Document doc = collection.find(Filters.eq("_id", new ObjectId(id))).first();
            return doc != null ? new Appointment(doc) : null;
        } catch (Exception e) {
            System.err.println("Error al obtener cita por ID: " + e.getMessage());
            return null;
        }
    }
    
    // READ: Obtener todas las citas
    public List<Appointment> getAllAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        try {
            for (Document doc : collection.find()) {
                appointments.add(new Appointment(doc));
            }
        } catch (Exception e) {
            System.err.println("Error al obtener todas las citas: " + e.getMessage());
            e.printStackTrace();
        }
        return appointments;
    }
    
    // READ: Obtener citas por fecha
    public List<Appointment> getAppointmentsByDate(Date date) {
        List<Appointment> appointments = new ArrayList<>();
        try {
            // Para buscar por fecha (sin hora)
            Bson filter = Filters.gte("date", date);
            for (Document doc : collection.find(filter)) {
                appointments.add(new Appointment(doc));
            }
        } catch (Exception e) {
            System.err.println("Error al obtener citas por fecha: " + e.getMessage());
        }
        return appointments;
    }
    
    // READ: Obtener citas por estado
    public List<Appointment> getAppointmentsByStatus(String status) {
        List<Appointment> appointments = new ArrayList<>();
        try {
            Bson filter = Filters.eq("status", status);
            for (Document doc : collection.find(filter)) {
                appointments.add(new Appointment(doc));
            }
        } catch (Exception e) {
            System.err.println("Error al obtener citas por estado: " + e.getMessage());
        }
        return appointments;
    }
    
    // READ: Buscar citas por nombre de paciente
    public List<Appointment> searchAppointmentsByName(String name) {
        List<Appointment> appointments = new ArrayList<>();
        try {
            // Búsqueda case-insensitive
            Bson filter = Filters.regex("patientName", ".*" + name + ".*", "i");
            for (Document doc : collection.find(filter)) {
                appointments.add(new Appointment(doc));
            }
        } catch (Exception e) {
            System.err.println("Error al buscar citas por nombre: " + e.getMessage());
        }
        return appointments;
    }
    
    // UPDATE: Actualizar cita
    public boolean updateAppointment(Appointment appointment) {
        try {
            Bson filter = Filters.eq("_id", new ObjectId(appointment.getId()));
            
            List<Bson> updates = new ArrayList<>();
            updates.add(Updates.set("patientName", appointment.getPatientName()));
            updates.add(Updates.set("patientEmail", appointment.getPatientEmail()));
            updates.add(Updates.set("patientPhone", appointment.getPatientPhone()));
            updates.add(Updates.set("date", appointment.getDate()));
            updates.add(Updates.set("time", appointment.getTime()));
            updates.add(Updates.set("status", appointment.getStatus()));
            updates.add(Updates.set("serviceType", appointment.getServiceType()));
            updates.add(Updates.set("notes", appointment.getNotes()));
            updates.add(Updates.set("updatedAt", new Date()));
            
            UpdateResult result = collection.updateOne(filter, Updates.combine(updates));
            return result.getModifiedCount() > 0;
        } catch (Exception e) {
            System.err.println("Error al actualizar cita: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    // UPDATE: Cambiar estado de cita
    public boolean updateAppointmentStatus(String id, String newStatus) {
        try {
            Bson filter = Filters.eq("_id", new ObjectId(id));
            Bson update = Updates.combine(
                Updates.set("status", newStatus),
                Updates.set("updatedAt", new Date())
            );
            
            UpdateResult result = collection.updateOne(filter, update);
            return result.getModifiedCount() > 0;
        } catch (Exception e) {
            System.err.println("Error al actualizar estado de cita: " + e.getMessage());
            return false;
        }
    }
    
    // DELETE: Eliminar cita
    public boolean deleteAppointment(String id) {
        try {
            Bson filter = Filters.eq("_id", new ObjectId(id));
            DeleteResult result = collection.deleteOne(filter);
            return result.getDeletedCount() > 0;
        } catch (Exception e) {
            System.err.println("Error al eliminar cita: " + e.getMessage());
            return false;
        }
    }
    
    // Método para contar citas por estado
    public long countAppointmentsByStatus(String status) {
        try {
            Bson filter = Filters.eq("status", status);
            return collection.countDocuments(filter);
        } catch (Exception e) {
            System.err.println("Error al contar citas: " + e.getMessage());
            return 0;
        }
    }
    
    // Método para verificar disponibilidad de horario
    public boolean isTimeSlotAvailable(Date date, String time) {
        try {
            Bson filter = Filters.and(
                Filters.eq("date", date),
                Filters.eq("time", time),
                Filters.ne("status", "cancelada")
            );
            
            long count = collection.countDocuments(filter);
            return count == 0;
        } catch (Exception e) {
            System.err.println("Error al verificar disponibilidad: " + e.getMessage());
            return false;
        }
    }
}