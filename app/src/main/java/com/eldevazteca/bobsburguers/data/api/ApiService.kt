package com.eldevazteca.bobsburguers.data.api

import com.eldevazteca.bobsburguers.data.model.Character
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("characters")
    suspend fun getCharacters(
        @Query("limit") limit: Int = 20,
        @Query("skip") skip: Int = 0
    ): List<Character>
}
