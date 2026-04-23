package com.example.imagedb

import com.example.imagedb.api.configurePostRoutes
import io.ktor.server.application.Application

/**
 * Точка входа серверной части приложения-базы изображений.
 *
 * Сервер реализует API, используемое мобильным клиентом. В рамках учебного
 * проекта он отвечает за публикацию маршрутов, обработку запросов,
 * авторизацию и работу с доменными сервисами.
 *
 * Основной сценарий использования:
 * 1. Инициализация Ktor-приложения.
 * 2. Подключение модулей конфигурации.
 * 3. Регистрация HTTP-маршрутов.
 *
 * @see configurePostRoutes
 */
fun Application.module() {
    configurePostRoutes()
}
