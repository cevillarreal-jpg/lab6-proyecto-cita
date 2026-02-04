package lab6Proyecto;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Usar invokeLater para asegurar que la GUI se cree en el EDT
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    // Configurar el look and feel del sistema
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
                // Crear y mostrar la aplicación
                App app = new App();
                app.setVisible(true);
                
                // Mensaje de inicio
                System.out.println("=========================================");
                System.out.println("SISTEMA DE AGENDAMIENTO DE CITAS");
                System.out.println("Versión 2.0 con MongoDB CRUD");
                System.out.println("=========================================");
                
                // Verificar conexión a MongoDB
                MongoDBConnection db = MongoDBConnection.getInstance();
                if (db.isConnected()) {
                    System.out.println("✅ Conexión a MongoDB establecida");
                    System.out.println("📊 Base de datos: sistema_citas");
                    System.out.println("📁 Colecciones: citas, usuarios");
                } else {
                    System.out.println("⚠️  Advertencia: Problema con conexión a MongoDB");
                    System.out.println("📋 Por favor, asegúrese de que MongoDB esté corriendo en localhost:27017");
                    System.out.println("🔧 Se utilizarán datos de ejemplo para demostración");
                }
                System.out.println("=========================================");
            }
        });
    }
}