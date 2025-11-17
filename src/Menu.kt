class Menu {
    private val productManager = ProductManager()
    private val cart = Cart()
    fun start() {
        println("=== ДЕТСКИЙ МАГАЗИН 'РАДОСТЬ' ===")
        println("Добро пожаловать!")
        while (true) {
            showMainMenu()
            when (readLine()) {
                "1" -> showProducts()
                "2" -> addToCart()
                "3" -> cart.showCart()
                "4" -> cart.checkout()
                "0" -> {
                    println("Спасибо за посещение! До свидания!")
                    return
                }
                else -> println("Неверный выбор! Попробуйте снова.")
            }
        }
    }
    private fun showMainMenu() {
        println("\n=== ГЛАВНОЕ МЕНЮ ===")
        println("1 - Каталог товаров")
        println("2 - Добавить в корзину")
        println("3 - Корзина")
        println("4 - Оформить заказ")
        println("0 - Выйти")
        print("Выберите действие: ")
    }
    private fun showProducts() {
        productManager.showProducts()
    }
    private fun addToCart() {
        productManager.showProducts()
        print("\nВведите номер товара: ")
        val choice = readLine()?.toIntOrNull()
        if (choice == null) {
            println("Неверный номер!")
            return
        }
        val product = productManager.getProductByIndex(choice)
        if (product == null) {
            println("Товар не найден!")
        } else {
            cart.addProduct(product)
        }
    }
}