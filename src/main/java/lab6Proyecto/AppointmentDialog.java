package lab6Proyecto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AppointmentDialog extends JDialog {
    private JTextField txtPatientName, txtPatientEmail, txtPatientPhone, txtTime;
    private JComboBox<String> cmbStatus, cmbServiceType;
    private JTextArea txtNotes;
    private JSpinner spnDate;
    private JButton btnSave, btnCancel;
    
    private Appointment appointment;
    private boolean confirmed = false;
    private AppointmentDAO appointmentDAO;
    
    public AppointmentDialog(JFrame parent, String title, Appointment appointment) {
        super(parent, title, true);
        this.appointment = appointment;
        this.appointmentDAO = new AppointmentDAO();
        
        initializeUI();
        pack();
        setLocationRelativeTo(parent);
        
        if (appointment != null) {
            loadAppointmentData();
        }
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(600, 500));
        
        // Panel principal
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Nombre del paciente
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Nombre del Paciente *:"), gbc);
        
        txtPatientName = new JTextField(20);
        gbc.gridx = 1; gbc.gridy = 0;
        mainPanel.add(txtPatientName, gbc);
        
        // Email del paciente
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Email:"), gbc);
        
        txtPatientEmail = new JTextField(20);
        gbc.gridx = 1; gbc.gridy = 1;
        mainPanel.add(txtPatientEmail, gbc);
        
        // Teléfono del paciente
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("Teléfono:"), gbc);
        
        txtPatientPhone = new JTextField(20);
        gbc.gridx = 1; gbc.gridy = 2;
        mainPanel.add(txtPatientPhone, gbc);
        
        // Fecha
        gbc.gridx = 0; gbc.gridy = 3;
        mainPanel.add(new JLabel("Fecha *:"), gbc);
        
        spnDate = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(spnDate, "dd/MM/yyyy");
        spnDate.setEditor(dateEditor);
        spnDate.setValue(new Date());
        gbc.gridx = 1; gbc.gridy = 3;
        mainPanel.add(spnDate, gbc);
        
        // Hora
        gbc.gridx = 0; gbc.gridy = 4;
        mainPanel.add(new JLabel("Hora * (HH:mm):"), gbc);
        
        txtTime = new JTextField(10);
        txtTime.setText("09:00");
        gbc.gridx = 1; gbc.gridy = 4;
        mainPanel.add(txtTime, gbc);
        
        // Estado
        gbc.gridx = 0; gbc.gridy = 5;
        mainPanel.add(new JLabel("Estado:"), gbc);
        
        String[] statusOptions = {"pendiente", "confirmada", "completada", "cancelada"};
        cmbStatus = new JComboBox<>(statusOptions);
        gbc.gridx = 1; gbc.gridy = 5;
        mainPanel.add(cmbStatus, gbc);
        
        // Tipo de servicio
        gbc.gridx = 0; gbc.gridy = 6;
        mainPanel.add(new JLabel("Tipo de Servicio:"), gbc);
        
        String[] serviceOptions = {"Consulta General", "Examen Médico", "Tratamiento", 
                                  "Seguimiento", "Emergencia", "Otro"};
        cmbServiceType = new JComboBox<>(serviceOptions);
        gbc.gridx = 1; gbc.gridy = 6;
        mainPanel.add(cmbServiceType, gbc);
        
        // Notas
        gbc.gridx = 0; gbc.gridy = 7;
        gbc.gridheight = 2;
        mainPanel.add(new JLabel("Notas:"), gbc);
        
        txtNotes = new JTextArea(5, 20);
        txtNotes.setLineWrap(true);
        txtNotes.setWrapStyleWord(true);
        JScrollPane notesScroll = new JScrollPane(txtNotes);
        gbc.gridx = 1; gbc.gridy = 7;
        gbc.gridheight = 2;
        mainPanel.add(notesScroll, gbc);
        
        // Panel de botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        btnSave = new JButton("💾 Guardar");
        btnSave.setBackground(new Color(34, 139, 34));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        btnSave.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        btnCancel = new JButton("❌ Cancelar");
        btnCancel.setBackground(Color.LIGHT_GRAY);
        btnCancel.setForeground(Color.BLACK);
        btnCancel.setFocusPainted(false);
        btnCancel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Acciones de botones
        btnSave.addActionListener(e -> saveAppointment());
        btnCancel.addActionListener(e -> dispose());
        
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        // Agregar componentes
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Permitir cerrar con ESC
        getRootPane().registerKeyboardAction(
            e -> dispose(),
            KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
            JComponent.WHEN_IN_FOCUSED_WINDOW
        );
        
        // Enter para guardar
        getRootPane().setDefaultButton(btnSave);
    }
    
    private void loadAppointmentData() {
        txtPatientName.setText(appointment.getPatientName());
        txtPatientEmail.setText(appointment.getPatientEmail() != null ? appointment.getPatientEmail() : "");
        txtPatientPhone.setText(appointment.getPatientPhone() != null ? appointment.getPatientPhone() : "");
        
        if (appointment.getDate() != null) {
            spnDate.setValue(appointment.getDate());
        }
        
        if (appointment.getTime() != null) {
            txtTime.setText(appointment.getTime());
        }
        
        if (appointment.getStatus() != null) {
            cmbStatus.setSelectedItem(appointment.getStatus());
        }
        
        if (appointment.getServiceType() != null) {
            cmbServiceType.setSelectedItem(appointment.getServiceType());
        }
        
        if (appointment.getNotes() != null) {
            txtNotes.setText(appointment.getNotes());
        }
    }
    
    private void saveAppointment() {
        // Validar campos obligatorios
        if (txtPatientName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "El nombre del paciente es obligatorio",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE);
            txtPatientName.requestFocus();
            return;
        }
        
        if (txtTime.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "La hora es obligatoria",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE);
            txtTime.requestFocus();
            return;
        }
        
        // Validar formato de hora
        if (!txtTime.getText().matches("^([0-1]?[0-9]|2[0-3]):[0-5][0-9]$")) {
            JOptionPane.showMessageDialog(this,
                "Formato de hora inválido. Use HH:mm (ej: 09:30)",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE);
            txtTime.requestFocus();
            return;
        }
        
        try {
            if (appointment == null) {
                // Crear nueva cita
                appointment = new Appointment();
            }
            
            // Actualizar datos
            appointment.setPatientName(txtPatientName.getText().trim());
            appointment.setPatientEmail(txtPatientEmail.getText().trim());
            appointment.setPatientPhone(txtPatientPhone.getText().trim());
            appointment.setDate((Date) spnDate.getValue());
            appointment.setTime(txtTime.getText().trim());
            appointment.setStatus((String) cmbStatus.getSelectedItem());
            appointment.setServiceType((String) cmbServiceType.getSelectedItem());
            appointment.setNotes(txtNotes.getText().trim());
            
            // Verificar disponibilidad si es nueva cita
            String appointmentId = appointment.getId();
            boolean isNew = appointmentDAO.getAppointmentById(appointmentId) == null;
            
            if (isNew) {
                // Verificar disponibilidad para nueva cita
                boolean isAvailable = appointmentDAO.isTimeSlotAvailable(
                    appointment.getDate(), appointment.getTime());
                
                if (!isAvailable) {
                    int option = JOptionPane.showConfirmDialog(this,
                        "El horario seleccionado ya está ocupado. ¿Desea continuar de todas formas?",
                        "Horario no disponible",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);
                    
                    if (option != JOptionPane.YES_OPTION) {
                        return;
                    }
                }
            }
            
            // Guardar en la base de datos
            boolean success;
            if (isNew) {
                String id = appointmentDAO.createAppointment(appointment);
                success = id != null;
            } else {
                success = appointmentDAO.updateAppointment(appointment);
            }
            
            if (success) {
                JOptionPane.showMessageDialog(this,
                    "Cita guardada exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
                confirmed = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Error al guardar la cita",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    public boolean isConfirmed() {
        return confirmed;
    }
}