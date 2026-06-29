fun main() {
    // Запрос у пользователя целого числа
    println("Введите целое число:")
    val input = readLine()

    //Преобразование в int
    val number = input?.toIntOrNull()

    if (number == null) {
        println("Некорректный ввод. Пожалуйста, введите целое число.")
        return
    }

    // Определение типа числа
    when {
        number > 0 -> println("Число положительное.")
        number < 0 -> println("Число отрицательное.")
        else -> println("Число равно нулю.")
    }
}