package lab6Proyecto;

import javax.swing.*;
import java.awt.*;

public class WelcomeScreen extends JPanel {
    
    public WelcomeScreen(Runnable onStartBooking) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        // Encabezado
        JPanel header = new JPanel();
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
        header.setLayout(new BorderLayout());
        header.setPreferredSize(new Dimension(getWidth(), 60));
        
        JLabel title = new JLabel("Sistema de Agendamiento de Citas", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        header.add(title, BorderLayout.CENTER);
        
        // Sección central
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(50, 20, 50, 20));
        
        // Icono
        JLabel calendarIcon = new JLabel("📅", SwingConstants.CENTER);
        calendarIcon.setFont(new Font("SansSerif", Font.PLAIN, 64));
        JPanel iconPanel = new JPanel();
        iconPanel.setBackground(new Color(240, 255, 240));
        iconPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        iconPanel.add(calendarIcon);
        
        // Título y descripción
        JLabel subtitle = new JLabel("Reserva tu cita de forma fácil y rápida");
        subtitle.setFont(new Font("Arial", Font.BOLD, 24));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel description = new JLabel("<html><center>Consulta las fechas y horarios disponibles para agendar tu cita. " +
                "Selecciona el día y hora que mejor se ajuste a tus necesidades.</center></html>");
        description.setFont(new Font("Arial", Font.PLAIN, 14));
        description.setForeground(Color.DARK_GRAY);
        description.setAlignmentX(Component.CENTER_ALIGNMENT);
        description.setMaximumSize(new Dimension(400, 100));
        
        // Botón principal
        JButton startButton = new JButton("Consultar disponibilidad");
        startButton.setFont(new Font("Arial", Font.BOLD, 14));
        startButton.setBackground(new Color(34, 139, 34));
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        startButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        startButton.addActionListener(e -> {
            if (onStartBooking != null) {
                onStartBooking.run();
            }
        });
        
        // Footer
        JPanel footer = new JPanel();
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));
        JLabel footerText = new JLabel("Si tienes alguna duda, contáctanos");
        footerText.setFont(new Font("Arial", Font.PLAIN, 12));
        footerText.setForeground(Color.GRAY);
        footer.add(footerText);
        
        // Agregar componentes
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(iconPanel);
        centerPanel.add(Box.createVerticalStrut(30));
        centerPanel.add(subtitle);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(description);
        centerPanel.add(Box.createVerticalStrut(30));
        centerPanel.add(startButton);
        
        add(header, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }
}
