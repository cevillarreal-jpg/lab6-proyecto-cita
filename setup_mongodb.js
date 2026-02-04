// Script para configurar MongoDB para el sistema de citas
// Ejecutar en MongoDB Shell: load('setup_mongodb.js')

print("Configurando base de datos para Sistema de Agendamiento de Citas...");

use sistema_citas;

// Crear colección de citas
db.createCollection("citas", {
  validator: {
    $jsonSchema: {
      bsonType: "object",
      required: ["patientName", "date", "time", "status", "appointmentNumber"],
      properties: {
        patientName: {
          bsonType: "string",
          description: "Nombre del paciente es requerido"
        },
        patientEmail: {
          bsonType: "string",
          description: "Email del paciente"
        },
        patientPhone: {
          bsonType: "string",
          description: "Teléfono del paciente"
        },
        date: {
          bsonType: "date",
          description: "Fecha de la cita es requerida"
        },
        time: {
          bsonType: "string",
          description: "Hora de la cita es requerida"
        },
        appointmentNumber: {
          bsonType: "string",
          description: "Número de cita es requerido"
        },
        status: {
          bsonType: "string",
          enum: ["pendiente", "confirmada", "completada", "cancelada"],
          description: "Estado de la cita es requerido"
        },
        serviceType: {
          bsonType: "string",
          description: "Tipo de servicio"
        },
        notes: {
          bsonType: "string",
          description: "Notas adicionales"
        },
        createdAt: {
          bsonType: "date",
          description: "Fecha de creación"
        },
        updatedAt: {
          bsonType: "date",
          description: "Fecha de actualización"
        }
      }
    }
  }
});

// Crear índices
db.citas.createIndex({ "date": 1 });
db.citas.createIndex({ "status": 1 });
db.citas.createIndex({ "patientName": "text" });
db.citas.createIndex({ "appointmentNumber": 1 }, { unique: true });
db.citas.createIndex({ "date": 1, "time": 1 });

print("✅ Colección 'citas' creada exitosamente");

// Crear colección de usuarios (personal)
db.createCollection("usuarios", {
  validator: {
    $jsonSchema: {
      bsonType: "object",
      required: ["username", "password", "role", "email"],
      properties: {
        username: {
          bsonType: "string",
          description: "Nombre de usuario es requerido"
        },
        password: {
          bsonType: "string",
          description: "Contraseña es requerida"
        },
        role: {
          bsonType: "string",
          enum: ["admin", "staff", "doctor"],
          description: "Rol del usuario es requerido"
        },
        email: {
          bsonType: "string",
          description: "Email es requerido"
        },
        fullName: {
          bsonType: "string",
          description: "Nombre completo"
        },
        phone: {
          bsonType: "string",
          description: "Teléfono"
        }
      }
    }
  }
});

// Crear índices para usuarios
db.usuarios.createIndex({ "username": 1 }, { unique: true });
db.usuarios.createIndex({ "email": 1 }, { unique: true });

print("✅ Colección 'usuarios' creada exitosamente");

// Insertar datos de ejemplo en citas
print("Insertando datos de ejemplo...");

const sampleAppointments = [
  {
    patientName: "María González",
    patientEmail: "maria@email.com",
    patientPhone: "0912345678",
    date: new Date("2024-12-15"),
    time: "09:00",
    appointmentNumber: "CITA-20241215-0001",
    status: "confirmada",
    serviceType: "Consulta General",
    notes: "Primera consulta anual",
    createdAt: new Date(),
    updatedAt: new Date()
  },
  {
    patientName: "Juan Pérez",
    patientEmail: "juan@email.com",
    patientPhone: "0987654321",
    date: new Date("2024-12-16"),
    time: "10:30",
    appointmentNumber: "CITA-20241216-0002",
    status: "pendiente",
    serviceType: "Examen Médico",
    notes: "Examen de sangre",
    createdAt: new Date(),
    updatedAt: new Date()
  },
  {
    patientName: "Ana Martínez",
    patientEmail: "ana@email.com",
    patientPhone: "0976543210",
    date: new Date("2024-12-17"),
    time: "14:00",
    appointmentNumber: "CITA-20241217-0003",
    status: "completada",
    serviceType: "Tratamiento",
    notes: "Seguimiento tratamiento",
    createdAt: new Date(),
    updatedAt: new Date()
  }
];

db.citas.insertMany(sampleAppointments);
print(`✅ ${sampleAppointments.length} citas de ejemplo insertadas`);

// Insertar usuarios de ejemplo
const sampleUsers = [
  {
    username: "admin",
    password: "admin123",
    role: "admin",
    email: "admin@sistema.com",
    fullName: "Administrador del Sistema",
    phone: "0999999999"
  },
  {
    username: "doctor1",
    password: "doctor123",
    role: "doctor",
    email: "doctor1@sistema.com",
    fullName: "Dr. Carlos López",
    phone: "0988888888"
  },
  {
    username: "recepcion",
    password: "recepcion123",
    role: "staff",
    email: "recepcion@sistema.com",
    fullName: "Recepcionista Principal",
    phone: "0977777777"
  }
];

db.usuarios.insertMany(sampleUsers);
print(`✅ ${sampleUsers.length} usuarios de ejemplo insertados`);

// Mostrar estadísticas
print("\n📊 ESTADÍSTICAS DE LA BASE DE DATOS:");
print("=====================================");
print(`Total de citas: ${db.citas.countDocuments()}`);
print(`Total de usuarios: ${db.usuarios.countDocuments()}`);
print("\nCitas por estado:");
print(`  Pendientes: ${db.citas.countDocuments({ status: "pendiente" })}`);
print(`  Confirmadas: ${db.citas.countDocuments({ status: "confirmada" })}`);
print(`  Completadas: ${db.citas.countDocuments({ status: "completada" })}`);
print(`  Canceladas: ${db.citas.countDocuments({ status: "cancelada" })}`);
print("\n✅ Configuración de MongoDB completada exitosamente!");
print("La base de datos está lista para ser utilizada por la aplicación.");