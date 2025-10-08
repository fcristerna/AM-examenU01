package com.example.apprectangulo

import java.io.Serializable

class Rectangulo : Serializable {
    var base : Float = 0.0f
    var altura : Float = 0.0f

    constructor() {
        this.base = 0.0f
        this.altura = 0.0f
    }

    fun calculoArea() : Float {
        return base * altura
    }

    fun calculoPerimetro() : Float {
        return 2 * (base + altura)
    }
}