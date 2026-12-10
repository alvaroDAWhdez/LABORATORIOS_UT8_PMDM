package com.ies.iax.laboratorio

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Lab1Activity : AppCompatActivity()  {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lab1)

        // 1. Carga inicial
        // Cargamos Gandalf al iniciar la Activity por primera vez
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(
                    R.id.contenedorLab1,
                    HeroeFragment.newInstance(
                        "Gandalf el gris",
                        "Istari (Orden de los Magos)",
                        "El Anillo Único debe ser destruido en las grietas del Monte del Destino."
                    )
                )
                .commit()
        }

        // 2. Navegación dinámica, mostramos los diferentes fragmentos según el boton pulsado
        findViewById<Button>(R.id.btnGandalf)
            .setOnClickListener {
                cambiarFragmento(
                    HeroeFragment.newInstance(
                        "Gandalf el gris",
                        "Istari (Orden de los Magos)",
                        "El Anillo Único debe ser destruido en las grietas del Monte del Destino."
                    )
                )

            }

        findViewById<Button>(R.id.btnAragorn)
            .setOnClickListener {
                cambiarFragmento(
                    HeroeFragment.newInstance(
                        "Aragorn",
                        "Heredero de Isildur",
                        "Si con mi vida o mi muerte puedo protegerte, lo haré. Cuenta con mi espada"
                    )
                )

            }

        findViewById<Button>(R.id.btnLegolas)
            .setOnClickListener {
                cambiarFragmento(
                    HeroeFragment.newInstance(
                        "Legolas",
                        "Reino del Bosque Negro",
                        "Las sombras crecen en el Este; los elfos marcharán junto a los hombres"
                    )
                )

            }
    }


    // Método para cambiar de fragmento sin repetir código
    private fun cambiarFragmento(nuevoFragmento: HeroeFragment) {
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(
                R.id.contenedorLab1,
                nuevoFragmento
            )
            // Guardamos la transacción para poder volver atrás
            .addToBackStack(null)
            .commit()
    }
}