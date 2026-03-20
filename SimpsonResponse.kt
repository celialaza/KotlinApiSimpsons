package com.example.ud13p2

import Personaje
import com.google.gson.annotations.SerializedName

class SimpsonResponse(
    @SerializedName("results") val personajes: List<Personaje>
)