fun main() {
    val score = 91
    when {
        score >= 90-> println("Оценка: отлично")
        score >= 75-> println("Оценка: хорошо")
        score >= 60-> println("Оценка: удовлетворительно")
        else-> println("Оценка: неудовлетворительно")
    }
}