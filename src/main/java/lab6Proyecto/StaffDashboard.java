package lab6Proyecto;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class StaffDashboard extends JPanel {
    private JTable appointmentsTable;
    private DefaultTableModel tableModel;
    
    public StaffDashboard() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));
        
        initializeUI();
        loadSampleData();
    }
    
    private void initializeUI() {
        // Encabezado
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
        
        JLabel title = new JLabel("Panel de Atención");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, d 'de' MMMM 'de' yyyy");
        JLabel dateLabel = new JLabel("📅 " + sdf.format(new Date()));
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        dateLabel.setForeground(Color.GRAY);
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(Color.WHITE);
        titlePanel.add(title);
        titlePanel.add(dateLabel);
        
        header.add(titlePanel, BorderLayout.WEST);
        
        // Estadísticas
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        statsPanel.setBackground(new Color(240, 240, 240));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        String[][] statsData = {
            {"Total de citas", "10", "BLACK"},
            {"Pendientes", "6", "YELLOW"},
            {"Atendidas", "2", "GREEN"}
        };
        
        for (String[] stat : statsData) {
            JPanel statPanel = new JPanel(new BorderLayout());
            statPanel.setBackground(Color.WHITE);
            Color borderColor = stat[2].equals("YELLOW") ? Color.YELLOW : 
                               stat[2].equals("GREEN") ? Color.GREEN : Color.LIGHT_GRAY;
            statPanel.setBorder(BorderFactory.createLineBorder(borderColor));
            
            JLabel statTitle = new JLabel(stat[0]);
            statTitle.setFont(new Font("Arial", Font.PLAIN, 12));
            statTitle.setForeground(Color.GRAY);
            
            JLabel statValue = new JLabel(stat[1]);
            statValue.setFont(new Font("Arial", Font.BOLD, 24));
            Color valueColor = stat[2].equals("YELLOW") ? new Color(218, 165, 32) :
                              stat[2].equals("GREEN") ? new Color(34, 139, 34) : Color.BLACK;
            statValue.setForeground(valueColor);
            
            JPanel centerPanel = new JPanel(new GridLayout(2, 1));
            centerPanel.setBackground(Color.WHITE);
            centerPanel.add(statTitle);
            centerPanel.add(statValue);
            
            statPanel.add(centerPanel, BorderLayout.CENTER);
            statsPanel.add(statPanel);
        }
        
        // Tabla de citas
        String[] columns = {"Hora", "Paciente", "N° Confirmación", "Estado", "Acciones"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4;
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return String.class;
            }
        };
        
        appointmentsTable = new JTable(tableModel);
        appointmentsTable.setRowHeight(50);
        appointmentsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(appointmentsTable);
        scrollPane.setPreferredSize(new Dimension(800, 400));
        
        add(header, BorderLayout.NORTH);
        add(statsPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);
    }
    
    private void loadSampleData() {
        Object[][] sampleData = {
            {"08:00", "María González", "CITA-001234", "Atendida", "Completada"},
            {"08:30", "Juan Pérez", "CITA-001235", "Atendida", "Completada"},
            {"09:00", "Ana Martínez", "CITA-001236", "Pendiente", "Marcar como atendida"},
            {"09:30", "Carlos López", "CITA-001237", "Pendiente", "Marcar como atendida"},
            {"10:00", "Laura Rodríguez", "CITA-001238", "Pendiente", "Marcar como atendida"}
        };
        
        for (Object[] row : sampleData) {
            tableModel.addRow(row);
        }
    }
}