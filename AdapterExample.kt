import java.math.BigDecimal

fun interface Payments { fun charge(cents: Long) }
fun interface LegacyGateway { fun bill(dollars: BigDecimal) }

class GatewayAdapter(private val gateway: LegacyGateway) : Payments {
    override fun charge(cents: Long) = gateway.bill(BigDecimal.valueOf(cents, 2))
}

fun main() {
    GatewayAdapter { println(it) }.charge(1299)
}
