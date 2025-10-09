package com.example.triangulo4a.Vistas
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat.startActivity
import com.example.triangulo4a.R


class MainActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val spinner = findViewById<Spinner>(R.id.spinnerFiguras)
        val btnIr = findViewById<Button>(R.id.btnIr)

        // Lista de figuras
        val figuras = listOf("Rectángulo", "Triángulo", "Círculo", "Cuadrado")

        // Adaptador para el Spinner
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, figuras)
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adaptador

        // Acción del botón
        btnIr.setOnClickListener {
            val seleccion = spinner.selectedItem.toString()

            val intent = when (seleccion) {
                "Rectángulo" -> Intent(this, Rectangulo::class.java)
                "Triángulo" -> Intent(this, TrianguloView::class.java)
                "Círculo" -> Intent(this, CirculoView::class.java)
                "Cuadrado" -> Intent(this, CuadradoView::class.java)
                else -> null
            }

            intent?.let { startActivity(it) }
        }
    }

}


