package com.example.saacapp.ui.theme

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.saacapp.R
import com.example.saacapp.adapter.PictogramAdapter
import com.example.saacapp.data.PictogramRepository
import com.example.saacapp.databinding.FragmentBuscarBinding
import com.example.saacapp.model.Pictogram

class BuscarFragment : Fragment() {

    private var _binding: FragmentBuscarBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: PictogramAdapter
    private val listaFiltrada = mutableListOf<Pictogram>()
    private lateinit var todos: List<Pictogram>
    private var categoriaActual: String? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBuscarBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        todos = PictogramRepository.loadPictograms(requireContext())
        adapter = PictogramAdapter(listaFiltrada)
        binding.searchRecyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.searchRecyclerView.adapter = adapter

        // Buscar en tiempo real mientras escribe
        binding.searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                filtrarPictogramas(s.toString())
            }
        })

        // Configurar chips de categorías
        binding.chipAll.setOnClickListener {
            categoriaActual = null
            filtrarPictogramas(binding.searchEditText.text.toString())
        }

        binding.chipAnimals.setOnClickListener {
            categoriaActual = "animales"
            filtrarPictogramas(binding.searchEditText.text.toString())
        }

        binding.chipFood.setOnClickListener {
            categoriaActual = "comida"
            filtrarPictogramas(binding.searchEditText.text.toString())
        }

        binding.chipPlaces.setOnClickListener {
            categoriaActual = "lugar"
            filtrarPictogramas(binding.searchEditText.text.toString())
        }

        binding.chipActions.setOnClickListener {
            categoriaActual = "accion"
            filtrarPictogramas(binding.searchEditText.text.toString())
        }

        binding.chipEmotions.setOnClickListener {
            categoriaActual = "sentimiento"
            filtrarPictogramas(binding.searchEditText.text.toString())
        }

        // Mostrar todos al inicio
        mostrarTodos()
    }

    private fun filtrarPictogramas(texto: String) {
        val textoNormalizado = texto.trim().lowercase()
        
        listaFiltrada.clear()
        
        val filtrados = todos.filter { pictograma ->
            val coincideTexto = textoNormalizado.isEmpty() || 
                               pictograma.nombre.lowercase().contains(textoNormalizado)
            
            val coincideCategoria = categoriaActual == null || 
                                   pictograma.etiqueta.lowercase() == categoriaActual?.lowercase()
            
            coincideTexto && coincideCategoria
        }
        
        listaFiltrada.addAll(filtrados)
        adapter.notifyDataSetChanged()
        
        // Mostrar/ocultar estado vacío
        binding.emptyStateLayout.isVisible = listaFiltrada.isEmpty()
        binding.searchRecyclerView.isVisible = listaFiltrada.isNotEmpty()
    }

    private fun mostrarTodos() {
        listaFiltrada.clear()
        listaFiltrada.addAll(todos)
        adapter.notifyDataSetChanged()
        binding.emptyStateLayout.isVisible = false
        binding.searchRecyclerView.isVisible = true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

