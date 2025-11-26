package com.julian.poo.ejerciciosBasicos



// 1
class Cuadrado(val lado: Double) {

    fun imprimirArea() {
        val area = lado * lado
        println("El área del cuadrado es: $area")
    }
}


    }
}

class Articulo(var nombre: String, var precio: Double) {

    // Constructor secundario
    constructor(nombre: String) : this(nombre, 0.0)
}





class Email(val direccion: String) {

    init {
        if (!direccion.contains("@")) {
            throw IllegalArgumentException("La dirección de correo debe contener @")
        }
    }
}



