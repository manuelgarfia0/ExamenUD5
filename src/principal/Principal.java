package principal;

import java.util.Arrays;
import java.util.Scanner;

import exception.ModeloException;
import mando.*;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Mando[] mandos = new Mando[5];
        boolean continuar = true;

        try {

            inicializarMandos(mandos);
            Arrays.sort(mandos);

            while (continuar) {

                mostrarMenu();
                int opcion = leerOpcion(sc);

                if (opcion == 0) {
                    continuar = false;
                    System.out.println("Saliendo...");
                } else if (opcion == 1) {
                    listar(mandos);
                } else if (opcion == 2) {
                    cambiarEstado(mandos, sc);
                } else if (opcion == 3) {
                    operarMando(mandos, sc);
                } else {
                    System.out.println("Opción no válida");
                }
            }

        } catch (ModeloException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            sc.close();
        }
    }

    // ---------------- INICIALIZAR ----------------

    private static void inicializarMandos(Mando[] mandos) throws ModeloException {

        mandos[0] = new MandoTelevision("SamsungTV", 299.99);
        mandos[1] = new MandoMinicadena("SonyAudio", 149.99);
        mandos[2] = new MandoAspiradora("DysonV11", 199.99);
        mandos[3] = new MandoAireAcondicionado("DaikinAC", 399.99, 24);
        mandos[4] = new MandoTelevision("LGSmart", 279.99);
    }

    // ---------------- MENÚ ----------------

    private static void mostrarMenu() {

        System.out.println("\n===== MENÚ =====");
        System.out.println("1. Listar mandos");
        System.out.println("2. Encender/Apagar mando");
        System.out.println("3. Usar mando (automático)");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    private static int leerOpcion(Scanner sc) {

        while (!sc.hasNextInt()) {
            System.out.print("Introduce número válido: ");
            sc.next();
        }

        int op = sc.nextInt();
        sc.nextLine();
        return op;
    }

    // ---------------- LISTAR ----------------

    private static void listar(Mando[] mandos) {

        System.out.println("\n--- LISTADO ---");

        for (int i = 0; i < mandos.length; i++) {
            System.out.println(i + " -> " + mandos[i]);
        }
    }

    // ---------------- ENCENDER / APAGAR ----------------

    private static void cambiarEstado(Mando[] mandos, Scanner sc) {

        int i = seleccionar(mandos, sc);

        if (i >= 0) {

            if (mandos[i].isEncendido()) {
                mandos[i].apagar();
                System.out.println("Apagado");
            } else {
                mandos[i].encender();
                System.out.println("Encendido");
            }
        }
    }

    // ---------------- USO DEL MANDO ----------------

    private static void operarMando(Mando[] mandos, Scanner sc) {

        int i = seleccionar(mandos, sc);

        if (i < 0) return;

        Mando m = mandos[i];

        if (!m.isEncendido()) {
            System.out.println("El mando está apagado");
            return;
        }

        boolean volver = false;

        while (!volver) {

            System.out.println("\n--- USO DE: " + m.getModelo() + " ---");

            // TV
            if (m instanceof MandoTelevision tv) {

                System.out.println("1. Subir canal");
                System.out.println("2. Bajar canal");
                System.out.println("3. Subir volumen");
                System.out.println("4. Bajar volumen");
                System.out.println("0. Volver");

                int op = sc.nextInt();
                sc.nextLine();

                switch (op) {
                    case 1 -> tv.subirCanal();
                    case 2 -> tv.bajarCanal();
                    case 3 -> tv.subirVolumen();
                    case 4 -> tv.bajarVolumen();
                    case 0 -> volver = true;
                    default -> System.out.println("Opción no válida");
                }
            }

            // MINICADENA
            else if (m instanceof MandoMinicadena mini) {

                System.out.println("1. Subir volumen");
                System.out.println("2. Bajar volumen");
                System.out.println("0. Volver");

                int op = sc.nextInt();
                sc.nextLine();

                switch (op) {
                    case 1 -> mini.subirVolumen();
                    case 2 -> mini.bajarVolumen();
                    case 0 -> volver = true;
                    default -> System.out.println("Opción no válida");
                }
            }

            // ASPIRADORA
            else if (m instanceof MandoAspiradora asp) {

                System.out.println("1. Subir velocidad");
                System.out.println("2. Bajar velocidad");
                System.out.println("0. Volver");

                int op = sc.nextInt();
                sc.nextLine();

                switch (op) {
                    case 1 -> asp.subirVelocidad();
                    case 2 -> asp.bajarVelocidad();
                    case 0 -> volver = true;
                    default -> System.out.println("Opción no válida");
                }
            }

            // AIRE ACONDICIONADO
            else if (m instanceof MandoAireAcondicionado aire) {

                System.out.println("1. Cambiar modo");
                System.out.println("2. Subir temperatura");
                System.out.println("3. Bajar temperatura");
                System.out.println("4. Subir velocidad");
                System.out.println("5. Bajar velocidad");
                System.out.println("0. Volver");

                int op = sc.nextInt();
                sc.nextLine();

                switch (op) {
                    case 1 -> aire.cambiarModo();
                    case 2 -> aire.subirTemperatura();
                    case 3 -> aire.bajarTemperatura();
                    case 4 -> aire.subirVelocidad();
                    case 5 -> aire.bajarVelocidad();
                    case 0 -> volver = true;
                    default -> System.out.println("Opción no válida");
                }
            }

            System.out.println(m);
        }
    }

    // ---------------- SELECCIÓN SEGURA ----------------

    private static int seleccionar(Mando[] mandos, Scanner sc) {

        listar(mandos);

        System.out.print("Selecciona mando: ");
        int i = leerOpcion(sc);

        int resultado = -1;

        if (i >= 0 && i < mandos.length) {
            resultado = i;
        } else {
            System.out.println("Índice inválido");
        }

        return resultado;
    }
}