package com.example.triangulo4a.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulo4a.Contratos.ContratoRectangulo
import com.example.triangulo4a.Presentador.RectanguloPresenter
import com.example.triangulo4a.R
import kotlin.math.sqrt
import kotlin.toString

class Rectangulo : AppCompatActivity(), ContratoRectangulo.Vista {

    //declaramos el textarea del resultado para poder manipularlo desde las funciones del contrato
    //de la vista
    private lateinit var txvResultado: TextView
    private lateinit var presentador: ContratoRectangulo.Presentador

    fun setPresentador(presentador: ContratoRectangulo.Presentador){
        this.presentador=presentador
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_rectangulo)

        //inicializamos elemento a utilizar
        val txtaltura: EditText =findViewById<EditText>(R.id.edtaltura)
        val txtbase: EditText =findViewById<EditText>(R.id.edtbase)
        val btnArea: Button =findViewById<Button>(R.id.btnArea)
        val btnPerimetro: Button =findViewById<Button>(R.id.btnPerimetro)
        txvResultado=findViewById<TextView>(R.id.txvRes)

        //definimos el presentardor
        presentador= RectanguloPresenter(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //listener del boton para calcular el perimetro
        btnPerimetro.setOnClickListener{
            val altura=txtaltura.text.toString().toFloat()
            val base=txtbase.text.toString().toFloat()
            presentador.perimetro(base,altura)
        }
        btnArea.setOnClickListener {
            val altura=txtaltura.text.toString().toFloat()
            val base=txtbase.text.toString().toFloat()
            presentador.area(base,altura)
        }
    }

    override fun showArea(area: Float) {
        txvResultado.text="El area es ${area}"
    }

    override fun showPerimetro(perimetro: Float) {
        txvResultado.text="El perimetro es ${perimetro}"
    }

    override fun showError(msg: String) {
        txvResultado.text=msg
    }
}