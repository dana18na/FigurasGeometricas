package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Contratos.ContratoCuadrado
import com.example.triangulo4a.Modelo.CuadradoModel

class CuadradoPresenter(private val vista: ContratoCuadrado.Vista): ContratoCuadrado.Presentador {
    private val modelo: ContratoCuadrado.Modelo= CuadradoModel()

    override fun areaC(lado: Float) {

        if(modelo.validaC(lado)==true) {
            val a = modelo.areaC(lado)
            vista.showAreaC(a)
        }else{
            vista.showErrorC(msg="Datos incorrectos")
        }
    }

    override fun perimetroC(lado: Float) {
        if(modelo.validaC(lado)) {
            val a = modelo.areaC(lado)
            vista.showPerimetroC(a)
        }else{
            vista.showErrorC(msg="Datos incorrectos")
        }
    }
}