package lab6Proyecto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TimeSelection extends JPanel {
    private Date selectedDate;
    private String selectedTime;
    private List<JRadioButton> timeButtons;
    private JButton continueButton;
    private JLabel dateLabel;
    private Runnable onBack;
    private App.TimeConfirmCallback onConfirm;
    private ButtonGroup timeGroup;
    
    public TimeSelection(Runnable onBack, App.TimeConfirmCallback onConfirm) {
        this.onBack = onBack;
        this.onConfirm = onConfirm;
        this.timeButtons = new ArrayList<>();
        this.timeGroup = new ButtonGroup();
        
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        initializeUI();
    }
    
    public void setSelectedDate(Date date) {
        this.selectedDate = date;
        updateDateDisplay();
    }
    
    private void initializeUI() {
        // Encabezado
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
        header.setPreferredSize(new Dimension(getWidth(), 120));
        
        // Botón volver
        JButton backButton = new JButton("← Volver al calendario");
        backButton.setFont(new Font("Arial", Font.PLAIN, 14));
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(new Color(0, 100, 0));
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (onBack != null) {
                    onBack.run();
                }
            }
        });
        
        // Título
        JLabel title = new JLabel("Horarios Disponibles", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        
        // Panel de fecha
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        datePanel.setBackground(Color.WHITE);
        JLabel dateIcon = new JLabel("📅");
        dateIcon.setFont(new Font("SansSerif", Font.PLAIN, 18));
        dateLabel = new JLabel("Selecciona una fecha primero", SwingConstants.CENTER);
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        dateLabel.setForeground(Color.GRAY);
        datePanel.add(dateIcon);
        datePanel.add(dateLabel);
        
        // Organizar header
        JPanel topHeader = new JPanel(new BorderLayout());
        topHeader.setBackground(Color.WHITE);
        topHeader.add(backButton, BorderLayout.WEST);
        topHeader.add(title, BorderLayout.CENTER);
        
        JPanel headerContainer = new JPanel(new BorderLayout());
        headerContainer.setBackground(Color.WHITE);
        headerContainer.add(topHeader, BorderLayout.NORTH);
        headerContainer.add(datePanel, BorderLayout.CENTER);
        headerContainer.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        header.add(headerContainer, BorderLayout.CENTER);
        
        // Panel de contenido principal
        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setBackground(Color.WHITE);
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        // Resumen de disponibilidad
        JPanel availabilityPanel = new JPanel();
        availabilityPanel.setBackground(new Color(240, 255, 240));
        availabilityPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 230, 200)),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        
        JLabel availabilityLabel = new JLabel("8 horarios disponibles para esta fecha", SwingConstants.CENTER);
        availabilityLabel.setFont(new Font("Arial", Font.BOLD, 14));
        availabilityLabel.setForeground(new Color(0, 100, 0));
        availabilityPanel.add(availabilityLabel);
        
        // Lista de horarios
        JPanel timesContainer = new JPanel();
        timesContainer.setLayout(new BoxLayout(timesContainer, BoxLayout.Y_AXIS));
        timesContainer.setBackground(Color.WHITE);
        timesContainer.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        // Título de la lista
        JPanel listHeader = new JPanel(new GridLayout(1, 4, 10, 0));
        listHeader.setBackground(new Color(250, 250, 250));
        listHeader.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        
        String[] headers = {"Horario", "Duración", "Estado", "Selección"};
        for (String headerText : headers) {
            JLabel headerLabel = new JLabel(headerText);
            headerLabel.setFont(new Font("Arial", Font.BOLD, 12));
            headerLabel.setForeground(new Color(100, 100, 100));
            listHeader.add(headerLabel);
        }
        
        timesContainer.add(listHeader);
        
        // Generar horarios de ejemplo
        String[][] timeSlots = {
            {"08:00", "30 min", "available"},
            {"08:30", "30 min", "available"},
            {"09:00", "30 min", "occupied"},
            {"09:30", "30 min", "available"},
            {"10:00", "30 min", "available"},
            {"10:30", "30 min", "occupied"},
            {"11:00", "30 min", "available"},
            {"11:30", "30 min", "available"},
            {"14:00", "30 min", "available"},
            {"14:30", "30 min", "available"},
            {"15:00", "30 min", "available"},
            {"15:30", "30 min", "occupied"},
            {"16:00", "30 min", "available"},
            {"16:30", "30 min", "available"},
            {"17:00", "30 min", "occupied"},
            {"17:30", "30 min", "available"},
            {"18:00", "30 min", "available"}
        };
        
        for (String[] slot : timeSlots) {
            boolean available = slot[2].equals("available");
            JPanel timeSlotPanel = createTimeSlot(slot[0], slot[1], available);
            timesContainer.add(timeSlotPanel);
            timesContainer.add(Box.createVerticalStrut(5));
        }
        
        // Panel de información de selección
        JPanel selectionInfoPanel = new JPanel();
        selectionInfoPanel.setBackground(new Color(240, 248, 255));
        selectionInfoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 220, 240)),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        selectionInfoPanel.setVisible(false);
        
        JLabel selectionInfoLabel = new JLabel("", SwingConstants.CENTER);
        selectionInfoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        selectionInfoLabel.setForeground(new Color(0, 80, 160));
        selectionInfoPanel.add(selectionInfoLabel);
        
        // Scroll pane para la lista de horarios
        JScrollPane scrollPane = new JScrollPane(timesContainer);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        // Organizar main content
        mainContent.add(availabilityPanel, BorderLayout.NORTH);
        mainContent.add(scrollPane, BorderLayout.CENTER);
        mainContent.add(selectionInfoPanel, BorderLayout.SOUTH);
        
        // Botón de continuar
        continueButton = new JButton("Selecciona un horario para continuar");
        continueButton.setFont(new Font("Arial", Font.BOLD, 16));
        continueButton.setBackground(new Color(220, 220, 220));
        continueButton.setForeground(Color.GRAY);
        continueButton.setEnabled(false);
        continueButton.setFocusPainted(false);
        continueButton.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        continueButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        continueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedTime != null && onConfirm != null) {
                    onConfirm.onTimeConfirm(selectedTime);
                }
            }
        });
        
        // Guardar referencia a selectionInfoPanel para actualizaciones
        this.putClientProperty("selectionInfoPanel", selectionInfoPanel);
        this.putClientProperty("selectionInfoLabel", selectionInfoLabel);
        
        add(header, BorderLayout.NORTH);
        add(mainContent, BorderLayout.CENTER);
        add(continueButton, BorderLayout.SOUTH);
    }
    
    private JPanel createTimeSlot(String time, String duration, boolean available) {
        JPanel panel = new JPanel(new GridLayout(1, 4, 10, 0));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
        ));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        
        // Horario
        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        timePanel.setBackground(Color.WHITE);
        JLabel clockIcon = new JLabel("🕐");
        clockIcon.setFont(new Font("SansSerif", Font.PLAIN, 16));
        JLabel timeLabel = new JLabel(time);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timeLabel.setForeground(available ? Color.BLACK : Color.GRAY);
        timePanel.add(clockIcon);
        timePanel.add(timeLabel);
        
        // Duración
        JLabel durationLabel = new JLabel(duration);
        durationLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        durationLabel.setForeground(available ? Color.DARK_GRAY : Color.GRAY);
        
        // Estado
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        statusPanel.setBackground(Color.WHITE);
        JLabel statusIcon = new JLabel(available ? "✅" : "❌");
        statusIcon.setFont(new Font("SansSerif", Font.PLAIN, 16));
        JLabel statusLabel = new JLabel(available ? "Disponible" : "Ocupado");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setForeground(available ? new Color(0, 150, 0) : Color.GRAY);
        statusPanel.add(statusIcon);
        statusPanel.add(statusLabel);
        
        // Radio button de selección
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        radioPanel.setBackground(Color.WHITE);
        
        if (available) {
            JRadioButton radioButton = new JRadioButton();
            radioButton.setBackground(Color.WHITE);
            radioButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            // Configurar ActionListener para el radio button
            radioButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    selectedTime = time;
                    updateContinueButton();
                    showSelectionInfo(time);
                }
            });
            
            timeGroup.add(radioButton);
            timeButtons.add(radioButton);
            radioPanel.add(radioButton);
            
            // Hacer todo el panel clickeable
            panel.setCursor(new Cursor(Cursor.HAND_CURSOR));
            panel.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent evt) {
                    radioButton.setSelected(true);
                    selectedTime = time;
                    updateContinueButton();
                    showSelectionInfo(time);
                }
            });
        } else {
            // Para horarios no disponibles
            radioPanel.add(new JLabel("—"));
            panel.setBackground(new Color(250, 250, 250));
        }
        
        // Agregar componentes al panel
        panel.add(timePanel);
        panel.add(durationLabel);
        panel.add(statusPanel);
        panel.add(radioPanel);
        
        return panel;
    }
    
    private void updateDateDisplay() {
        if (selectedDate != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("EEEE, d 'de' MMMM 'de' yyyy");
            String dateString = sdf.format(selectedDate);
            dateString = dateString.substring(0, 1).toUpperCase() + dateString.substring(1);
            dateLabel.setText(dateString);
        }
    }
    
    private void updateContinueButton() {
        if (selectedTime != null) {
            continueButton.setText("Continuar con el horario " + selectedTime);
            continueButton.setBackground(new Color(34, 139, 34));
            continueButton.setForeground(Color.WHITE);
            continueButton.setEnabled(true);
        } else {
            continueButton.setText("Selecciona un horario para continuar");
            continueButton.setBackground(new Color(220, 220, 220));
            continueButton.setForeground(Color.GRAY);
            continueButton.setEnabled(false);
        }
    }
    
    private void showSelectionInfo(String time) {
        JPanel selectionInfoPanel = (JPanel) getClientProperty("selectionInfoPanel");
        JLabel selectionInfoLabel = (JLabel) getClientProperty("selectionInfoLabel");
        
        if (selectionInfoPanel != null && selectionInfoLabel != null) {
            selectionInfoLabel.setText("Has seleccionado el horario de <strong>" + time + "</strong>. Haz clic en continuar para proceder.");
            selectionInfoPanel.setVisible(true);
        }
    }
    
    public String getSelectedTime() {
        return selectedTime;
    }
}