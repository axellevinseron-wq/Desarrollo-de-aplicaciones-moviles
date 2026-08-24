fun main(){

    println("=====VAL y VAR======")

    //val= creo una variable que no va a cambiar
    val direccion = "Egaña 100"
    //direccion = "Egaña 200"

    //var = variable que puede cambiar su valor
    var dia = "lunes"
    println(dia)
    dia = "martes"
    println(dia)

    println("===== String ======")
    //String = Cadena de texto
    //1-tipo de variable, 2- NombreVariable 3- :TipoDeDato, 4- Valor de la variable
    val asignatura: String = "Aplicaciones Moviles"

    println("Asignatura: $asignatura")

    println("===== Numeros ======")

    val cantidadAlumnos: Int = 24
    println("cantidadAlumnos: $cantidadAlumnos")

    val promedio: Double = 6.8
    println("Promedio del curso: $promedio")

    println("===== Boolean ======")

    val estaAprobado: Boolean = true
    val asistencia: Boolean = true

    println("===== Char ======")
    //Char = ''
    val seccion: Char = 'C'

    println("===== Inferencia de datos ======")
    //No es necesario que declare el tipo de dato, kotlin puede deducir cual es

    val ciudad = "Puerto Montt" //String
    val alumnos = 20 //Int

    println("===== Inferencia de datos ======")
    val numero1 = 10
    val numero2 = 5

    val suma = numero1 + numero2
    val resta = numero1 - numero2
    val multiplicacion = numero1 * numero2
    val division = numero1 / numero2
    val modulo = numero1 % numero2

    println(suma)
    println(resta)
    println(multiplicacion)
    println(division)
    println(modulo)

    println("===== Expresiones dentro de String ======")

    //${} permita ejecutar una expresion
    //Dentro de un String
    println("La suma de la operacion es: ${numero1 + numero2}")

    println("===== Comparaciones =====")

    val edadPersona = 20
    val esMayorDeEdad = edadPersona >= 18
    println("Es mayor de edad: $esMayorDeEdad")
    //<
    //>
    //>=
    //<=
    //==
    //!= NOT

    println("===== Operadores Logicos=====")
    //&& = AND = Ambas deben ser true
    //|| = OR = Al menos 1 debe ser verdadero = true

    val tieneEntrada = false
    val estaInvitado = true

    val puedeIngresar = tieneEntrada && estaInvitado
    println("Puede Ingresar : $puedeIngresar")
    val estaInvitadoEvento = tieneEntrada || estaInvitado
    println("Llego invitacion: $estaInvitadoEvento")

}