package lab6Proyecto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

@DisplayName("Pruebas para la clase Appointment")
public class AppointmentTest {
    
    private Appointment appointment;
    
    @BeforeEach
    void setUp() {
        appointment = new Appointment();
    }
    
    @Test
    @DisplayName("Debería crear una cita con valores por defecto")
    void testDefaultValues() {
        assertNotNull(appointment.getId());
        assertNotNull(appointment.getAppointmentNumber());
        assertEquals("pendiente", appointment.getStatus());
        assertNotNull(appointment.getCreatedAt());
        assertNotNull(appointment.getUpdatedAt());
    }
    
    @Test
    @DisplayName("Debería generar número de cita en formato correcto")
    void testAppointmentNumberFormat() {
        String number = appointment.getAppointmentNumber();
        assertTrue(number.startsWith("CITA-"));
        assertTrue(number.contains("-"));
    }
    
    @Test
    @DisplayName("Debería actualizar fecha de modificación al cambiar datos")
    void testUpdatedAtOnChange() throws InterruptedException {
        Date initialUpdate = appointment.getUpdatedAt();
        
        Thread.sleep(10); // Pequeña pausa para asegurar diferencia de tiempo
        
        appointment.setPatientName("Juan Pérez");
        Date afterUpdate = appointment.getUpdatedAt();
        
        assertTrue(afterUpdate.after(initialUpdate));
    }
    
    @Test
    @DisplayName("Debería validar setters y getters")
    void testSettersAndGetters() {
        // Datos de prueba
        String name = "María González";
        String email = "maria@email.com";
        String phone = "0987654321";
        Date date = new Date();
        String time = "10:30";
        String service = "Consulta General";
        
        // Establecer valores
        appointment.setPatientName(name);
        appointment.setPatientEmail(email);
        appointment.setPatientPhone(phone);
        appointment.setDate(date);
        appointment.setTime(time);
        appointment.setServiceType(service);
        appointment.setStatus("confirmada");
        
        // Verificar valores
        assertEquals(name, appointment.getPatientName());
        assertEquals(email, appointment.getPatientEmail());
        assertEquals(phone, appointment.getPatientPhone());
        assertEquals(date, appointment.getDate());
        assertEquals(time, appointment.getTime());
        assertEquals(service, appointment.getServiceType());
        assertEquals("confirmada", appointment.getStatus());
    }
    
    @Test
    @DisplayName("Debería convertir a documento MongoDB correctamente")
    void testToDocumentConversion() {
        // Configurar cita
        appointment.setPatientName("Carlos López");
        appointment.setPatientEmail("carlos@email.com");
        appointment.setDate(new Date());
        appointment.setTime("14:00");
        
        // Convertir a documento
        org.bson.Document doc = appointment.toDocument();
        
        // Verificar campos
        assertNotNull(doc);
        assertNotNull(doc.get("_id"));
        assertEquals("Carlos López", doc.getString("patientName"));
        assertEquals("carlos@email.com", doc.getString("patientEmail"));
        assertEquals("14:00", doc.getString("time"));
        assertEquals("pendiente", doc.getString("status"));
    }
    
    @Test
    @DisplayName("Debería crear cita desde documento MongoDB")
    void testFromDocumentConstructor() {
        // Crear documento de prueba
        org.bson.Document doc = new org.bson.Document();
        doc.put("patientName", "Ana Martínez");
        doc.put("patientEmail", "ana@email.com");
        doc.put("patientPhone", "0912345678");
        doc.put("date", new Date());
        doc.put("time", "09:30");
        doc.put("appointmentNumber", "CITA-20240101-1234");
        doc.put("status", "completada");
        doc.put("serviceType", "Examen Médico");
        doc.put("notes", "Primera consulta");
        doc.put("createdAt", new Date());
        doc.put("updatedAt", new Date());
        
        // Crear cita desde documento
        Appointment fromDoc = new Appointment(doc);
        
        // Verificar
        assertEquals("Ana Martínez", fromDoc.getPatientName());
        assertEquals("ana@email.com", fromDoc.getPatientEmail());
        assertEquals("0912345678", fromDoc.getPatientPhone());
        assertEquals("09:30", fromDoc.getTime());
        assertEquals("CITA-20240101-1234", fromDoc.getAppointmentNumber());
        assertEquals("completada", fromDoc.getStatus());
        assertEquals("Examen Médico", fromDoc.getServiceType());
        assertEquals("Primera consulta", fromDoc.getNotes());
    }
    
    @Test
    @DisplayName("toString debería retornar formato correcto")
    void testToString() {
        appointment.setPatientName("Pedro Gómez");
        appointment.setAppointmentNumber("CITA-20240101-9999");
        appointment.setStatus("confirmada");
        
        String result = appointment.toString();
        
        assertTrue(result.contains("CITA-20240101-9999"));
        assertTrue(result.contains("Pedro Gómez"));
        assertTrue(result.contains("confirmada"));
    }
}