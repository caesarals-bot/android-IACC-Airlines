package com.ideasprojects.caesar_londono_20250809.navigation

/**
 * Sealed class para representar las diferentes pantallas de la aplicación.
 * Usar una sealed class para la navegación proporciona seguridad de tipos y autocompletado,
 * evitando errores comunes con rutas basadas en Strings.
 */
sealed class AppScreen(val route: String) {
    object WelcomeScreen : AppScreen("welcome_screen")
    object LoginScreen : AppScreen("login_screen")
    object RegisterScreen : AppScreen("register_screen")
    object HomeScreen : AppScreen("home_screen")

    /**
     * Pantalla de detalle que requiere un argumento (el ID de la promoción).
     * La ruta se define como "promotion_detail_screen/{promotionId}" para que Navigation Compose
     * sepa que "promotionId" es un parámetro.
     */
    object PromotionDetailScreen : AppScreen("promotion_detail_screen/{promotionId}") {
        /**
         * Función de ayuda para construir la ruta completa con el ID de la promoción.
         * Esto evita tener que construir la URL manualmente en otras partes del código.
         * Uso: AppScreen.PromotionDetailScreen.createRoute(promotionId = 123)
         */
        fun createRoute(promotionId: Int) = "promotion_detail_screen/$promotionId"
    }
}
