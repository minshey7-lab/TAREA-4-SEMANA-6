public class EnvioInternacional extends Envio {

    private String pais;

    public EnvioInternacional(String codigo, String destinatario, double peso,
                              String pais) {

        super(codigo, destinatario, peso);

        this.pais = pais;
    }

    public String getPais() {
        return pais;
    }

    @Override
    public double calcularCostoFinal() {
        return calcularCostoBase() + 75 + (calcularCostoBase() * 0.12);
    }

    @Override
    public void mostrarResumen(boolean desglose) {

        System.out.println("Código: " + getCodigo());
        System.out.println("Destinatario: " + getDestinatario());
        System.out.println("País: " + pais);

        if (desglose) {
            System.out.println("Peso del paquete: " + getPeso() + " kg");

            double costoBase = calcularCostoBase();
            double recargo = costoBase * 0.12;

            System.out.println("Costo base: Q" +
                    String.format("%.2f", costoBase));

            System.out.println("Cargo internacional: Q75.00");

            System.out.println("Recargo del 12%: Q" +
                    String.format("%.2f", recargo));
        }

        System.out.println("Costo final: Q" +
                String.format("%.2f", calcularCostoFinal()));
    }
}