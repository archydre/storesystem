// OK

package customer_services

import inventory_services.Product
import price_policy.PricePolicy
import price_policy.StandardPrice

class OrderItem(
    var quantity: Int,
    val product: Product,
    val price: PricePolicy = StandardPrice(),
) {
    val subTotal: Double
        get() = price.calculatePrice(product, quantity)
}