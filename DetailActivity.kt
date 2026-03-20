package com.example.ud13p2

import Personaje
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ud13p2.databinding.ActivityDetailBinding
import com.squareup.picasso.Picasso

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val personaje = intent.getParcelableExtra<Personaje>("PERSONAJE_KEY")

        personaje?.let {

            supportActionBar?.title = it.nombre


            Picasso.get().load(it.urlImagen).into(binding.ivDetalle)

            val fechaMoStrada = it.fechaNacimiento ?: "No disponible"

            val infoTecnica = """
                Fecha de nacimiento: $fechaMoStrada
                Género: ${it.genero}
                Ocupación: ${it.ocupacion}
                Estado: ${it.estado}
            """.trimIndent()

            binding.tvDatos.text = infoTecnica

            if (it.frases.isNotEmpty()) {
                binding.tvFrases.text = it.frases.joinToString("\n\n") { frase -> "• $frase" }
            } else {
                binding.tvFrases.text = "Este personaje no tiene frases registradas."
            }
        }
    }
}