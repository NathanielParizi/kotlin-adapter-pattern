object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        val amounts = mutableListOf<String>()
        val payments: Payments = GatewayAdapter { amounts.add(it.toPlainString()) }
        payments.charge(5)
        check(amounts == listOf("0.05"))
        println("Tests passed")
    }
}
