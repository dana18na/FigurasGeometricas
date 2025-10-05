package com.example.triangulo4a.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulo4a.Contratos.ContratoCirculo
import com.example.triangulo4a.Presentador.CirculoPresenter
import com.example.triangulo4a.R

class CirculoView : AppCompatActivity(), ContratoCirculo.Vista {


    //declaramos el textarea del resultado para poder manipularlo desde las funciones del contrato
    //de la vista
    private lateinit var txvResultado: TextView
    private lateinit var presentador: ContratoCirculo.Presentador

    fun setPresentador(presentador: ContratoCirculo.Presentador){
        this.presentador=presentador
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_circulo)

        val txtradio: EditText =findViewById<EditText>(R.id.edtradio)
        val btnArea: Button =findViewById<Button>(R.id.btnArea)
        val btnPerimetro: Button =findViewById<Button>(R.id.btnPerimetro)
        txvResultado=findViewById<TextView>(R.id.txvRes)


        //definimos el presentardor
        presentador= CirculoPresenter(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        btnPerimetro.setOnClickListener {
            val r = txtradio.text.toString().toFloat()
            presentador.perimetroCirculo(r)
        }
        btnArea.setOnClickListener{
            val r=txtradio.text.toString().toFloat()
            presentador.areaCirculo(r)
        }
    }

    override fun showAreaCirculo(area: Double) {
        txvResultado.text="El area es ${area}"
    }

    override fun showPerimetroCirculo(perimetro: Double) {
        txvResultado.text="El area es ${perimetro}"
    }

    override fun showErrorCirculo(msg: String) {
        txvResultado.text=msg
    }
}