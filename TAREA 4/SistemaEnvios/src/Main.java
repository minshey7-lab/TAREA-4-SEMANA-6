import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int opcion = 0;

        while (opcion != 3) {

            System.out.println("\n===== SISTEMA DE ENVÍOS =====");
            System.out.println("1. Registrar envío nacional");
            System.out.println("2. Registrar envío internacional");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(entrada.nextLine());

                if (opcion == 1) {

                    System.out.println("\n--- ENVÍO NACIONAL ---");

                    String codigo;

                    do {
                        System.out.print("Ingrese el código del envío: ");
                        codigo = entrada.nextLine();

                        if (codigo.trim().isEmpty()) {
                            System.out.println("EL CODIGO NO PUEDE QUEDAR VACIO!.");
                        }

                    } while (codigo.trim().isEmpty());

                    String destinatario;

                    do {
                        System.out.print("Ingrese el nombre del destinatario: ");
                        destinatario = entrada.nextLine();

                        if (destinatario.trim().isEmpty()) {
                            System.out.println("EL NOMBRE NO PUEDE QUEDAR VACIO!.");
                        }

                    } while (destinatario.trim().isEmpty());

                    double peso = 0;

                    while (peso <= 0) {

                        try {
                            System.out.print("Ingrese el peso en kilogramos: ");
                            peso = Double.parseDouble(entrada.nextLine());

                            if (peso <= 0) {
                                System.out.println("El peso debe ser mayor que cero.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Ingrese un número válido.");
                        }
                    }

                    String departamento;

                    do {
                        System.out.print("Ingrese el departamento de destino: ");
                        departamento = entrada.nextLine();

                        if (departamento.trim().isEmpty()) {
                            System.out.println("EL DEPARTAMENTO NO PUEDE QUEDAR VACIO!.");
                        }

                    } while (departamento.trim().isEmpty());

                    double distancia = 0;

                    while (distancia <= 0) {

                        try {
                            System.out.print("Ingrese la distancia en kilómetros: ");
                            distancia = Double.parseDouble(entrada.nextLine());

                            if (distancia <= 0) {
                                System.out.println("La distancia debe ser mayor que cero.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Ingrese un número válido.");
                        }
                    }

                    Envio envio = new EnvioNacional(
                            codigo,
                            destinatario,
                            peso,
                            departamento,
                            distancia
                    );

                    System.out.println("\n--- RESUMEN DEL ENVÍO ---");
                    envio.mostrarResumen(true);

                } else if (opcion == 2) {

                    System.out.println("\n--- ENVÍO INTERNACIONAL ---");

                    String codigo;

                    do {
                        System.out.print("Ingrese el código del envío: ");
                        codigo = entrada.nextLine();

                        if (codigo.trim().isEmpty()) {
                            System.out.println("//NO SE INGRESO NINGUN CODIGO// " );
                            System.out.println( "//INGRESE EL CODIGO DE NUEVO//");
                        }

                    } while (codigo.trim().isEmpty());

                    String destinatario;

                    do {
                        System.out.print("Ingrese el nombre del destinatario: ");
                        destinatario = entrada.nextLine();

                        if (destinatario.trim().isEmpty()) {
                            System.out.println("EL NOMBRE NO PUEDE QUEDARA VACIO.");
                        }

                    } while (destinatario.trim().isEmpty());

                    double peso = 0;

                    while (peso <= 0) {

                        try {
                            System.out.print("Ingrese el peso en kilogramos: ");
                            peso = Double.parseDouble(entrada.nextLine());

                            if (peso <= 0) {
                                System.out.println("El peso debe ser mayor que cero.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Ingrese un número válido.");
                        }
                    }

                    String pais;

                    do {
                        System.out.print("Ingrese el país de destino: ");
                        pais = entrada.nextLine();

                        if (pais.trim().isEmpty()) {
                            System.out.println("EL PAIS NO PUEDE QUEDAR VACIO!.");
                        }

                    } while (pais.trim().isEmpty());

                    Envio envio = new EnvioInternacional(
                            codigo,
                            destinatario,
                            peso,
                            pais
                    );

                    System.out.println("\n--- RESUMEN DEL ENVÍO ---");
                    envio.mostrarResumen(true);

                } else if (opcion == 3) {

                    System.out.println("___Gracias por la preferencias -GUATEX.___");

                } else {

                    System.out.println("Opción inválida. Seleccione 1, 2 o 3.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Debe ingresar una opción válida.");
            }
        }

        entrada.close();
    }
}