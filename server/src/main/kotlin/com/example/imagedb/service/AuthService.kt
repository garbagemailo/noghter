package com.example.imagedb.service

/**
 * Сервис аутентификации пользователя.
 *
 * В полном проекте сервис отвечает за проверку логина и пароля, выпуск JWT,
 * обновление токена и проверку прав доступа к операциям редактирования и
 * удаления публикаций.
 */
class AuthService {

    /**
     * Проверяет, есть ли у пользователя право на редактирование записи.
     *
     * @param requesterId Идентификатор пользователя, выполняющего действие.
     * @param resourceOwnerId Идентификатор владельца публикации.
     * @param isModerator Признак наличия модераторских полномочий.
     * @return `true`, если редактирование разрешено.
     */
    fun canEdit(requesterId: Long, resourceOwnerId: Long, isModerator: Boolean): Boolean {
        return requesterId == resourceOwnerId || isModerator
    }
}
