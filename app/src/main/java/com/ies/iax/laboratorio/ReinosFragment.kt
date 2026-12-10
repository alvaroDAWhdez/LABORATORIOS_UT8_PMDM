package com.ies.iax.laboratorio

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class ReinosFragment : Fragment() {

    // Cargamos el diseño del fragmento
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_reinos, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tabLayout = view.findViewById<TabLayout>(R.id.tabLayoutReinos)
        val viewPager = view.findViewById<ViewPager2>(R.id.viewPagerReinos)

        // Asignamos el adaptador al ViewPager2
        viewPager.adapter = ReinosPagerAdapter(this)

        // Definimos los nombres de las pestañas
        val titulosPestanas = listOf("Gondor", "Rohan", "Rivendell")

        // Sincronizamos las pestañas con el ViewPager2
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->

            tab.text = titulosPestanas[position]

        }.attach()
    }
}