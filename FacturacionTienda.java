/**
 * Clase principal de facturación de la tienda.
 */
public class FacturacionTienda {

  private static final int CLIENTE_ESTUDIANTE = 1;
  private static final int CLIENTE_JUBILADO = 2;
  private static final double DESCUENTO_ESTUDIANTE = 0.10;
  private static final double DESCUENTO_JUBILADO = 0.15;
  private static final double GASTOS_ENVIO = 4.95;
  private static final double IVA = 0.21;
  /**
   * Método principal que ejecuta el programa y muestra el importe total.
   *
   * @param args argumentos recibidos desde la línea de comandos
  */

  public static void main(String[] args) {
    // Prueba de funcionamiento:
    double precioBase = 100.0;
    int cantidadUnidades = 2;
    int tipoCliente = CLIENTE_ESTUDIANTE;
    boolean envio = true;

    double resultado = calcularTotal(precioBase, cantidadUnidades, tipoCliente, envio);
    System.out.println("Importe total a pagar: " + resultado);
  }

  /**
   * Calcula el importe total aplicando descuentos, gastos de envío e IVA.
   *
   * @param precioBase precio base del producto
   * @param cantidadUnidades cantidad de unidades
   * @param tipoCliente tipo de cliente
   * @param envio indica si se aplica el envío
   * @return importe total a pagar
  */
  public static double calcularTotal(double precioBase,
      int cantidadUnidades, int tipoCliente, boolean envio) {
    double subtotal = precioBase * cantidadUnidades;

    // Descuento según tipo de cliente: 1 = Estudiante (10%), 2 = Jubilado (15%)

    subtotal = aplicarDescuento(tipoCliente, subtotal);

    // Recargo por gastos de envío urgente a domicilio
    if (envio) {
      subtotal += GASTOS_ENVIO;
    }
    return calcularimporteconIva(subtotal);
  }

  private static double calcularimporteconIva(double subtotal) {
    // Impuesto general indirecto (IVA 21%)
    double importeTotal = subtotal * (1 + IVA);
    return importeTotal;
  }

  private static double aplicarDescuento(int tipoCliente, double subtotal) {
    if (tipoCliente == CLIENTE_ESTUDIANTE) {
      subtotal *= 1 - DESCUENTO_ESTUDIANTE;
    } else if (tipoCliente == CLIENTE_JUBILADO) {
      subtotal *= 1 - DESCUENTO_JUBILADO;
    }
    return subtotal;
  }
}
