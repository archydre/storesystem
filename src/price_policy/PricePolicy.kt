// OK

package price_policy

import inventory_services.Product

interface PricePolicy {
    fun calculatePrice(product: Product, quantity: Int): Double
}