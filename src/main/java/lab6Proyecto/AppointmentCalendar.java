package lab6Proyecto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class AppointmentCalendar extends JPanel {
    private Calendar currentDate;
    private JLabel monthLabel;
    private JPanel calendarGrid;
    private List<CalendarDay> days;
    private App.DateSelectCallback onDateSelect;
    
    public AppointmentCalendar(App.DateSelectCallback onDateSelect) {
        this.onDateSelect = onDateSelect;
        this.currentDate = Calendar.getInstance();
        this.days = new ArrayList<>();
        
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        initializeUI();
        updateCalendar();
    }
    
    private void initializeUI() {
        // Encabezado
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
        header.setPreferredSize(new Dimension(getWidth(), 100));
        
        JLabel title = new JLabel("Consulta de Fechas Disponibles", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        
        JLabel subtitle = new JLabel("Selecciona una fecha para ver los horarios disponibles", SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(Color.WHITE);
        titlePanel.add(Box.createVerticalStrut(10));
        titlePanel.add(title);
        titlePanel.add(subtitle);
        titlePanel.add(Box.createVerticalStrut(10));
        
        header.add(titlePanel, BorderLayout.CENTER);
        
        // Navegación del mes
        JPanel navigationPanel = new JPanel(new BorderLayout());
        navigationPanel.setBackground(new Color(240, 240, 240));
        navigationPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JButton prevButton = createNavigationButton("← Anterior", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentDate.add(Calendar.MONTH, -1);
                updateCalendar();
            }
        });
        
        JButton nextButton = createNavigationButton("Siguiente →", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentDate.add(Calendar.MONTH, 1);
                updateCalendar();
            }
        });
        
        monthLabel = new JLabel("", SwingConstants.CENTER);
        monthLabel.setFont(new Font("Arial", Font.BOLD, 18));
        monthLabel.setForeground(new Color(0, 100, 0));
        
        navigationPanel.add(prevButton, BorderLayout.WEST);
        navigationPanel.add(monthLabel, BorderLayout.CENTER);
        navigationPanel.add(nextButton, BorderLayout.EAST);
        
        // Grid del calendario
        calendarGrid = new JPanel(new GridLayout(0, 7, 1, 1));
        calendarGrid.setBackground(Color.WHITE);
        calendarGrid.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.add(navigationPanel, BorderLayout.NORTH);
        mainPanel.add(calendarGrid, BorderLayout.CENTER);
        
        add(header, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        
        // Leyenda
        JPanel legendPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        legendPanel.setBackground(new Color(240, 240, 240));
        legendPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        // Leyenda: Disponible
        JPanel availableLegend = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        availableLegend.setBackground(new Color(240, 240, 240));
        JLabel availableColor = new JLabel("   ");
        availableColor.setOpaque(true);
        availableColor.setBackground(Color.WHITE);
        availableColor.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 0), 2));
        availableColor.setPreferredSize(new Dimension(20, 20));
        JLabel availableText = new JLabel("Con disponibilidad");
        availableText.setFont(new Font("Arial", Font.PLAIN, 12));
        availableLegend.add(availableColor);
        availableLegend.add(availableText);
        
        // Leyenda: No disponible
        JPanel unavailableLegend = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        unavailableLegend.setBackground(new Color(240, 240, 240));
        JLabel unavailableColor = new JLabel("   ");
        unavailableColor.setOpaque(true);
        unavailableColor.setBackground(new Color(240, 240, 240));
        unavailableColor.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
        unavailableColor.setPreferredSize(new Dimension(20, 20));
        JLabel unavailableText = new JLabel("Sin disponibilidad");
        unavailableText.setFont(new Font("Arial", Font.PLAIN, 12));
        unavailableLegend.add(unavailableColor);
        unavailableLegend.add(unavailableText);
        
        legendPanel.add(availableLegend);
        legendPanel.add(unavailableLegend);
        
        add(legendPanel, BorderLayout.SOUTH);
    }
    
    private JButton createNavigationButton(String text, ActionListener action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setBackground(Color.WHITE);
        button.setForeground(new Color(0, 100, 0));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(action);
        return button;
    }
    
    private void updateCalendar() {
        calendarGrid.removeAll();
        
        // Días de la semana
        String[] weekDays = {"Dom", "Lun", "Mar", "Mié", "Jue", "Vie", "Sáb"};
        for (String day : weekDays) {
            JLabel dayLabel = new JLabel(day, SwingConstants.CENTER);
            dayLabel.setFont(new Font("Arial", Font.BOLD, 12));
            dayLabel.setForeground(new Color(100, 100, 100));
            dayLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            dayLabel.setBackground(new Color(250, 250, 250));
            dayLabel.setOpaque(true);
            calendarGrid.add(dayLabel);
        }
        
        // Actualizar label del mes
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM yyyy");
        String monthYear = sdf.format(currentDate.getTime());
        monthYear = monthYear.substring(0, 1).toUpperCase() + monthYear.substring(1);
        monthLabel.setText(monthYear);
        
        // Generar días
        days.clear();
        Calendar cal = (Calendar) currentDate.clone();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        
        int firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK) - 1; // 0 = Sunday
        int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        
        // Días vacíos al inicio (mes anterior)
        for (int i = 0; i < firstDayOfWeek; i++) {
            JLabel emptyLabel = new JLabel("");
            emptyLabel.setBackground(new Color(250, 250, 250));
            emptyLabel.setOpaque(true);
            calendarGrid.add(emptyLabel);
        }
        
        // Días del mes actual
        for (int day = 1; day <= daysInMonth; day++) {
            CalendarDay calendarDay = new CalendarDay();
            calendarDay.date = day;
            calendarDay.isAvailable = day % 3 != 0; // Simulación: días múltiplos de 3 no disponibles
            calendarDay.isCurrentMonth = true;
            calendarDay.availableSlots = calendarDay.isAvailable ? (int)(Math.random() * 8) + 1 : 0;
            
            days.add(calendarDay);
            
            JButton dayButton = createDayButton(calendarDay);
            calendarGrid.add(dayButton);
        }
        
        // Rellenar días restantes (mes siguiente)
        int totalCells = 42; // 6 semanas * 7 días
        int currentCells = firstDayOfWeek + daysInMonth;
        for (int i = currentCells; i < totalCells; i++) {
            JLabel emptyLabel = new JLabel("");
            emptyLabel.setBackground(new Color(250, 250, 250));
            emptyLabel.setOpaque(true);
            calendarGrid.add(emptyLabel);
        }
        
        calendarGrid.revalidate();
        calendarGrid.repaint();
    }
    
    private JButton createDayButton(CalendarDay day) {
        JButton button = new JButton();
        button.setLayout(new BorderLayout());
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)));
        
        // Número del día
        JLabel dayNumber = new JLabel(String.valueOf(day.date), SwingConstants.CENTER);
        dayNumber.setFont(new Font("Arial", Font.BOLD, 16));
        
        // Información de cupos
        JLabel slotsLabel = new JLabel("", SwingConstants.CENTER);
        slotsLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        slotsLabel.setOpaque(true);
        
        if (day.isAvailable) {
            button.setBackground(Color.WHITE);
            dayNumber.setForeground(Color.BLACK);
            
            if (day.availableSlots > 0) {
                slotsLabel.setText(day.availableSlots + " cupo" + (day.availableSlots != 1 ? "s" : ""));
                slotsLabel.setBackground(new Color(220, 255, 220));
                slotsLabel.setForeground(new Color(0, 100, 0));
                slotsLabel.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
                
                // Hacer el botón clickeable
                button.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        selectDate(day);
                    }
                });
            }
        } else {
            button.setBackground(new Color(245, 245, 245));
            button.setEnabled(false);
            dayNumber.setForeground(Color.GRAY);
            
            slotsLabel.setText("Sin cupos");
            slotsLabel.setBackground(new Color(220, 220, 220));
            slotsLabel.setForeground(Color.GRAY);
            slotsLabel.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
        }
        
        // Configurar el layout del botón
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setOpaque(false);
        contentPanel.add(dayNumber, BorderLayout.CENTER);
        
        if (day.isAvailable || !day.isAvailable) {
            JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
            bottomPanel.setOpaque(false);
            bottomPanel.add(slotsLabel);
            contentPanel.add(bottomPanel, BorderLayout.SOUTH);
        }
        
        button.add(contentPanel, BorderLayout.CENTER);
        
        return button;
    }
    
    private void selectDate(CalendarDay day) {
        Calendar selectedCal = (Calendar) currentDate.clone();
        selectedCal.set(Calendar.DAY_OF_MONTH, day.date);
        
        // Resaltar el día seleccionado
        resetDayButtons();
        
        // Llamar al callback
        if (onDateSelect != null) {
            onDateSelect.onDateSelect(selectedCal.getTime());
        }
    }
    
    private void resetDayButtons() {
        // Este método podría usarse para resetear el estilo de todos los botones
        // cuando se selecciona uno nuevo
    }
    
    // Método para obtener la fecha actual del calendario
    public Date getCurrentDate() {
        return currentDate.getTime();
    }
    
    // Método para cambiar a un mes específico
    public void setMonth(int year, int month) {
        currentDate.set(year, month, 1);
        updateCalendar();
    }
}