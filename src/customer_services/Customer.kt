package customer_services

// OK

data class Customer(
    val id: Int,
    var name: String,
    val cpf: String,
    var email: String,
    var address: String,
    var phoneNumber: String
) {

    fun updateAddress(address: String) {
        this.address = address
    }

    fun updatePhoneNumber(phoneNumber: String) {
        this.phoneNumber = phoneNumber
    }

    fun updateEmail(email: String) {
        this.email = email
    }
}