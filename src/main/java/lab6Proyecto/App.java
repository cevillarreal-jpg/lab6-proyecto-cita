package lab6Proyecto;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class App extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    // Pantallas
    private WelcomeScreen welcomeScreen;
    private AppointmentCalendar calendarScreen;
    private TimeSelection timeSelectionScreen;
    private ConfirmationScreen confirmationScreen;
    private StaffDashboard staffDashboard;
    private CRUDAppointmentsPanel crudPanel; // NUEVO: Panel CRUD
    
    // Datos de la cita
    private Date selectedDate;
    private String selectedTime;
    
    // Menú
    private JMenuBar menuBar;
    
    public App() {
        setTitle("Sistema de Agendamiento de Citas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null); // Centrar en pantalla
        
        // Crear menú
        createMenuBar();
        
        // Inicializar CardLayout para cambiar entre pantallas
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Crear las pantallas con sus respectivos callbacks
        welcomeScreen = new WelcomeScreen(new Runnable() {
            @Override
            public void run() {
                handleStartBooking();
            }
        });
        
        calendarScreen = new AppointmentCalendar(new DateSelectCallback() {
            @Override
            public void onDateSelect(Date date) {
                handleDateSelect(date);
            }
        });
        
        timeSelectionScreen = new TimeSelection(
            new Runnable() {
                @Override
                public void run() {
                    handleBackToCalendar();
                }
            },
            new TimeConfirmCallback() {
                @Override
                public void onTimeConfirm(String time) {
                    handleTimeConfirm(time);
                }
            }
        );
        
        confirmationScreen = new ConfirmationScreen(new Runnable() {
            @Override
            public void run() {
                handleNewAppointment();
            }
        });
        
        staffDashboard = new StaffDashboard();
        crudPanel = new CRUDAppointmentsPanel(); // NUEVO
        
        // Agregar todas las pantallas al CardLayout con nombres únicos
        mainPanel.add(welcomeScreen, "WELCOME");
        mainPanel.add(calendarScreen, "CALENDAR");
        mainPanel.add(timeSelectionScreen, "TIME_SELECTION");
        mainPanel.add(confirmationScreen, "CONFIRMATION");
        mainPanel.add(staffDashboard, "STAFF_DASHBOARD");
        mainPanel.add(crudPanel, "CRUD_PANEL"); // NUEVO
        
        // Agregar el panel principal a la ventana
        add(mainPanel);
        
        // Mostrar pantalla inicial
        showScreen("WELCOME");
    }
    
    /**
     * Crear la barra de menú
     */
    private void createMenuBar() {
        menuBar = new JMenuBar();
        
        // Menú Principal
        JMenu mainMenu = new JMenu("Inicio");
        
        JMenuItem homeItem = new JMenuItem("🏠 Pantalla Principal");
        homeItem.addActionListener(e -> showScreen("WELCOME"));
        
        JMenuItem exitItem = new JMenuItem("🚪 Salir");
        exitItem.addActionListener(e -> System.exit(0));
        
        mainMenu.add(homeItem);
        mainMenu.addSeparator();
        mainMenu.add(exitItem);
        
        // Menú de Citas
        JMenu appointmentsMenu = new JMenu("Citas");
        
        JMenuItem newAppointmentItem = new JMenuItem("📅 Nueva Cita");
        newAppointmentItem.addActionListener(e -> handleStartBooking());
        
        JMenuItem manageAppointmentsItem = new JMenuItem("⚙️ Gestión de Citas (CRUD)");
        manageAppointmentsItem.addActionListener(e -> showCRUDPanel());
        
        JMenuItem viewCalendarItem = new JMenuItem("📅 Ver Calendario");
        viewCalendarItem.addActionListener(e -> showScreen("CALENDAR"));
        
        appointmentsMenu.add(newAppointmentItem);
        appointmentsMenu.add(manageAppointmentsItem);
        appointmentsMenu.addSeparator();
        appointmentsMenu.add(viewCalendarItem);
        
        // Menú de Personal
        JMenu staffMenu = new JMenu("Personal");
        
        JMenuItem dashboardItem = new JMenuItem("📊 Panel de Atención");
        dashboardItem.addActionListener(e -> showScreen("STAFF_DASHBOARD"));
        
        staffMenu.add(dashboardItem);
        
        // Menú de Base de Datos
        JMenu databaseMenu = new JMenu("Base de Datos");
        
        JMenuItem refreshDBItem = new JMenuItem("🔄 Refrescar Datos");
        refreshDBItem.addActionListener(e -> refreshCRUDPanel());
        
        JMenuItem dbStatusItem = new JMenuItem("📊 Estado de Conexión");
        dbStatusItem.addActionListener(e -> showDBStatus());
        
        databaseMenu.add(refreshDBItem);
        databaseMenu.add(dbStatusItem);
        
        // Menú de Ayuda
        JMenu helpMenu = new JMenu("Ayuda");
        
        JMenuItem aboutItem = new JMenuItem("ℹ️ Acerca de");
        aboutItem.addActionListener(e -> showAboutDialog());
        
        helpMenu.add(aboutItem);
        
        // Agregar todos los menús
        menuBar.add(mainMenu);
        menuBar.add(appointmentsMenu);
        menuBar.add(staffMenu);
        menuBar.add(databaseMenu);
        menuBar.add(Box.createHorizontalGlue()); // Empujar hacia la derecha
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    /**
     * Método para cambiar entre pantallas
     * @param screenName Nombre de la pantalla a mostrar
     */
    private void showScreen(String screenName) {
        cardLayout.show(mainPanel, screenName);
        revalidate();
        repaint();
    }
    
    /**
     * Maneja el inicio del proceso de reserva
     */
    private void handleStartBooking() {
        System.out.println("Iniciando proceso de reserva...");
        showScreen("CALENDAR");
    }
    
    /**
     * Maneja la selección de una fecha en el calendario
     * @param date Fecha seleccionada
     */
    private void handleDateSelect(Date date) {
        System.out.println("Fecha seleccionada: " + date);
        this.selectedDate = date;
        
        // Pasar la fecha a la pantalla de selección de horarios
        if (timeSelectionScreen != null) {
            timeSelectionScreen.setSelectedDate(date);
        }
        
        // Ir a la pantalla de selección de horarios
        showScreen("TIME_SELECTION");
    }
    
    /**
     * Maneja el regreso al calendario desde la selección de horarios
     */
    private void handleBackToCalendar() {
        System.out.println("Volviendo al calendario...");
        this.selectedDate = null;
        this.selectedTime = null;
        showScreen("CALENDAR");
    }
    
    /**
     * Maneja la confirmación de un horario seleccionado
     * @param time Horario seleccionado
     */
    private void handleTimeConfirm(String time) {
        System.out.println("Horario confirmado: " + time);
        this.selectedTime = time;
        
        // Pasar los datos a la pantalla de confirmación
        if (confirmationScreen != null) {
            confirmationScreen.setAppointmentData(selectedDate, time);
        }
        
        // Ir a la pantalla de confirmación
        showScreen("CONFIRMATION");
    }
    
    /**
     * Maneja la creación de una nueva cita
     */
    private void handleNewAppointment() {
        System.out.println("Creando nueva cita...");
        this.selectedDate = null;
        this.selectedTime = null;
        showScreen("WELCOME");
    }
    
    /**
     * Muestra el panel CRUD
     */
    private void showCRUDPanel() {
        crudPanel.refreshData();
        showScreen("CRUD_PANEL");
    }
    
    /**
     * Refresca el panel CRUD
     */
    private void refreshCRUDPanel() {
        if (crudPanel != null) {
            crudPanel.refreshData();
            JOptionPane.showMessageDialog(this,
                "Datos actualizados correctamente",
                "Actualización",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Muestra el estado de la conexión a MongoDB
     */
    private void showDBStatus() {
        MongoDBConnection db = MongoDBConnection.getInstance();
        boolean isConnected = db.isConnected();
        
        String status = isConnected ? 
            "✅ Conexión a MongoDB establecida correctamente" :
            "❌ Error de conexión a MongoDB";
        
        JOptionPane.showMessageDialog(this,
            status + "\nBase de datos: sistema_citas\nColección: citas",
            "Estado de Base de Datos",
            isConnected ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Muestra el diálogo Acerca de
     */
    private void showAboutDialog() {
        String aboutText = "Sistema de Agendamiento de Citas\n" +
                          "Versión 2.0 con MongoDB\n" +
                          "Desarrollado para Laboratorio 6\n\n" +
                          "Funcionalidades:\n" +
                          "• Gestión completa de citas (CRUD)\n" +
                          "• Calendario interactivo\n" +
                          "• Selección de horarios\n" +
                          "• Confirmación de citas\n" +
                          "• Panel de personal\n" +
                          "• Base de datos MongoDB\n\n" +
                          "© 2024 - Todos los derechos reservados";
        
        JOptionPane.showMessageDialog(this,
            aboutText,
            "Acerca del Sistema",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Método para mostrar el panel del personal (si se necesita)
     */
    public void showStaffDashboard() {
        showScreen("STAFF_DASHBOARD");
    }
    
    /**
     * Interfaz para el callback de selección de fecha
     */
    @FunctionalInterface
    public interface DateSelectCallback {
        void onDateSelect(Date date);
    }
    
    /**
     * Interfaz para el callback de confirmación de horario
     */
    @FunctionalInterface
    public interface TimeConfirmCallback {
        void onTimeConfirm(String time);
    }
    
    /**
     * Método principal para probar la aplicación
     */
    public static void main(String[] args) {
        // Usar invokeLater para asegurar que la GUI se cree en el EDT
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    // Establecer el look and feel del sistema
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
                // Crear y mostrar la ventana principal
                App app = new App();
                app.setVisible(true);
                
                // Mensaje de consola
                System.out.println("Sistema de Agendamiento de Citas iniciado");
                System.out.println("=========================================");
                System.out.println("Versión 2.0 con MongoDB CRUD");
                System.out.println("Base de datos: sistema_citas");
                
                // Verificar conexión a MongoDB
                MongoDBConnection db = MongoDBConnection.getInstance();
                if (db.isConnected()) {
                    System.out.println("✅ Conexión a MongoDB establecida");
                } else {
                    System.out.println("⚠️  Advertencia: Problema con conexión a MongoDB");
                    System.out.println("Por favor, asegúrese de que MongoDB esté corriendo en localhost:27017");
                }
                System.out.println("=========================================");
            }
        });
    }
    
    // Métodos getter para acceder a los datos si es necesario
    
    public Date getSelectedDate() {
        return selectedDate;
    }
    
    public String getSelectedTime() {
        return selectedTime;
    }
    
    public WelcomeScreen getWelcomeScreen() {
        return welcomeScreen;
    }
    
    public AppointmentCalendar getCalendarScreen() {
        return calendarScreen;
    }
    
    public TimeSelection getTimeSelectionScreen() {
        return timeSelectionScreen;
    }
    
    public ConfirmationScreen getConfirmationScreen() {
        return confirmationScreen;
    }
    
    public StaffDashboard getStaffDashboard() {
        return staffDashboard;
    }
    
    public CRUDAppointmentsPanel getCrudPanel() {
        return crudPanel;
    }
}