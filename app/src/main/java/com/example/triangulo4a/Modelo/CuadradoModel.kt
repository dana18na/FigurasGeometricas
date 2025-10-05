package com.example.triangulo4a.Modelo

import com.example.triangulo4a.Contratos.ContratoCuadrado

class CuadradoModel: ContratoCuadrado.Modelo {
    override fun areaC(lado: Float): Float {
        return 4*lado
    }

    override fun perimetroC(lado: Float): Float {
        return lado*lado
    }

    override fun validaC(lado: Float): Boolean {
        if(lado>0){
            return true
        }else{
            return false
        }
    }

}