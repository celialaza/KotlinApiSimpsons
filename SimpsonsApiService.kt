package com.example.ud13p2

import Personaje
import retrofit2.http.GET
import retrofit2.http.Query

interface SimpsonsApiService {
    @GET("characters")
    suspend fun getPersonajes (
        @Query("page") page: Int = 1
    ): SimpsonResponse
}