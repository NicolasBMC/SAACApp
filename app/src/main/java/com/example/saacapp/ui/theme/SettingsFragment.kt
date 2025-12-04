package com.example.saacapp.ui.theme

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.saacapp.data.UserPrefs
import com.example.saacapp.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ctx = requireContext()

        // Configurar switch de mostrar nombres
        binding.switchShowNames.isChecked = true
        binding.switchShowNames.setOnCheckedChangeListener { _, isChecked ->
            // Aquí puedes guardar la preferencia si la implementas
            Toast.makeText(ctx, 
                if (isChecked) "Nombres visibles" else "Nombres ocultos", 
                Toast.LENGTH_SHORT).show()
        }

        // Configurar slider de tamaño de pictogramas
        binding.sliderPictogramSize.value = 120f
        binding.sliderPictogramSize.addOnChangeListener { _, value, _ ->
            // Aquí puedes aplicar el cambio de tamaño
        }

        // Configurar slider de volumen
        binding.sliderVolume.value = 80f
        binding.sliderVolume.addOnChangeListener { _, value, _ ->
            // Aquí puedes aplicar el cambio de volumen
        }

        // Configurar slider de velocidad
        binding.sliderSpeed.value = 1.0f
        binding.sliderSpeed.addOnChangeListener { _, value, _ ->
            // Aquí puedes aplicar el cambio de velocidad
        }

        // Configurar switch de alto contraste
        binding.switchHighContrast.isChecked = false
        binding.switchHighContrast.setOnCheckedChangeListener { _, isChecked ->
            Toast.makeText(ctx, 
                if (isChecked) "Alto contraste activado" else "Alto contraste desactivado", 
                Toast.LENGTH_SHORT).show()
        }

        // Botón acerca de
        binding.btnAbout.setOnClickListener {
            Toast.makeText(ctx, 
                "PictoVoice v1.0\nAplicación de comunicación mediante pictogramas", 
                Toast.LENGTH_LONG).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

