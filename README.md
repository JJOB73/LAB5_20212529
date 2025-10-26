# Gestor de Estudio - Lab5_20212529

Una aplicación Android desarrollada en Java para la gestión y planificación de estudios académicos.

## Características Principales

### 🏠 Pantalla Inicial Personalizada
- Saludo dinámico con el nombre del usuario
- Mensaje motivacional personalizable
- Imagen de perfil seleccionable desde la galería (guardada en Internal Storage)
- Navegación a cursos y configuraciones

### 📚 Gestión de Cursos
- **Listado de cursos** con RecyclerView
- **Creación de cursos** con formulario completo:
  - Nombre del curso
  - Categoría (Obligatorio, Teórico, Laboratorio, Electivo, Otro)
  - Frecuencia de estudio
  - Fecha y hora de la próxima sesión
- **Eliminación de cursos** con confirmación

### 🔔 Sistema de Notificaciones
- **Canales de notificación** diferenciados por tipo de curso:
  - Cursos Teóricos (IMPORTANCE_HIGH)
  - Laboratorios (IMPORTANCE_HIGH)
  - Cursos Electivos (IMPORTANCE_DEFAULT)
  - Otros (IMPORTANCE_DEFAULT)
- **Notificaciones motivacionales** configurables
- **Recordatorios automáticos** para cada curso según su programación

### 💾 Almacenamiento Local
- **SharedPreferences** para configuración del usuario
- **Persistencia automática** de cursos
- **Restauración** de datos al iniciar la aplicación
- **Internal Storage** para imágenes de perfil

## Estructura del Proyecto

```
app/src/main/java/com/example/lab5_20212529/
├── Models/
│   └── Course.java                    # Modelo de datos para cursos
├── Utils/
│   ├── StorageHelper.java            # Gestión de almacenamiento local
│   └── NotificationHelper.java       # Sistema de notificaciones
├── Adapters/
│   └── CourseAdapter.java            # Adaptador para RecyclerView
├── Receivers/
│   ├── MotivationalNotificationReceiver.java
│   └── CourseNotificationReceiver.java
├── Services/
│   └── NotificationScheduler.java    # Programación de notificaciones
├── MainActivity.java                 # Pantalla principal
├── CoursesActivity.java              # Listado de cursos
├── CreateCourseActivity.java         # Creación de cursos
└── SettingsActivity.java             # Configuraciones
```

## Tecnologías Utilizadas

- **Android SDK 31+** (Android 12+)
- **Java 11**
- **Material Design 3**
- **RecyclerView** para listas
- **SharedPreferences** para persistencia
- **AlarmManager** para notificaciones
- **Gson** para serialización JSON
- **Internal Storage** para archivos

## Funcionalidades Implementadas

### ✅ Ejercicio 1: Interfaz de Usuario (5 Puntos)
- [x] **Pantalla inicial personalizada** (1.5 pts)
  - Saludo dinámico con nombre del usuario
  - Mensaje motivacional personalizable
  - Imagen seleccionable desde galería
  - Botones de navegación
- [x] **Listado de cursos** (2 pts)
  - RecyclerView con información completa
  - Botón para agregar nuevos cursos
- [x] **Pantalla de creación** (1.5 pts)
  - Formulario completo con validaciones
  - Selectores de fecha y hora

### ✅ Ejercicio 2: Notificaciones y Recordatorios (5 Puntos)
- [x] **Recordatorios por curso** (2 pts)
  - Notificaciones programadas según frecuencia
  - Acciones sugeridas por tipo de curso
  - Iconos representativos
- [x] **Canales de notificación** (1.5 pts)
  - Canales diferenciados por tipo
  - Configuración específica por canal
  - Compatibilidad con Android API 26+
- [x] **Notificaciones motivacionales** (1.5 pts)
  - Mensaje personalizable
  - Frecuencia configurable

### ✅ Ejercicio 3: Almacenamiento Local (5 Puntos)
- [x] **Persistencia de cursos** (2 pts)
  - Guardado automático con SharedPreferences
  - Serialización JSON con Gson
- [x] **Restauración al iniciar** (2 pts)
  - Carga automática de datos
  - Mensaje para estado vacío
- [x] **Eliminación de cursos** (1 pt)
  - Diálogo de confirmación
  - Eliminación de interfaz y almacenamiento

## Instalación y Uso

1. **Clonar el repositorio**
2. **Abrir en Android Studio**
3. **Sincronizar dependencias** (Gradle)
4. **Ejecutar en dispositivo/emulador** (Android 12+)

## Permisos Requeridos

- `READ_EXTERNAL_STORAGE` - Para seleccionar imágenes
- `WRITE_EXTERNAL_STORAGE` - Para guardar imágenes
- `POST_NOTIFICATIONS` - Para mostrar notificaciones

## Notas de Desarrollo

- **Material Design 3** para interfaz moderna
- **Compatibilidad** con Android 12+
- **Arquitectura limpia** con separación de responsabilidades
- **Manejo de errores** y validaciones
- **Optimización** de memoria para imágenes

---

**Desarrollado para Lab5_20212529 - Gestor de Estudio Android**
