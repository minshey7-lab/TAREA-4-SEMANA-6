public class Envio {

    private String codigo;
    private String destinatario;
    private double peso;

    public Envio(String codigo, String destinatario, double peso) {
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.peso = peso;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public double getPeso() {
        return peso;
    }

    public double calcularCostoBase() {
        return peso * 10;
    }

    public double calcularCostoFinal() {
        return calcularCostoBase();
    }

    public void mostrarResumen() {
        System.out.println("Código: " + codigo);
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Costo final: Q" + String.format("%.2f", calcularCostoFinal()));
    }

    public void mostrarResumen(boolean desglose) {
        System.out.println("Código: " + codigo);
        System.out.println("Destinatario: " + destinatario);

        if (desglose) {
            System.out.println("Peso del paquete: " + peso + " kg");
            System.out.println("Costo base: Q" + String.format("%.2f", calcularCostoBase()));
            System.out.println("Cargos adicionales: Q" +
                    String.format("%.2f", calcularCostoFinal() - calcularCostoBase()));
        }

        System.out.println("Costo final: Q" + String.format("%.2f", calcularCostoFinal()));
    }
}