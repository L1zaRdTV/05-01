import kotlin.math.abs
//Импортируем функцию abs

class Triangle(val a: Point, val b: Point, val c: Point) {
//Объявляем класс Triangle, который принимает в конструкторе три свойства: a, b, c, объекты класса Point.
    private fun area(p1: Point, p2: Point, p3: Point): Double {
        //Объявляем метод area, который принимает точки и возвращает число типа Double, считает площадь .
        return abs((p1.x * (p2.y - p3.y) +
                p2.x * (p3.y - p1.y) +
                p3.x * (p1.y - p2.y)) / 2.0)
            //используем формулу треугольника (исп abs чтоб все было четным)
    }

    fun isValid(): Boolean {
        //смотрим нормальный ли треугольник
        return area(a, b, c) > 0
        //проверяем данные
    }

    fun contains(p: Point): Boolean {
        //смотрим храниться ли точка в треугольнике
        val A = area(a, b, c)
        val A1 = area(p, b, c)
        val A2 = area(a, p, c)
        val A3 = area(a, b, p)
            //вычисляем площади треугольника
        return abs(A - (A1 + A2 + A3)) < 1e-9
            //Проверяем равна ли площадь исходного треугольника сумме трёх маленьких площадей
    }
}
