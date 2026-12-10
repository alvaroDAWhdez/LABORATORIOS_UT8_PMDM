package com.ies.iax.laboratorio

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class Lab2Activity : AppCompatActivity() {
    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lab2)

        // Recuperamos los componentes del XML
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarDrawer)
        setSupportActionBar(toolbar)

        drawerLayout = findViewById(R.id.drawerLayout)

        val navigationView = findViewById<NavigationView>(R.id.navigationView)

        // Conectamos el botón hamburguesa con el menú lateral
        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            android.R.string.ok,
            android.R.string.cancel
        )

        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Cargamos Reinos Libres al iniciar la Activity por primera vez
        if (savedInstanceState == null) {

            toolbar.title = "Reinos Libres"

            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(
                    R.id.contenedorDrawer,
                    ReinosFragment()
                )
                .commit()
        }

        // Detectamos qué opción del menú pulsa el usuario
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_reinos ->{
                    toolbar.title = "Reinos Libres"
                    supportFragmentManager.beginTransaction()
                        .setReorderingAllowed(true)
                        .replace(
                            R.id.contenedorDrawer,
                            ReinosFragment()
                        )
                        .commit()
                }

                R.id.nav_mapa ->{
                    toolbar.title = "Mapa de Mordor"
                    supportFragmentManager.beginTransaction()
                        .replace(
                            R.id.contenedorDrawer,
                            PaginaInfoFragment.newInstance(
                                "Mapa de mordor",
                                "Barad-dûr (Alerta sobre la Torre Oscura de Mordor)"
                            )
                        )
                        .commit()
                }

            }

            // Cerramos el menú después de seleccionar una opción
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }
        // Controlamos el comportamiento del botón Atrás
        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {

                override fun handleOnBackPressed() {

                    // Si el menú está abierto, lo cerramos
                    if (drawerLayout.isDrawerOpen(GravityCompat.START)) {

                        drawerLayout.closeDrawer(GravityCompat.START)

                    } else {

                        isEnabled = false

                        onBackPressedDispatcher.onBackPressed()
                    }
                }
            }
        )


    }
}