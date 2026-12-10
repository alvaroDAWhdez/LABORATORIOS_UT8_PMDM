package com.ies.iax.laboratorio

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class HeroeFragment : Fragment() {

    // Cargamos el diseño XML del fragmento
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_heroe, container, false)

    // Rellenamos los TextView una vez creada la vista
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.tvNombreHeroe).text = arguments?.getString("arg_heroe")
        view.findViewById<TextView>(R.id.tvLinajeHeroe).text = arguments?.getString("arg_linaje")
        view.findViewById<TextView>(R.id.tvMensajeHeroe).text = arguments?.getString("arg_mensaje")
    }

    companion object {

        fun newInstance(nombre: String, linaje: String, mensaje: String) = HeroeFragment().apply {
            arguments = Bundle().apply {
                putString("arg_heroe", nombre)
                putString("arg_linaje", linaje)
                putString("arg_mensaje", mensaje)

            }

        }
    }

}