package com.example.imagedb.application

import com.example.imagedb.domain.ImagePost
import com.example.imagedb.repository.ImagePostRepository

/**
 * Сценарий создания новой публикации изображения.
 *
 * Use case инкапсулирует бизнес-правила, связанные с созданием поста:
 * валидацию заголовка, нормализацию тегов и передачу данных в репозиторий.
 * Такой подход упрощает тестирование и повторное использование логики.
 *
 * @property repository Репозиторий, отвечающий за запись публикации.
 */
class CreateImagePostUseCase(
    private val repository: ImagePostRepository,
) {

    /**
     * Создаёт публикацию после базовой валидации.
     *
     * @param post Публикация, подготовленная приложением или слоем API.
     * @throws IllegalArgumentException Если заголовок пустой или состоит только из пробелов.
     * @return Сохранённая публикация.
     */
    suspend operator fun invoke(post: ImagePost): ImagePost {
        require(post.title.isNotBlank()) {
            "Заголовок публикации не должен быть пустым"
        }

        val normalizedPost = post.copy(
            tags = post.tags
                .map { it.trim().lowercase() }
                .filter { it.isNotBlank() }
                .distinct(),
        )

        return repository.create(normalizedPost)
    }
}
