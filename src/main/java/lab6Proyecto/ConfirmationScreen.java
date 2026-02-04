package lab6Proyecto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ConfirmationScreen extends JPanel {
    private Date appointmentDate;
    private String appointmentTime;
    private String appointmentNumber;
    private JLabel confirmationLabel;
    private JLabel dateLabel;
    private JLabel timeLabel;
    private JLabel appointmentNumberLabel;
    private JLabel[] tipLabels;
    private Runnable onNewAppointment;
    
    // Nuevas variables para evitar ClassCastException
    private JPanel dateDetailPanel;
    private JPanel timeDetailPanel;
    
    public ConfirmationScreen(Runnable onNewAppointment) {
        this.onNewAppointment = onNewAppointment;
        this.appointmentNumber = "CITA-" + (System.currentTimeMillis() % 1000000);
        this.tipLabels = new JLabel[3];
        
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        initializeUI();
    }
    
    public void setAppointmentData(Date date, String time) {
        this.appointmentDate = date;
        this.appointmentTime = time;
        updateDisplay();
    }
    
    private void initializeUI() {
        // Panel principal con scroll
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        
        // Encabezado
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(Color.WHITE);
        header.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.setMaximumSize(new Dimension(600, 200));
        
        JLabel title = new JLabel("Confirmación de Cita", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        header.add(Box.createVerticalStrut(20));
        header.add(title);
        header.add(Box.createVerticalStrut(30));
        
        // Icono de éxito
        JPanel iconPanel = new JPanel();
        iconPanel.setBackground(Color.WHITE);
        iconPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel successIcon = new JLabel("✅");
        successIcon.setFont(new Font("SansSerif", Font.PLAIN, 80));
        iconPanel.add(successIcon);
        
        // Mensaje de éxito
        JPanel messagePanel = new JPanel();
        messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.Y_AXIS));
        messagePanel.setBackground(Color.WHITE);
        messagePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        messagePanel.setMaximumSize(new Dimension(500, 150));
        
        JLabel successTitle = new JLabel("¡Cita registrada con éxito!", SwingConstants.CENTER);
        successTitle.setFont(new Font("Arial", Font.BOLD, 20));
        successTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel successMessage = new JLabel("<html><center>Tu cita ha sido confirmada. Recibirás una notificación recordatoria antes de la fecha programada.</center></html>", SwingConstants.CENTER);
        successMessage.setFont(new Font("Arial", Font.PLAIN, 14));
        successMessage.setForeground(Color.DARK_GRAY);
        successMessage.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        messagePanel.add(successTitle);
        messagePanel.add(Box.createVerticalStrut(10));
        messagePanel.add(successMessage);
        
        // Resumen de la cita
        JPanel summaryPanel = createSummaryPanel();
        summaryPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Información importante
        JPanel infoPanel = createInfoPanel();
        infoPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Botones de acción
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
        buttonsPanel.setBackground(Color.WHITE);
        buttonsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonsPanel.setMaximumSize(new Dimension(400, 150));
        
        // Botón principal
        JButton homeButton = new JButton("🏠 Volver a la pantalla principal");
        homeButton.setFont(new Font("Arial", Font.BOLD, 14));
        homeButton.setBackground(new Color(34, 139, 34));
        homeButton.setForeground(Color.WHITE);
        homeButton.setFocusPainted(false);
        homeButton.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        homeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        homeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        homeButton.setMaximumSize(new Dimension(400, 50));
        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (onNewAppointment != null) {
                    onNewAppointment.run();
                }
            }
        });
        
        // Botón secundario
        JButton newAppointmentButton = new JButton("📅 Agendar otra cita");
        newAppointmentButton.setFont(new Font("Arial", Font.BOLD, 14));
        newAppointmentButton.setBackground(Color.WHITE);
        newAppointmentButton.setForeground(Color.DARK_GRAY);
        newAppointmentButton.setFocusPainted(false);
        newAppointmentButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(10, 30, 10, 30)
        ));
        newAppointmentButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        newAppointmentButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        newAppointmentButton.setMaximumSize(new Dimension(400, 50));
        newAppointmentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (onNewAppointment != null) {
                    onNewAppointment.run();
                }
            }
        });
        
        buttonsPanel.add(homeButton);
        buttonsPanel.add(Box.createVerticalStrut(10));
        buttonsPanel.add(newAppointmentButton);
        
        // Footer
        JPanel footer = new JPanel();
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel footerText = new JLabel("¿Necesitas ayuda? Contáctanos al (123) 456-7890 o info@ejemplo.com");
        footerText.setFont(new Font("Arial", Font.PLAIN, 12));
        footerText.setForeground(Color.GRAY);
        footer.add(footerText);
        
        // Agregar todo al panel principal
        mainPanel.add(header);
        mainPanel.add(iconPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(messagePanel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(summaryPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(infoPanel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(buttonsPanel);
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(footer);
        
        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private JPanel createSummaryPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        panel.setBackground(Color.WHITE);
        panel.setMaximumSize(new Dimension(600, 400));
        
        // Título del resumen
        JLabel summaryTitle = new JLabel("Resumen de tu cita");
        summaryTitle.setFont(new Font("Arial", Font.BOLD, 18));
        summaryTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Número de confirmación
        appointmentNumberLabel = new JLabel("Número de confirmación: " + appointmentNumber);
        appointmentNumberLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        appointmentNumberLabel.setForeground(Color.GRAY);
        appointmentNumberLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(summaryTitle);
        panel.add(Box.createVerticalStrut(10));
        panel.add(appointmentNumberLabel);
        panel.add(Box.createVerticalStrut(20));
        
        // Detalles de la cita
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        detailsPanel.setBackground(Color.WHITE);
        detailsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Fecha - VERSIÓN SIMPLIFICADA
        dateDetailPanel = createDetailItem("📅", "Fecha de la cita", "Selecciona una fecha");
        detailsPanel.add(dateDetailPanel);
        detailsPanel.add(Box.createVerticalStrut(15));
        
        // Horario - VERSIÓN SIMPLIFICADA
        timeDetailPanel = createDetailItem("🕐", "Horario", "Selecciona un horario");
        detailsPanel.add(timeDetailPanel);
        detailsPanel.add(Box.createVerticalStrut(15));
        
        // Estado - VERSIÓN SIMPLIFICADA
        JPanel statusDetail = createStatusItem();
        detailsPanel.add(statusDetail);
        
        panel.add(detailsPanel);
        
        return panel;
    }
    
    private JPanel createDetailItem(String icon, String title, String value) {
        JPanel panel = new JPanel(new BorderLayout(15, 0));
        panel.setBackground(Color.WHITE);
        panel.setMaximumSize(new Dimension(550, 70));
        
        // Icono
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("SansSerif", Font.PLAIN, 24));
        iconLabel.setPreferredSize(new Dimension(50, 50));
        
        JPanel iconContainer = new JPanel();
        iconContainer.setBackground(new Color(240, 255, 240));
        iconContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        iconContainer.add(iconLabel);
        
        // Contenido
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        titleLabel.setForeground(Color.GRAY);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 16));
        valueLabel.setForeground(Color.BLACK);
        
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(valueLabel);
        
        panel.add(iconContainer, BorderLayout.WEST);
        panel.add(contentPanel, BorderLayout.CENTER);
        
        // Guardar referencia al valueLabel si es fecha u hora
        if (title.equals("Fecha de la cita")) {
            dateLabel = valueLabel;
        } else if (title.equals("Horario")) {
            timeLabel = valueLabel;
        }
        
        return panel;
    }
    
    private JPanel createStatusItem() {
        JPanel panel = new JPanel(new BorderLayout(15, 0));
        panel.setBackground(Color.WHITE);
        panel.setMaximumSize(new Dimension(550, 70));
        
        // Icono
        JLabel iconLabel = new JLabel("✅");
        iconLabel.setFont(new Font("SansSerif", Font.PLAIN, 24));
        iconLabel.setPreferredSize(new Dimension(50, 50));
        
        JPanel iconContainer = new JPanel();
        iconContainer.setBackground(new Color(240, 255, 240));
        iconContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        iconContainer.add(iconLabel);
        
        // Contenido
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel("Estado");
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        titleLabel.setForeground(Color.GRAY);
        
        // Badge de estado
        JPanel badgePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        badgePanel.setBackground(Color.WHITE);
        JLabel badge = new JLabel("Confirmada");
        badge.setFont(new Font("Arial", Font.BOLD, 12));
        badge.setForeground(new Color(0, 100, 0));
        badge.setBackground(new Color(220, 255, 220));
        badge.setOpaque(true);
        badge.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 230, 180)),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        badgePanel.add(badge);
        
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(badgePanel);
        
        panel.add(iconContainer, BorderLayout.WEST);
        panel.add(contentPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(173, 216, 230)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        panel.setBackground(new Color(240, 248, 255));
        panel.setMaximumSize(new Dimension(600, 200));
        
        JLabel title = new JLabel("Información importante");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(new Color(0, 0, 139));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(title);
        panel.add(Box.createVerticalStrut(15));
        
        // Lista de tips
        String[] tips = {
            "• Por favor, llega 10 minutos antes de tu cita",
            "• Si necesitas cancelar o reprogramar, hazlo con al menos 24 horas de anticipación",
            "• Guarda tu número de confirmación: " + appointmentNumber
        };
        
        for (int i = 0; i < tips.length; i++) {
            tipLabels[i] = new JLabel(tips[i]);
            tipLabels[i].setFont(new Font("Arial", Font.PLAIN, 13));
            tipLabels[i].setForeground(new Color(0, 0, 139));
            tipLabels[i].setAlignmentX(Component.LEFT_ALIGNMENT);
            panel.add(tipLabels[i]);
            
            if (i < tips.length - 1) {
                panel.add(Box.createVerticalStrut(8));
            }
        }
        
        return panel;
    }
    
    private void updateDisplay() {
        if (appointmentDate != null && dateLabel != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("EEEE, d 'de' MMMM 'de' yyyy");
            String dateString = sdf.format(appointmentDate);
            dateString = dateString.substring(0, 1).toUpperCase() + dateString.substring(1);
            dateLabel.setText(dateString);
        }
        
        if (appointmentTime != null && timeLabel != null) {
            timeLabel.setText(appointmentTime);
        }
        
        // Actualizar el tip con el número de confirmación
        if (tipLabels != null && tipLabels.length > 2 && tipLabels[2] != null) {
            tipLabels[2].setText("• Guarda tu número de confirmación: " + appointmentNumber);
        }
        
        revalidate();
        repaint();
    }
    
    public String getAppointmentNumber() {
        return appointmentNumber;
    }
}