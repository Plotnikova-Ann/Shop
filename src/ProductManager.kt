class ProductManager {
    private val products = listOf(
        Product("Конструктор", 1500, "6+"),
        Product("Кукла", 800, "3+"),
        Product("Машинка", 500, "3+"),
        Product("Мяч", 300, "5+"),
        Product("Пазл", 400, "4+"),
        Product("Краски", 250, "3+")
    )
    fun showProducts() {
        println("\n=== КАТАЛОГ ТОВАРОВ ===")
        products.forEachIndexed { index, product ->
            print("${index + 1}. ")
            product.display()
        }
    }
    fun getProductByIndex(index: Int): Product? {
        return if (index in 1..products.size) {
            products[index - 1]
        } else {
            null
        }
    }
    fun getProductsCount(): Int {
        return products.size
    }
}