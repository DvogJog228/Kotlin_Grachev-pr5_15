fun main()
{
    println("Вичесление функции F(x)")
    println("введите x:")

    val x = readLine()?.toDoubleOrNull() ?: run {
        println("Ошибка ввода")
        return
    }

    val result = if (x <= 2) 1.0 else 1.0

    println("F($x) = $result")
}