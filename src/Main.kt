fun readDouble(prompt: String): Double {
    //Объявляем функцию readDouble, которая принимает строку prompt приглашение к вводу, и возвращает число типа Double.
    while (true) {
        //Запускаем бесконечный цикл, чтобы повторять запрос ввода, пока пользователь не введёт корректное число.
        print(prompt)
        //Выводим приглашение на экран.
        val input = readLine()
        //Читаем строку, введённую пользователем.
        try {
            if (input != null) return input.toDouble()
        } catch (e: NumberFormatException) {
            println("Ошибка: введите корректное число.")
        }
        //Пытаемся преобразовать введённую строку в число Double.
        //Если нек то ошиб

    }
}

fun main() {
    println("Введите координаты вершин треугольника:")

    val ax = readDouble("Ax: ")
    val ay = readDouble("Ay: ")
    val bx = readDouble("Bx: ")
    val by = readDouble("By: ")
    val cx = readDouble("Cx: ")
    val cy = readDouble("Cy: ")
    // С помощью функции readDouble последовательно запрашиваем координаты
    val a = Point(ax, ay)
    val b = Point(bx, by)
    val c = Point(cx, cy)
    //Создаём объекты класса Point — вершины треугольника с введёнными кооzрдинатами.
    val triangle = Triangle(a, b, c)
    //Создаём объект класса Triangle, передавая три вершины.
    if (!triangle.isValid()) {
        println("Введённые точки не образуют треугольник (площадь равна 0).")
        return
    }
    //Проверяем, что треугольник корректный
    println("Введите координаты точки для проверки:")

    val px = readDouble("Px: ")
    val py = readDouble("Py: ")
    //Считываем координаты точки, которую будем проверять.
    val point = Point(px, py)
    //Создаём объект Point с этими координатами.
    if (triangle.contains(point)) {
        println("Точка находится внутри треугольника.")
    } else {
        println("Точка находится вне треугольника.")
        //Вызываем метод contains объекта triangle
    }
}
