public class EnvioNacional extends Envio {

    private String departamento;
    private double distancia;

    public EnvioNacional(String codigo, String destinatario, double peso,
                         String departamento, double distancia) {

        super(codigo, destinatario, peso);

        this.departamento = departamento;
        this.distancia = distancia;
    }

    public String getDepartamento() {
        return departamento;
    }

    public double getDistancia() {
        return distancia;
    }

    @Override
    public double calcularCostoFinal() {
        return calcularCostoBase() + (distancia * 0.50);
    }

    @Override
    public void mostrarResumen(boolean desglose) {

        System.out.println("Código: " + getCodigo());
        System.out.println("Destinatario: " + getDestinatario());
        System.out.println("Departamento: " + departamento);

        if (desglose) {
            System.out.println("Peso del paquete: " + getPeso() + " kg");
            System.out.println("Costo base: Q" +
                    String.format("%.2f", calcularCostoBase()));

            double cargoDistancia = distancia * 0.50;

            System.out.println("Cargo por distancia: Q" +
                    String.format("%.2f", cargoDistancia));
        }

        System.out.println("Costo final: Q" +
                String.format("%.2f", calcularCostoFinal()));
    }
}