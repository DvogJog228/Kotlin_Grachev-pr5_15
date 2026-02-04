fun main()
{
    var a: Double
    var b: Double
    a = readLine()!!.toDouble()
    b = readLine()!!.toDouble()
    a+=1
    if(a>b)
    {
        println("первое число больше второго")
    }
    else if(a<b)
    {
        println("второе число больше второго")
    }
    else if (a==b)
    {
        a = Math.pow(3.0 , 1.0)
    }
    else
    {
        println("они равны")
    }
}