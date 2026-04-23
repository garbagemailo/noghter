package com.example.imagedb.api

import io.ktor.server.application.Application
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

/**
 * Регистрирует маршруты, связанные с публикациями изображений.
 *
 * В расширенной версии проекта здесь размещаются маршруты:
 * - получения ленты публикаций;
 * - создания публикации;
 * - поиска по тегам;
 * - получения детальной карточки изображения;
 * - редактирования и удаления поста.
 */
fun Application.configurePostRoutes() {
    routing {
        /**
         * Служебный маршрут проверки доступности сервиса.
         */
        get("/health") {
            call.respondText("OK")
        }
    }
}
