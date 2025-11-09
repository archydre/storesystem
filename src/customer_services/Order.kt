// OK

package customer_services

import inventory_services.InventoryItem
import java.util.Date

class Order(
    val id: Int,
    val date: Date,
    val customer: Customer,
    private val items: MutableList<OrderItem> = mutableListOf(),
) {

    val totalValue: Double
        get() = items.sumOf {it.subTotal}

    fun addItem(item: OrderItem) {
        this.items.add(item)
    }
    fun removeItem(item: OrderItem) {
        this.items.remove(item)
    }

    fun getItems(): List<OrderItem> {
        return this.items
    }

}