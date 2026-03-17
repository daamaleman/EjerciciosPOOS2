/**
 * Clase que representa una Cuenta Bancaria con Encapsulación.
 */
class CuentaBancaria(
    private val numeroCuenta: String,
    private var saldo: Double // Usamos 'var' porque el saldo cambiará
) {

    // Método para agregar dinero de forma segura
    fun depositar(monto: Double) {
        if (monto > 0) {
            saldo += monto
            println("✅ Depósito exitoso de $${monto} en la cuenta $numeroCuenta.")
        } else {
            println("❌ Error: El monto a depositar debe ser mayor a cero.")
        }
    }

    // Método para retirar dinero con validación de fondos
    fun retirar(monto: Double) {
        if (monto <= 0) {
            println("❌ Error: El monto a retirar debe ser positivo.")
        } else if (monto > saldo) {
            println("❌ Fondos insuficientes. Intento de retiro: $${monto}. Saldo actual: $${saldo}.")
        } else {
            saldo -= monto
            println("💸 Retiro exitoso de $${monto}. Nuevo saldo: $${saldo}.")
        }
    }

    // Método para obtener el saldo actual (Acceso controlado)
    fun consultarSaldo() {
        println("--- ESTADO DE CUENTA ---")
        println("Cuenta: $numeroCuenta")
        println("Saldo disponible: $${saldo}")
        println("------------------------\n")
    }
}

fun main() {
    // Crear una cuenta con un saldo inicial de $500.00
    val miCuenta = CuentaBancaria("NICH-8829-01", 500.0)

    // Consultar saldo inicial
    miCuenta.consultarSaldo()

    // Realizar movimientos
    miCuenta.depositar(200.0)
    miCuenta.retirar(150.0)

    // Intentar un retiro mayor al saldo (esto fallará por seguridad)
    miCuenta.retirar(1000.0)

    // Ver saldo final
    miCuenta.consultarSaldo()
}