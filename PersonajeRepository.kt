package com.example.ud13p2

import Personaje

class PersonajeRepository(private val api: SimpsonsApiService) {
    suspend fun fetchPersonajes(): List<Personaje> {
        return try {
            val response = api.getPersonajes()
            response.personajes
        } catch (e: Exception) {
            emptyList()
        }
    }
}