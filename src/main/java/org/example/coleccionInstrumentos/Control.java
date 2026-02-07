package org.example.coleccionInstrumentos;

import java.util.ArrayList;
import java.util.Scanner;

public class Control {
    private ColeccionInstrumentos coleccionInstrumentos;
    private Scanner sc;

    public Control() {
        coleccionInstrumentos = new ColeccionInstrumentos();
        sc = new Scanner(System.in);
    }

    public void desplegarMenu() {
        int opc = -1;
        while (opc != 11) {
            System.out.println("\n========== MENU DE CONSULTAS ==========");
            System.out.println("1. Mostrar coleccion");
            System.out.println("2. Consulta por autor");
            System.out.println("3. Consulta por forma");
            System.out.println("4. Consulta por tipo");
            System.out.println("5. Consulta por condicion");
            System.out.println("6. Ordenar por clave");
            System.out.println("7. Ordenar por autor");
            System.out.println("8. Agregar instrumento");
            System.out.println("9. Eliminar instrumento");
            System.out.println("10. Consulta por condicion y evaluacion");
            System.out.println("11. Salir");
            System.out.print("Selecciona una opcion: ");

            opc = sc.nextInt();
            sc.nextLine();
            opcSeleccionada(opc);
        }
    }

    public void opcSeleccionada(int opc) {
        switch (opc) {
            case 1 -> desplegarInstrumentos();
            case 2 -> consultarPorAutor();
            case 3 -> consultarPorForma();
            case 4 -> consultarPorTipo();
            case 5 -> consultarPorCondicion();
            case 6 -> ordenarClave();
            case 7 -> ordenarAutor();
            case 8 -> agregarInstrumento();
            case 9 -> eliminarInstrumento();
            case 10 -> consultarPorCondicionEvaluacion();
            case 11 -> System.out.println("Saliendo del sistema...");
            default -> System.out.println("Opcion invalida");
        }
    }

    public void desplegarInstrumentos() {
        imprimirLista(coleccionInstrumentos.getColeccion());
    }

    public void consultarPorAutor() {
        System.out.print("Ingresa el autor: ");
        String autor = sc.nextLine();
        imprimirLista(coleccionInstrumentos.consultarPorAutor(autor));
    }

    public void consultarPorTipo() {
        System.out.println("1. Identificar");
        System.out.println("2. Tratar");
        int opc = sc.nextInt();
        sc.nextLine();

        Instrumento.Tipo tipo = (opc == 1)
                ? Instrumento.Tipo.IDENTIFICAR
                : Instrumento.Tipo.TRATAR;

        imprimirLista(coleccionInstrumentos.consultarPorTipo(tipo));
    }

    public void consultarPorForma() {
        System.out.println("1. Test");
        System.out.println("2. Escala");
        System.out.println("3. Cuestionario");
        int opc = sc.nextInt();
        sc.nextLine();

        Instrumento.Forma forma = switch (opc) {
            case 1 -> Instrumento.Forma.TEST;
            case 2 -> Instrumento.Forma.ESCALA;
            case 3 -> Instrumento.Forma.CUESTIONARIO;
            default -> null;
        };

        if (forma != null)
            imprimirLista(coleccionInstrumentos.consultarPorForma(forma));
        else
            System.out.println("Opcion invalida");
    }

    public void consultarPorCondicion() {
        Instrumento.Condicion condicion = seleccionarCondicion();
        if (condicion != null)
            imprimirLista(coleccionInstrumentos.consultarPorCondicion(condicion));
    }

    public void consultarPorCondicionEvaluacion() {
        Instrumento.Condicion condicion = seleccionarCondicion();
        if (condicion == null) return;

        System.out.print("Debe ser evaluable? (true/false): ");
        boolean evaluable = Boolean.parseBoolean(sc.nextLine());

        ArrayList<Instrumento> resultado =
                coleccionInstrumentos.consultarPorCondicionEvaluacion(condicion, evaluable);

        imprimirLista(resultado);
    }


    private Instrumento.Condicion seleccionarCondicion() {
        System.out.println("1. Estres");
        System.out.println("2. Ansiedad");
        System.out.println("3. Ambos");
        int opc = sc.nextInt();
        sc.nextLine();

        return switch (opc) {
            case 1 -> Instrumento.Condicion.ESTRES;
            case 2 -> Instrumento.Condicion.ANSIEDAD;
            case 3 -> Instrumento.Condicion.AMBOS;
            default -> {
                System.out.println("Opcion invalida");
                yield null;
            }
        };
    }

    public void ordenarClave() {
        imprimirLista(coleccionInstrumentos.ordenarPorClave());
    }

    public void ordenarAutor() {
        imprimirLista(coleccionInstrumentos.ordenarPorPrimerAutor());
    }

    public void agregarInstrumento() {
        try {
            System.out.print("Clave: ");
            int clave = Integer.parseInt(sc.nextLine());

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Autor: ");
            String autor = sc.nextLine();

            Instrumento.Condicion condicion = seleccionarCondicion();

            System.out.println("Forma: 1.Test 2.Escala 3.Cuestionario");
            int f = Integer.parseInt(sc.nextLine());
            Instrumento.Forma forma = (f == 1) ? Instrumento.Forma.TEST :
                    (f == 2) ? Instrumento.Forma.ESCALA :
                            Instrumento.Forma.CUESTIONARIO;

            System.out.println("Tipo: 1.Identificar 2.Tratar");
            int t = Integer.parseInt(sc.nextLine());
            Instrumento.Tipo tipo = (t == 1)
                    ? Instrumento.Tipo.IDENTIFICAR
                    : Instrumento.Tipo.TRATAR;

            System.out.print("Es confiable? (true/false): ");
            boolean confiable = Boolean.parseBoolean(sc.nextLine());

            System.out.print("Es evaluable? (true/false): ");
            boolean evaluable = Boolean.parseBoolean(sc.nextLine());

            System.out.print("Cita: ");
            String cita = sc.nextLine();

            Instrumento nuevo = new Instrumento(
                    clave, nombre, autor, tipo, condicion, forma,
                    confiable, evaluable, cita
            );

            coleccionInstrumentos.agregarInstrumento(nuevo);
            System.out.println("Instrumento agregado correctamente");

        } catch (Exception e) {
            System.out.println("Error al ingresar datos");
        }
    }

    public void eliminarInstrumento() {
        System.out.print("Clave a eliminar: ");
        int clave = Integer.parseInt(sc.nextLine());

        boolean eliminado = coleccionInstrumentos.getColeccion()
                .removeIf(i -> i.getClave() == clave);

        System.out.println(eliminado
                ? "Instrumento eliminado"
                : "Clave no encontrada");
    }

    public void imprimirLista(ArrayList<Instrumento> lista) {
        if (lista.isEmpty())
            System.out.println("No hay resultados");
        else
            lista.forEach(System.out::println);
    }
}
