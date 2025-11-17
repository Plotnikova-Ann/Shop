data class Product(
    val name: String,
    val price: Int,
    val age: String
) {
    fun display() {
        println("$name - $price руб. (возраст: $age)")
    }
}