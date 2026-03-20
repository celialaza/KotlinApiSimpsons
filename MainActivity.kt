package com.example.ud13p2
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ud13p2.MainViewModel
import com.example.ud13p2.PersonajeAdapter
import com.example.ud13p2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PersonajeAdapter
    private val viewModel: MainViewModel by viewModels {
        MainViewModelFactory(PersonajeRepository(RetrofitClient.instance))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeViewModel()

        viewModel.getListaPersonajes()
    }

    private fun setupRecyclerView() {
        binding.rvPersonajes.layoutManager = LinearLayoutManager(this)
        adapter = PersonajeAdapter { personaje ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("PERSONAJE_KEY", personaje)
            }
            startActivity(intent)
        }
        binding.rvPersonajes.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.personajes.observe(this) { lista ->
            if (lista.isEmpty()) {
                Log.d("DEBUG", "La lista llegó vacía")
            } else {
                Log.d("DEBUG", "Llegaron ${lista.size} personajes")
                adapter.updateList(lista)
            }
        }}
}