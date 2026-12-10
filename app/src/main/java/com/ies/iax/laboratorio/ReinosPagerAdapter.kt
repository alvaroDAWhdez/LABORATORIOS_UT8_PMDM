package com.ies.iax.laboratorio

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

//Adaptador que gestiona los fragmentos de los reinos
class ReinosPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun getItemCount(): Int = 3

    //Creamos el fragmento según la posición seleccionada
    override fun createFragment(position: Int): Fragment {

        return when (position) {

            0 -> PaginaInfoFragment.newInstance(
                "Gondor",
                "Reino de los hombres cuya capital es Minas Tirith."
            )

            1 -> PaginaInfoFragment.newInstance(
                "Rohan",
                "Reino conocido por sus jinetes y sus grandes llanuras."
            )

            else -> PaginaInfoFragment.newInstance(
                "Rivendell",
                "Refugio de los elfos gobernado por Elrond."
            )
        }
    }
}