package inventory_services// OK

class InventoryItem(
    val product: Product,
    quantity: Int = 0
) {
    var quantity = quantity
        private set

    init {
        require(quantity >= 0) { "Quantity must be positive" }
    }

    fun increaseQuantity(quantity: Int) {
        this.quantity += quantity
    }

    fun decreaseQuantity(quantity: Int) {
        if (this.quantity >= quantity) {
            this.quantity -= quantity
            return
        }
        println("you cannot decrease to a negative quantity, there are ${this.quantity} items")
    }

    override fun toString(): String {
        return "InventoryItem(product=$product, quantity=$quantity)"
    }
}