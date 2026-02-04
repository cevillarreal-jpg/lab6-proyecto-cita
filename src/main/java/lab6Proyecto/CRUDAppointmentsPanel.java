package lab6Proyecto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class CRUDAppointmentsPanel extends JPanel {
    private JTable appointmentsTable;
    private DefaultTableModel tableModel;
    private JButton btnAdd, btnEdit, btnDelete, btnRefresh, btnSearch;
    private JTextField txtSearch;
    private JComboBox<String> cmbFilterStatus;
    private AppointmentDAO appointmentDAO;
    private JLabel lblStats;
    
    // Formatos de fecha
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
    
    public CRUDAppointmentsPanel() {
        this.appointmentDAO = new AppointmentDAO();
        initializeUI();
        loadAppointments();
        updateStats();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));
        
        // Panel superior con controles
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Título
        JLabel titleLabel = new JLabel("Gestión de Citas - CRUD");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(0, 100, 0));
        
        // Panel de búsqueda
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setBackground(Color.WHITE);
        
        txtSearch = new JTextField(20);
        txtSearch.setToolTipText("Buscar por nombre de paciente");
        
        btnSearch = createButton("🔍 Buscar", new Color(70, 130, 180));
        btnSearch.addActionListener(e -> searchAppointments());
        
        // Filtro por estado
        JLabel filterLabel = new JLabel("Filtrar por estado:");
        filterLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
        cmbFilterStatus = new JComboBox<>(new String[]{"Todos", "pendiente", "confirmada", "completada", "cancelada"});
        cmbFilterStatus.addActionListener(e -> filterByStatus());
        
        searchPanel.add(new JLabel("Buscar:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(filterLabel);
        searchPanel.add(cmbFilterStatus);
        
        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(searchPanel, BorderLayout.EAST);
        
        // Panel de estadísticas
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        statsPanel.setBackground(new Color(240, 248, 255));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        
        lblStats = new JLabel();
        lblStats.setFont(new Font("Arial", Font.PLAIN, 12));
        lblStats.setForeground(Color.DARK_GRAY);
        statsPanel.add(lblStats);
        
        // Panel central con tabla
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Crear tabla
        String[] columns = {"ID", "Número", "Paciente", "Email", "Teléfono", 
                           "Fecha", "Hora", "Estado", "Servicio", "Creado", "Actualizado"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tabla no editable directamente
            }
        };
        
        appointmentsTable = new JTable(tableModel);
        appointmentsTable.setRowHeight(30);
        appointmentsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        appointmentsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        // Sorter para la tabla
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        appointmentsTable.setRowSorter(sorter);
        
        // Permitir ordenar por columnas
        for (int i = 0; i < tableModel.getColumnCount(); i++) {
            sorter.setSortable(i, true);
        }
        
        // Panel de scroll para la tabla
        JScrollPane scrollPane = new JScrollPane(appointmentsTable);
        scrollPane.setPreferredSize(new Dimension(1200, 400));
        
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Panel de botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(new Color(250, 250, 250));
        
        btnAdd = createButton("➕ Agregar Cita", new Color(34, 139, 34));
        btnEdit = createButton("✏️ Editar Cita", new Color(255, 140, 0));
        btnDelete = createButton("🗑️ Eliminar Cita", new Color(220, 20, 60));
        btnRefresh = createButton("🔄 Actualizar", new Color(70, 130, 180));
        
        // Acciones de botones
        btnAdd.addActionListener(e -> showAddDialog());
        btnEdit.addActionListener(e -> showEditDialog());
        btnDelete.addActionListener(e -> deleteSelectedAppointment());
        btnRefresh.addActionListener(e -> refreshTable());
        
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);
        
        // Agregar componentes al panel principal
        add(topPanel, BorderLayout.NORTH);
        add(statsPanel, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Agregar listener para doble clic en tabla
        appointmentsTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showEditDialog();
                }
            }
        });
        
        // Agregar listener para Enter en búsqueda
        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    searchAppointments();
                }
            }
        });
    }
    
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    private void loadAppointments() {
        // Limpiar tabla
        tableModel.setRowCount(0);
        
        // Obtener todas las citas
        List<Appointment> appointments = appointmentDAO.getAllAppointments();
        
        // Agregar a la tabla
        for (Appointment appointment : appointments) {
            Object[] row = {
                appointment.getId(),
                appointment.getAppointmentNumber(),
                appointment.getPatientName(),
                appointment.getPatientEmail(),
                appointment.getPatientPhone(),
                dateFormat.format(appointment.getDate()),
                appointment.getTime(),
                appointment.getStatus(),
                appointment.getServiceType(),
                new SimpleDateFormat("dd/MM/yyyy HH:mm").format(appointment.getCreatedAt()),
                new SimpleDateFormat("dd/MM/yyyy HH:mm").format(appointment.getUpdatedAt())
            };
            tableModel.addRow(row);
        }
        
        updateStats();
    }
    
    private void searchAppointments() {
        String searchText = txtSearch.getText().trim();
        
        if (searchText.isEmpty()) {
            loadAppointments();
        } else {
            // Limpiar tabla
            tableModel.setRowCount(0);
            
            // Buscar por nombre
            List<Appointment> appointments = appointmentDAO.searchAppointmentsByName(searchText);
            
            // Agregar resultados a la tabla
            for (Appointment appointment : appointments) {
                Object[] row = {
                    appointment.getId(),
                    appointment.getAppointmentNumber(),
                    appointment.getPatientName(),
                    appointment.getPatientEmail(),
                    appointment.getPatientPhone(),
                    dateFormat.format(appointment.getDate()),
                    appointment.getTime(),
                    appointment.getStatus(),
                    appointment.getServiceType(),
                    new SimpleDateFormat("dd/MM/yyyy HH:mm").format(appointment.getCreatedAt()),
                    new SimpleDateFormat("dd/MM/yyyy HH:mm").format(appointment.getUpdatedAt())
                };
                tableModel.addRow(row);
            }
        }
    }
    
    private void filterByStatus() {
        String status = (String) cmbFilterStatus.getSelectedItem();
        
        if (status.equals("Todos")) {
            loadAppointments();
        } else {
            // Limpiar tabla
            tableModel.setRowCount(0);
            
            // Filtrar por estado
            List<Appointment> appointments = appointmentDAO.getAppointmentsByStatus(status);
            
            // Agregar resultados a la tabla
            for (Appointment appointment : appointments) {
                Object[] row = {
                    appointment.getId(),
                    appointment.getAppointmentNumber(),
                    appointment.getPatientName(),
                    appointment.getPatientEmail(),
                    appointment.getPatientPhone(),
                    dateFormat.format(appointment.getDate()),
                    appointment.getTime(),
                    appointment.getStatus(),
                    appointment.getServiceType(),
                    new SimpleDateFormat("dd/MM/yyyy HH:mm").format(appointment.getCreatedAt()),
                    new SimpleDateFormat("dd/MM/yyyy HH:mm").format(appointment.getUpdatedAt())
                };
                tableModel.addRow(row);
            }
        }
    }
    
    private void updateStats() {
        long total = appointmentDAO.getAllAppointments().size();
        long pendientes = appointmentDAO.countAppointmentsByStatus("pendiente");
        long confirmadas = appointmentDAO.countAppointmentsByStatus("confirmada");
        long completadas = appointmentDAO.countAppointmentsByStatus("completada");
        long canceladas = appointmentDAO.countAppointmentsByStatus("cancelada");
        
        lblStats.setText(String.format(
            "Total: %d | Pendientes: %d | Confirmadas: %d | Completadas: %d | Canceladas: %d",
            total, pendientes, confirmadas, completadas, canceladas
        ));
    }
    
    private void showAddDialog() {
        AppointmentDialog dialog = new AppointmentDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                                        "Agregar Nueva Cita", null);
        dialog.setVisible(true);
        
        if (dialog.isConfirmed()) {
            refreshTable();
        }
    }
    
    private void showEditDialog() {
        int selectedRow = appointmentsTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, seleccione una cita para editar",
                "Selección requerida",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Obtener ID de la cita seleccionada
        String appointmentId = (String) tableModel.getValueAt(selectedRow, 0);
        
        // Obtener la cita de la base de datos
        Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
        
        if (appointment != null) {
            AppointmentDialog dialog = new AppointmentDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                                            "Editar Cita", appointment);
            dialog.setVisible(true);
            
            if (dialog.isConfirmed()) {
                refreshTable();
            }
        }
    }
    
    private void deleteSelectedAppointment() {
        int selectedRow = appointmentsTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, seleccione una cita para eliminar",
                "Selección requerida",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Obtener ID de la cita seleccionada
        String appointmentId = (String) tableModel.getValueAt(selectedRow, 0);
        String appointmentNumber = (String) tableModel.getValueAt(selectedRow, 1);
        
        // Confirmar eliminación
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar la cita " + appointmentNumber + "?",
            "Confirmar Eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = appointmentDAO.deleteAppointment(appointmentId);
            
            if (success) {
                JOptionPane.showMessageDialog(this,
                    "Cita eliminada exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Error al eliminar la cita",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void refreshTable() {
        loadAppointments();
        txtSearch.setText("");
        cmbFilterStatus.setSelectedIndex(0);
    }
    
    // Método para integrar con la aplicación principal
    public void refreshData() {
        refreshTable();
    }
}