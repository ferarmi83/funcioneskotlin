//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    imprimirNombre()
    println("Cantidad de elementos:")
    var n:Int = readLine()!!.toInt()
    fibonacci(n)
    println("Valor para calcular el factorial:")
    n= readLine()!!.toInt()
    var fac:Int = factorial(n)
    println("El factorial de ${n} es: ${fac}")
}

//Declaración simple de procedimiento
fun imprimirNombre() {
    println("Mi nombre es Fernando Aramayo")
    println("Procedimiento básico")
}
//Declarar procedimiento que recibe un parámetro
fun fibonacci(n: Int) {
    var sem1:Int = 0
    var sem2:Int = 1
    var sem3:Int = 1
    for (i in 1..n) {
        println("Serie[${i}]: ${sem1}")
        sem1=sem2
        sem2=sem3
        sem3= sem1+sem2
    }
    println("Procedimiento con un parámetro")
}
//Declarar función que recibe un parámetro y devuelve un valor entero
fun factorial(n: Int): Int {
    var fac: Int=1;
    for (i in 1..n) {
        fac = fac * i
    }
    return fac
    println("Función con un parámetro")
}

fun fibonacciArray(n: Int): IntArray{
    var result:IntArray=IntArray(n)
    result[0]=0
    result[1]=1
    for (i in 2..n-1) {
        result[i]=result[i-1]+result[i-2]
    }
    return result
}
