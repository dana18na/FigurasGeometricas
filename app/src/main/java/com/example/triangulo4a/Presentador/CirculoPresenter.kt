package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Contratos.ContratoCirculo
import com.example.triangulo4a.Modelo.CirculoModel

class CirculoPresenter(val vista: ContratoCirculo.Vista): ContratoCirculo.Presentador {
    private val modelo: ContratoCirculo.Modelo= CirculoModel()
    override fun areaCirculo(radio: Float) {
        if(modelo.validaCirculo(radio)==true) {
            val a = modelo.areaCirculo(radio)
            vista.showAreaCirculo(a)
        }else{
            vista.showErrorCirculo(msg="Datos incorrectos")
        }

    }

    override fun perimetroCirculo(radio: Float) {
        if(modelo.validaCirculo(radio)==true) {
            val a = modelo.perimetroCirculo(radio)
            vista.showPerimetroCirculo(a)
        }else{
            vista.showErrorCirculo(msg="Datos incorrectos")
        }
    }

}