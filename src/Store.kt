import inventory_services.Inventory
import inventory_services.Product

object Store {

    private val _inventory = Inventory

    init {
        println("Creating Store")
        println("Inventory is: $_inventory")
    }
}