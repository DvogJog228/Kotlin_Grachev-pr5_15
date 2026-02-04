fun main()
{
    println("Введите цифру от 0 до 9:")
    val digit = readLine()?.toIntOrNull()

    when (digit)
    {
        0 -> println("Ноль")
        1 -> println("Один")
        2 -> println("Два")
        3 -> println("Три")
        4 -> println("Четыре")
        5 -> println("Пять")
        6 -> println("Шесть")
        7 -> println("Семь")
        8 -> println("Весемь")
        8 -> println("Девять")
        else -> println("Ошибка")
    }
}