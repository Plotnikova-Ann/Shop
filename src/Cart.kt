class Cart {
    private val items = mutableListOf<Product>()
    var totalPrice = 0
        private set
    fun addProduct(product: Product) {
        items.add(product)
        totalPrice += product.price
        println("'${product.name}' добавлен в корзину!")
    }
    fun showCart() {
        if (items.isEmpty()) {
            println("\n Корзина пуста")
            return
        }
        println("\n=== ВАША КОРЗИНА ===")
        items.forEachIndexed { index, product ->
            println("${index + 1}. ${product.name} - ${product.price} руб.")
        }
        println("====================")
        println(" Общая сумма: $totalPrice руб.")
    }
    fun checkout(): Boolean {
        if (items.isEmpty()) {
            println("\nКорзина пуста!")
            return false
        }

        println("\n=== ЗАКАЗ ОФОРМЛЕН ===")
        showCart()
        println("\nСпасибо за покупку!")

        items.clear()
        totalPrice = 0
        return true
    }
}