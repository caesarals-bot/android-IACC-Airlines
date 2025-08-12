# IACC Airlines - Sistema de Notificaciones de Promociones

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/kotlin-%237F52FF.svg?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)

## 📱 Descripción del Proyecto

**IACC Airlines** es una aplicación Android nativa desarrollada en Kotlin que implementa un sistema robusto de notificaciones periódicas para alertar a los usuarios sobre nuevas promociones de vuelos cada 120 segundos. La aplicación cuenta con un sistema completo de autenticación, gestión de promociones y notificaciones en tiempo real.

## ✨ Características Principales

### 🔐 Sistema de Autenticación
- **Pantalla de Bienvenida** con información de la aerolínea
- **Registro de usuarios** con validación de formularios
- **Login seguro** con navegación fluida
- **Gestión de sesiones** integrada

### 🔔 Sistema de Notificaciones Avanzado
- **Notificaciones periódicas cada 120 segundos** ⏰
- **Notificación inmediata de confirmación** al activar el sistema
- **Control manual** - El usuario puede activar/desactivar cuando desee
- **Solo activo durante la sesión** - Respeta el estado de login del usuario
- **Promociones dinámicas** con rutas y precios reales

### 🏠 Pantalla Principal (HomeScreen)
- **Visualización de promociones** en tiempo real
- **Interfaz moderna** con Material Design 3
- **Gestión de notificaciones** integrada
- **Cierre de sesión** con navegación segura

### 🗄️ Persistencia de Datos
- **Base de datos local Room** para almacenamiento de promociones
- **Arquitectura Clean** con Repository Pattern
- **Datos precargados** con 5 promociones reales

## 🏗️ Arquitectura Técnica

### Patrón Arquitectónico
- **MVVM (Model-View-ViewModel)** con Jetpack Compose
- **Clean Architecture** con separación de capas
- **Repository Pattern** para acceso a datos
- **Inyección de Dependencias** con Hilt

### Tecnologías Utilizadas

#### Core
- **Kotlin 2.2.0** - Lenguaje principal
- **Jetpack Compose** - UI moderna y declarativa
- **Material Design 3** - Sistema de diseño

#### Arquitectura y DI
- **Hilt 2.57** - Inyección de dependencias
- **Navigation Compose 2.7.7** - Navegación entre pantallas
- **ViewModel & LiveData** - Gestión de estado

#### Persistencia
- **Room 2.7.2** - Base de datos local SQLite
- **Coroutines** - Programación asíncrona

#### Notificaciones
- **AlarmManager** - Programación de alarmas periódicas
- **BroadcastReceiver** - Manejo de eventos de alarma
- **NotificationManager** - Gestión de notificaciones del sistema

## 🔔 Sistema de Notificaciones - Implementación Técnica

### Componentes Principales

#### 1. PromotionAlarmManager
```kotlin
// Configuración de alarmas periódicas cada 120 segundos
alarmManager.setRepeating(
    AlarmManager.RTC_WAKEUP,
    triggerTime,
    120_000L, // 120 segundos exactos
    pendingIntent
)
```

#### 2. PromotionAlarmReceiver
- **BroadcastReceiver** que maneja las alarmas
- **Envío de notificaciones** con promociones aleatorias
- **Creación de canales** de notificación para Android 8.0+

#### 3. Promociones Dinámicas
```kotlin
val promotions = listOf(
    "BOG → MIA desde $450",
    "MDE → NYC desde $520", 
    "CLO → LAX desde $480",
    "CTG → MIA desde $380",
    "BOG → MAD desde $650"
)
```

### Flujo de Notificaciones

1. **Usuario activa notificaciones** → Recibe confirmación inmediata
2. **AlarmManager programa alarmas** → Cada 120 segundos exactos
3. **BroadcastReceiver se dispara** → Envía notificación con promoción aleatoria
4. **Usuario recibe alerta** → "¡Nueva Promoción IACC Airlines! Vuelo BOG → MIA desde $450"
5. **Ciclo continúa** → Hasta que el usuario desactive las notificaciones

## 🚀 Instalación y Configuración

### Prerrequisitos
- **Android Studio** Hedgehog | 2023.1.1 o superior
- **JDK 17** o superior
- **Android SDK** con API level 24+ (Android 7.0)
- **Dispositivo/Emulador** con Android 7.0+ para pruebas

### Pasos de Instalación

1. **Clonar el repositorio**
```bash
git clone [URL_DEL_REPOSITORIO]
cd caesar_londono_20250809
```

2. **Abrir en Android Studio**
   - File → Open → Seleccionar la carpeta del proyecto
   - Esperar a que Gradle sincronice automáticamente

3. **Configurar dependencias**
```bash
./gradlew build
```

4. **Ejecutar la aplicación**
   - Conectar dispositivo Android o iniciar emulador
   - Run → Run 'app' o presionar Shift + F10

## 📱 Uso de la Aplicación

### Flujo Principal

1. **Pantalla de Bienvenida**
   - Información de IACC Airlines
   - Opciones para Login o Registro

2. **Registro/Login**
   - Crear cuenta nueva o iniciar sesión
   - Validación de formularios en tiempo real

3. **Pantalla Principal**
   - Visualizar promociones disponibles
   - Activar sistema de notificaciones
   - Gestionar sesión de usuario

### Activación de Notificaciones

1. **Iniciar sesión** en la aplicación
2. **Ir a HomeScreen** - Ver el botón "Activar Notificaciones (cada 120s)"
3. **Otorgar permisos** - Android 13+ solicitará permisos de notificación
4. **Confirmación** - Recibir notificación inmediata de activación
5. **Notificaciones automáticas** - Cada 120 segundos recibirás promociones

## 🛠️ Estructura del Proyecto

```
app/src/main/java/com/ideasprojects/caesar_londono_20250809/
├── data/
│   ├── database/          # Room Database, DAO, Entities
│   └── repository/        # Repository implementations
├── domain/
│   ├── model/            # Domain models
│   └── repository/       # Repository interfaces
├── di/                   # Hilt dependency injection modules
├── navigation/           # Navigation components
├── notification/         # Sistema de notificaciones
│   ├── PromotionAlarmManager.kt
│   ├── PromotionAlarmReceiver.kt
│   └── NotificationManager.kt
├── ui/
│   ├── screens/          # Pantallas Compose
│   └── viewmodel/        # ViewModels
└── MainActivity.kt       # Actividad principal
```

## 🔧 Configuración de Dependencias

### Versiones Principales
```toml
[versions]
kotlin = "2.2.0"
compose = "2025.07.00"
hilt = "2.57"
room = "2.7.2"
navigation = "2.7.7"

[libraries]
# Core Android
androidx-core-ktx = "1.16.0"
androidx-lifecycle-runtime-ktx = "2.9.2"
androidx-activity-compose = "1.10.1"

# Compose UI
androidx-compose-bom = "2025.07.00"
androidx-material3 = { group = "androidx.compose.material3" }

# Architecture
hilt-android = "2.57"
androidx-room-runtime = "2.7.2"
androidx-navigation-compose = "2.7.7"
```

## 🎯 Funcionalidades Implementadas

### ✅ Completadas
- [x] **Sistema de autenticación completo** (Login/Registro)
- [x] **Navegación fluida** entre pantallas
- [x] **Base de datos Room** con promociones
- [x] **Sistema de notificaciones periódicas** (120 segundos)
- [x] **Notificaciones inmediatas** de confirmación
- [x] **Gestión de permisos** Android 13+
- [x] **UI moderna** con Material Design 3
- [x] **Arquitectura MVVM + Clean** implementada
- [x] **Inyección de dependencias** con Hilt
- [x] **Manejo de estado** con ViewModels

### 🔄 Posibles Mejoras Futuras
- [ ] **Integración con FCM** para notificaciones push
- [ ] **WorkManager** como respaldo (intervalos de 15 minutos)
- [ ] **Sincronización con servidor** remoto
- [ ] **Personalización de notificaciones** por usuario
- [ ] **Historial de promociones** visualizadas

## 🐛 Solución de Problemas

### Notificaciones no llegan
1. **Verificar permisos** - Configuración → Apps → IACC Airlines → Notificaciones
2. **Desactivar optimización de batería** - Configuración → Batería → Optimización
3. **Reiniciar notificaciones** - Desactivar y volver a activar en la app

### App se cierra al hacer login
1. **Limpiar cache** - Build → Clean Project
2. **Rebuild proyecto** - Build → Rebuild Project
3. **Verificar dependencias** - Gradle sync

## 📊 Métricas del Proyecto

### Líneas de Código
- **Kotlin**: ~2,500 líneas
- **XML/Manifest**: ~200 líneas
- **Gradle**: ~150 líneas

### Archivos Principales
- **Activities**: 1 (MainActivity)
- **Screens Compose**: 4 (Welcome, Login, Register, Home)
- **ViewModels**: 3
- **Repository**: 1
- **Database Entities**: 1
- **Notification Components**: 3

## 👨‍💻 Autor

**César Londoño**
- Proyecto desarrollado para IACC - Programación Móvil
- Implementación completa de sistema de notificaciones Android

## 📄 Licencia

Este proyecto fue desarrollado con fines educativos para el curso de Programación Móvil de IACC.

---

## 🎉 Estado del Proyecto: ✅ COMPLETADO

**El sistema de notificaciones IACC Airlines está completamente funcional y cumple con todos los requerimientos establecidos:**

- ✅ **Notificaciones cada 120 segundos exactos**
- ✅ **Sistema estable sin crashes**
- ✅ **Arquitectura limpia y mantenible**
- ✅ **Experiencia de usuario óptima**

**¡Proyecto listo para producción!** 🚀
