fun main() {
    val dayNumber = 3
    when (dayNumber) {
        1-> println("Понедельник")
        2-> println("Вторник")
        3-> println("Среда")
        4-> println("Четверг")
        5-> println("Пятница")
        6, 7-> println("Выходной день")
        else-> println("Некорректный номер дня")
    }
}