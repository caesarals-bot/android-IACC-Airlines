# Instrucciones del Proyecto

Por favor, pega aquí las instrucciones para el proyecto.

Quiero desarrollar una aplicación Android nativa para la aerolínea IACC Airlines en Kotlin siguiendo MVVM + Clean Architecture.

Contexto:
- IACC Airlines es una aerolínea chilena nueva que quiere una app para informar a clientes sobre nuevas promociones en pasajes aéreos.
- Debe haber un modo de pruebas donde se envíen notificaciones de promociones cada 120 segundos (solo si el usuario está logueado) y se guarden en almacenamiento local.
- En producción, se usará Firebase Cloud Messaging (FCM) para enviar promociones push, evitando polling constante para cumplir políticas de Google Play.

Requerimientos:
1. Nombre del proyecto en formato: nombre_apellido_fecha (yyyymmdd).
2. Desarrollo 100% en Kotlin (Java no aceptado).
3. Arquitectura MVVM + Clean Architecture:
    - UI Layer (Jetpack Compose recomendado, puede ser XML si es más conveniente).
    - Domain Layer con casos de uso.
    - Data Layer con Retrofit para API REST y Room para almacenamiento local.
    - Hilt para inyección de dependencias.
4. Pantallas:
    - Splash: logo y carga inicial.
    - Login: usuario y contraseña.
    - Registro: creación de cuenta.
    - Home No Logueado: logo, frase de la aerolínea, botón para iniciar sesión.
    - Home Logueado: logo, frase, nombre o icono de usuario activo, botón “Listar Promociones” y recepción de notificaciones de promociones.
    - Lista de Promociones: obtenidas de Room y sincronizadas con API.
    - Detalle de Promoción: datos completos de la oferta.
5. Funcionalidad clave:
    - Si el usuario está logueado, iniciar servicio en segundo plano:
        - Modo prueba: Foreground Service con coroutine delay(120_000) para obtener promociones y notificar.
        - Modo producción: solo notificaciones push con FCM.
    - Guardar promociones en Room para acceso offline.
6. Seguridad:
    - Conexión HTTPS obligatoria.
    - Validación de datos recibidos.
    - Uso mínimo de permisos (Internet y notificaciones).
7. Diseño:
    - Home con logo, frase de la aerolínea, indicador de sesión y botón de promociones.
    - Listado y detalle con diseño limpio y adaptable.

Objetivo del agente:
- Generar el código base del proyecto en Kotlin con la arquitectura definida.
- Implementar flujo de login/registro y manejo de sesión.
- Implementar pantalla Home con control de estado logueado/no logueado.
- Crear servicio en segundo plano para pruebas con notificaciones cada 120 s.
- Integrar FCM para notificaciones push.
- Configurar Room para almacenar y listar promociones.
- Respetar Clean Code y buenas prácticas de Android Jetpack.