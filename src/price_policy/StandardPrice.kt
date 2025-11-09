// OK

package price_policy

import inventory_services.Product

class StandardPrice: PricePolicy {
    override fun calculatePrice(product: Product, quantity: Int): Double {
        return product.price * quantity
    }
}