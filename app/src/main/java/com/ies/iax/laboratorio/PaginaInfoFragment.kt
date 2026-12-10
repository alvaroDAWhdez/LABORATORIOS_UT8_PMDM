package com.ies.iax.laboratorio

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class PaginaInfoFragment : Fragment() {

    // Cargamos el diseño XML del fragmento
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_pagina_info, container, false)

    // Rellenamos los TextView una vez creada la vista
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Recuperamos el título y la descripción del Bundle
        view.findViewById<TextView>(R.id.tvTituloPagina).text = arguments?.getString("titulo")
        view.findViewById<TextView>(R.id.tvDescripcionPagina).text = arguments?.getString("desc")
    }

    companion object {

        // Creamos una nueva instancia del fragmento con sus datos
        fun newInstance(titulo: String, desc: String) = PaginaInfoFragment().apply {
            // Guardamos los datos en un Bundle
            arguments = Bundle().apply {
                putString("titulo", titulo)
                putString("desc", desc)
            }
        }
    }
}