// OK

class InventoryItem(val product: Product, quantity: Int) {
    var quantity = quantity
        private set

    init {
        require(quantity >= 0) { "Quantity must be positive" }
    }

    fun increaseQuantity(quantity: Int) {
        this.quantity += quantity
    }

    fun decreaseQuantity(quantity: Int) {
        this.quantity -= quantity
    }
}