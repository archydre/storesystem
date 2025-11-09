package inventory_services// OK


/*
* Quem vai passar o Produto para os métodos é classe geral Loja através de um catálogo de produtos, ou seja, um Map<Int, Produto>
*
* */

object Inventory {

    private val items: MutableMap<Int, InventoryItem> = mutableMapOf()

    init {
        println("Creating an inventory...")
    }

    fun getItemById(id: Int): InventoryItem?{
        return items[id]
    }

    fun registerProduct(product: Product){
        items[product.id] = InventoryItem(product)
    }

    fun addStock(product: Product, quantity: Int){
        items[product.id]?.increaseQuantity(quantity)
    }

    fun decreaseStock(product: Product, quantity: Int){
        items[product.id]?.decreaseQuantity(quantity)
    }

    fun checkAvailability(product: Product, quantity: Int): Boolean{
        return items.containsKey(product.id)
    }

    fun getQuantity(product: Product): Int{
        return items[product.id]?.quantity ?: 0
    }
}