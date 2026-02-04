fun main()
{
    println("Деньги 1-й сестры:")
    val a = readLine()!!.toInt()

    println("Деньги 2-й сестры:")
    val b = readLine()!!.toInt()

    val diff = Math.abs(a - b)

    if (diff == 0){
        println("Уже равны")
    } else if (a > b) {
        println("1-я даст 2-й: ${diff / 2}")
    } else {
        println("2-я даст 1-й: ${diff / 2}")
    }
}