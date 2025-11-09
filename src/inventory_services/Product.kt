package inventory_services// OK

class Product(
    val id: Int,
    name: String,
    defaultPrice: Double
) {
    var price = defaultPrice
        private set
    var name = name
        private set

    fun updatePrice(newPrice: Double) {
        if (newPrice >= 0) {
            this.price = newPrice
        } else {
            println("Price cannot be negative")
        }
    }

    fun updateName(name: String) {
        this.name = name
    }

    override fun toString(): String {
        return name
    }
}