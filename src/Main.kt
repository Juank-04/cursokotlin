/*fun main () {
    val numero = 5
    val readcount = 10
    println("la suma de esos dos numeros da un total de: ${numero + readcount}")
}*/

/*fun main () {
    val count: Int = 2
    println(count)
}*/

/*fun main () {
    val count: Int = 2
    println ("you have $count unread messages.")
}*/

/*fun main () {
    var count = 0
    count = 10
    println("el valor es $count")
}*/

/*fun main () {
    var count = 10
    println ("tu valor es $count")
    count++
    println("tu valor actualizado es $count")

}*/

/*fun main () {
    val nombre = "Julian "
    val apellido = "Carvajal"
    val combinar = nombre + apellido
    println (combinar)
}*/

/*fun main () {
    val notificacion: Boolean = true
    println("la afirmacion es: $notificacion")
}*/



/*fun main () {
    suma()
}

// FUNCION SUMA
fun suma () {
    val num1 = 1
    val num2 = 5
    val suma = num1 + num2
    println(suma)
}*/

/*fun main () {

    val dia= cumpleaños()
    println ("el mes y dia que cumpleaños es: $dia")

}

fun cumpleaños(): String {
    val mes = "noviembre"
    val dia = "7"
    return "$mes\n$dia"
}*/


//debe tener un tipo explícito

/*fun main (){

    println(birthdayGreeting("julian"))
}

fun birthdayGreeting(name: String): String {
    val nameGreeting = "Happy Birthday, $name"
    val ageGreeting = "You are now 5 years old!"
    return "$nameGreeting\n$ageGreeting"
}*/

/*fun main (){
    println ("Use the val keyword when the value doesn't change. \n" +
            "Use the var keyword when the value can change.\n" +
            "When you define a function, you define the parameters that can be passed to it. \n" +
            "When you call a function, you pass arguments for the parameters.")
}*/

/*fun main() {
    println("New chat message from a friend")
}*/

/*fun main() {
    var discountPercentage: Int = 0
    var offer: String = ""
    val item = "Google Chromecast"
    discountPercentage = 20
    offer = "Sale - Up to $discountPercentage% discount on $item! Hurry up!"

    println(offer)
}*/

/*fun main() {
    val numberOfAdults = 20
    val numberOfKids = 30
    val total = numberOfAdults + numberOfKids
    println("The total party size is: $total")
}*/

/*fun main() {
    val baseSalary = 5000
    val bonusAmount = 1000
    val totalSalary = baseSalary + bonusAmount
    println("Congratulations for your bonus! You will receive a total of $totalSalary (additional bonus).")
}*/

/*fun main() {
    val firstNumber = 10
    val secondNumber = 5
    val result = firstNumber + secondNumber
    println("$firstNumber + $secondNumber = $result")
}*/

/*fun main() {
    val firstNumber = 10
    val secondNumber = 5
    val thirdNumber = 8

    val result = add(firstNumber, secondNumber)
    val anotherResult = add(firstNumber, thirdNumber)

    println("$firstNumber + $secondNumber = $result")
    println("$firstNumber + $thirdNumber = $anotherResult")
}

// Define add() function below this line
fun add (firstNumber:Int, secondNumber:Int): Int {
    val resultado = firstNumber + secondNumber
    return resultado
}*/

/*fun main() {
    val operatingSystem = "Chrome OS"
    val emailId = "sample@gmail.com"

    println(displayAlertMessage(operatingSystem, emailId))
}



fun displayAlertMessage (operatingSystem: String, emailId: String): String {
    val mensaje = "There's a new sign-in request on $operatingSystem for your Google Account $emailId."
    return mensaje
}*/

/*fun main() {
    val Pasos = 4000
    val Calorias = Podometro(Pasos);
    println("Walking $Pasos steps burns $Calorias calories")
}

fun Podometro(Pasos: Int): Double {
    val Calorias_quemadas_por_pasos = 0.04
    val Totalcalorias = Pasos * Calorias_quemadas_por_pasos
    return Totalcalorias
}*/

/*
fun main () {
    val valor = 300
    val valor2 = 250
    println (comparacion(valor,valor2))
}

fun comparacion (valor:Int, valor2:Int):Boolean {
    val formula = valor < valor2
    return formula
}*/