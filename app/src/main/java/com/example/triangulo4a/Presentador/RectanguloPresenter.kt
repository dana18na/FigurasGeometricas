package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Contratos.ContratoRectangulo
import com.example.triangulo4a.Modelo.RectanguloModel

class RectanguloPresenter(private val vista: ContratoRectangulo.Vista) : ContratoRectangulo.Presentador {

    private val modelo: ContratoRectangulo.Modelo= RectanguloModel()

    override fun area(base: Float, altura: Float) {
        if(modelo.valida(base, altura)==true) {
            val a = modelo.area(base, altura)
            vista.showArea(a)
        }else{
            vista.showError(msg="Datos incorrectos")
        }

    }

    override fun perimetro(base: Float, altura: Float) {
        if(modelo.valida(base, altura)) {
            val a = modelo.area(base, altura)
            vista.showArea(a)
        }else{
            vista.showError(msg="Datos incorrectos")
        }
    }
}