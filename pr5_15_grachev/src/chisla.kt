fun main()
{
    println("введите 4-значное число:")
    val n = readLine()?.toIntOrNull() ?: return

    if(n !in 1000..9999)
    {
        println("Число должно быть четырехзначным")
        return
    }
    val d1 = n / 1000
    val d2 = (n/100) % 10
    val d3 =(n / 10) % 10
    val d4 = n % 10

    val result = (d1 + d2) == (d3 + d4)

    println("Сумма первых цифр: ${d1 + d2}")
    println("Сумма последних цифр: ${d3 + d4}")
    println("Результат: ${if (result) "Равны" else "Не равны"}")
}