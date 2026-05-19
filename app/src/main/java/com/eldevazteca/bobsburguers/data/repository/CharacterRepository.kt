package com.eldevazteca.bobsburguers.data.repository

import com.eldevazteca.bobsburguers.data.api.RetrofitClient
import com.eldevazteca.bobsburguers.data.model.Character

class CharacterRepository {
    private val api = RetrofitClient.apiService

    suspend fun getCharacters(limit: Int = 20, skip: Int = 0): Result<List<Character>> {
        return try {
            val response = api.getCharacters(limit, skip)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
