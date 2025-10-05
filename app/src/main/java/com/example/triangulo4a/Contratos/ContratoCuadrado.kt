package com.example.triangulo4a.Contratos

interface ContratoCuadrado {
    interface Modelo{
        fun areaC(lado: Float): Float
        fun perimetroC(lado: Float): Float
        fun validaC(lado: Float): Boolean
    }
    interface Vista{
        fun showAreaC(area: Float)
        fun showPerimetroC(perimetro: Float)
        fun showErrorC(msg: String)
    }
    interface Presentador{
        fun areaC(lado: Float)
        fun perimetroC(lado: Float)
    }
}