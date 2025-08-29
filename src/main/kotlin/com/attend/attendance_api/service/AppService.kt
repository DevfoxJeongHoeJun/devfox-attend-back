package com.attend.attendance_api.service

import com.attend.attendance_api.dto.GroupProjection
import com.attend.attendance_api.dto.UserRequest
import com.attend.attendance_api.dto.UserResponse
import com.attend.attendance_api.dto.UsersListResponse
import com.attend.attendance_api.repository.GroupRepository
import com.attend.attendance_api.repository.UserRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AppService(
    private val userRepository: UserRepository,
    private val groupRepository: GroupRepository,
    private val passwordEncoder: PasswordEncoder
) {
    fun getUserById(id: Long): UserResponse {
        val user = userRepository.findById(id).orElseThrow()
        return UserResponse(
            id = user.id!!,
            name = user.name,
            email = user.email
        )
    }

    fun updateUser(request: UserRequest) {
        val encodePassword = passwordEncoder.encode(request.password)

        val user = userRepository.findById(request.id).orElseThrow()
        user.name = request.name
        user.email = request.email
        user.password = encodePassword
        userRepository.save(user)
    }

    fun deleteUser(id: Long) {
        userRepository.deleteById(id)
    }

    fun getUsersWithGroup(): List<UsersListResponse> {
        return userRepository.getUsersWithGroup()
    }

    fun searchUsersWithGroup(username: String): List<UsersListResponse> {
        return userRepository.getUsersWithGroupSearch(username)
    }

    fun searchGroupsByName(keyword: String): List<GroupProjection> {
        return groupRepository.findByNameContainingIgnoreCase(keyword)
    }
}
