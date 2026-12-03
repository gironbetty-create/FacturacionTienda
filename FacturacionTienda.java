/**
 * Clase principal de facturación de la tienda.
 */
public class FacturacionTienda {

  /**
   * Método principal que ejecuta el programa y muestra el importe total.
   *
   * @param args argumentos recibidos desde la línea de comandos
  */
  public static void main(String[] args) {
    // Prueba de funcionamiento:
    // precioBase = 100.0, unidades = 2, tipoCliente = 1 (estudiante), conEnvio = true
    double resultado = calc(100.0, 2, 1, true);
    System.out.println("Importe total a pagar: " + resultado);
  }

  /**
   * Calcula el importe total aplicando descuentos, gastos de envío e IVA.
   *
   * @param p precio base del producto
   * @param c cantidad de unidades
   * @param t tipo de cliente
   * @param e indica si se aplica el envío
   * @return importe total a pagar
  */
  public static double calc(double p, int c, int t, boolean e) {
    double subtotal = p * c;

    // Descuento según tipo de cliente: 1 = Estudiante (10%), 2 = Jubilado (15%)
    if (t == 1) {
      subtotal = subtotal - (subtotal * 0.10);
    } else if (t == 2) {
      subtotal = subtotal - (subtotal * 0.15);
    }

    // Recargo por gastos de envío urgente a domicilio
    if (e) {
      subtotal = subtotal + 4.95;
    }

    // Impuesto general indirecto (IVA 21%)
    double total = subtotal * 1.21;
    return total;
  }
}
