package com.example.triangulo4a.Modelo

import com.example.triangulo4a.Contratos.ContratoCirculo
import kotlin.math.PI

class CirculoModel: ContratoCirculo.Modelo {

    override fun areaCirculo(radio: Float): Double {
        return PI*radio*radio
    }

    override fun perimetroCirculo(radio: Float): Double {
        return 2*PI*radio
    }

    override fun validaCirculo(radio: Float): Boolean {
        if(radio>0){
            return true
        }
        else{
            return false;
        }
    }
}