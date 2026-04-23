package com.example.imagedb.domain

/**
 * Доменная модель публикации изображения.
 *
 * Экземпляр [ImagePost] описывает одну запись в системе, аналогичную посту в
 * сервисах каталогизации изображений. Модель используется между слоями
 * `domain`, `application` и `repository` и не зависит от транспорта.
 *
 * @property id Уникальный идентификатор публикации.
 * @property title Краткий заголовок изображения, отображаемый в клиенте.
 * @property description Подробное описание содержимого изображения.
 * @property tags Набор строковых тегов для поиска и фильтрации.
 * @property authorId Идентификатор пользователя, создавшего публикацию.
 * @property rating Возрастной рейтинг публикации.
 * @property sourceUrl Ссылка на оригинальный источник, если он указан.
 * @property createdAtIso Дата создания в формате ISO-8601.
 */
data class ImagePost(
    val id: Long,
    val title: String,
    val description: String,
    val tags: List<String>,
    val authorId: Long,
    val rating: Rating,
    val sourceUrl: String?,
    val createdAtIso: String,
)

/**
 * Допустимые возрастные категории публикации.
 */
enum class Rating {
    /** Подходит для всех пользователей. */
    SAFE,

    /** Содержит спорный, но допустимый контент. */
    QUESTIONABLE,

    /** Предназначено только для взрослых пользователей. */
    EXPLICIT,
}
