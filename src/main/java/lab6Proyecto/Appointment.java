package lab6Proyecto;

import java.util.Date;
import java.text.SimpleDateFormat;
import org.bson.Document;
import org.bson.types.ObjectId;

public class Appointment {
    private String id;
    private String patientName;
    private String patientEmail;
    private String patientPhone;
    private Date date;
    private String time;
    private String appointmentNumber;
    private String status; // "pendiente", "confirmada", "completada", "cancelada"
    private String serviceType;
    private String notes;
    private Date createdAt;
    private Date updatedAt;
    
    public Appointment() {
        this.id = new ObjectId().toString();
        this.status = "pendiente";
        this.createdAt = new Date();
        this.updatedAt = new Date();
        this.appointmentNumber = generateAppointmentNumber();
    }
    
    private String generateAppointmentNumber() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String dateStr = sdf.format(new Date());
        String randomNum = String.valueOf((int)(Math.random() * 10000));
        return "CITA-" + dateStr + "-" + randomNum;
    }
    
    // Constructor desde Document MongoDB
    public Appointment(Document doc) {
        if (doc.getObjectId("_id") != null) {
            this.id = doc.getObjectId("_id").toString();
        }
        this.patientName = doc.getString("patientName");
        this.patientEmail = doc.getString("patientEmail");
        this.patientPhone = doc.getString("patientPhone");
        this.date = doc.getDate("date");
        this.time = doc.getString("time");
        this.appointmentNumber = doc.getString("appointmentNumber");
        this.status = doc.getString("status");
        this.serviceType = doc.getString("serviceType");
        this.notes = doc.getString("notes");
        this.createdAt = doc.getDate("createdAt");
        this.updatedAt = doc.getDate("updatedAt");
    }
    
    // Convertir a Document MongoDB
    public Document toDocument() {
        Document doc = new Document();
        if (this.id != null && !this.id.isEmpty()) {
            doc.put("_id", new ObjectId(this.id));
        }
        doc.put("patientName", this.patientName);
        doc.put("patientEmail", this.patientEmail);
        doc.put("patientPhone", this.patientPhone);
        doc.put("date", this.date);
        doc.put("time", this.time);
        doc.put("appointmentNumber", this.appointmentNumber);
        doc.put("status", this.status);
        doc.put("serviceType", this.serviceType);
        doc.put("notes", this.notes);
        doc.put("createdAt", this.createdAt);
        doc.put("updatedAt", this.updatedAt);
        return doc;
    }
    
    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { 
        this.patientName = patientName; 
        this.updatedAt = new Date();
    }
    
    public String getPatientEmail() { return patientEmail; }
    public void setPatientEmail(String patientEmail) { 
        this.patientEmail = patientEmail; 
        this.updatedAt = new Date();
    }
    
    public String getPatientPhone() { return patientPhone; }
    public void setPatientPhone(String patientPhone) { 
        this.patientPhone = patientPhone; 
        this.updatedAt = new Date();
    }
    
    public Date getDate() { return date; }
    public void setDate(Date date) { 
        this.date = date; 
        this.updatedAt = new Date();
    }
    
    public String getTime() { return time; }
    public void setTime(String time) { 
        this.time = time; 
        this.updatedAt = new Date();
    }
    
    public String getAppointmentNumber() { return appointmentNumber; }
    public void setAppointmentNumber(String appointmentNumber) { 
        this.appointmentNumber = appointmentNumber; 
    }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { 
        this.status = status; 
        this.updatedAt = new Date();
    }
    
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { 
        this.serviceType = serviceType; 
        this.updatedAt = new Date();
    }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { 
        this.notes = notes; 
        this.updatedAt = new Date();
    }
    
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    
    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }
    
    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return appointmentNumber + " - " + patientName + " - " + 
               sdf.format(date) + " " + time + " - " + status;
    }
}