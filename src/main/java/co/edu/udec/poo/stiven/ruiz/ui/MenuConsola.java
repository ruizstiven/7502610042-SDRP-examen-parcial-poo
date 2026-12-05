package co.edu.udec.poo.stiven.ruiz.ui;

import co.edu.udec.poo.stiven.ruiz.domain.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuConsola {
    private Scanner scanner = new Scanner(System.in);

    // Listas en memoria para almacenar objetos de todas las clases del modelo
    private List<Comuna> comunas = new ArrayList<>();
    private List<PartidoPolitico> partidos = new ArrayList<>();
    private List<Candidato> candidatos = new ArrayList<>();
    private List<LocalVotacion> locales = new ArrayList<>();
    private List<MesaVotacion> mesas = new ArrayList<>();
    private List<VocalMesa> vocales = new ArrayList<>();
    private List<Apoderado> apoderados = new ArrayList<>();
    private List<Escrutinio> escrutinios = new ArrayList<>();
    private List<DetalleVotoCandidato> detallesVotos = new ArrayList<>();

    public void iniciar() {
        int opcion = -1;
        while (opcion != 0) {
            mostrarOpciones();
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                procesarOpcion(opcion);
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Por favor, ingrese un número válido.");
            }
        }
        System.out.println("Sistema finalizado. ¡Hasta pronto!");
    }

    private void mostrarOpciones() {
        System.out.println("\n=======================================================");
        System.out.println("  SISTEMA DE PROCESOS POLÍTICOS - CONTABILIDAD PARALELA");
        System.out.println("=======================================================");
        System.out.println("--- CREAR REGISTROS ---");
        System.out.println("1. Crear Comuna");
        System.out.println("2. Crear Partido Político");
        System.out.println("3. Crear Candidato");
        System.out.println("4. Crear Local de Votación");
        System.out.println("5. Crear Mesa de Votación");
        System.out.println("6. Crear Vocal de Mesa");
        System.out.println("7. Crear Apoderado y Asignar Mesa");
        System.out.println("8. Registrar Escrutinio de Mesa");
        System.out.println("9. Registrar Detalle de Votos por Candidato");
        System.out.println("--- CONSULTAR REGISTROS ---");
        System.out.println("10. Consultar Todos los Registros por Clase");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> crearComuna();
            case 2 -> crearPartido();
            case 3 -> crearCandidato();
            case 4 -> crearLocal();
            case 5 -> crearMesa();
            case 6 -> crearVocal();
            case 7 -> crearApoderado();
            case 8 -> crearEscrutinio();
            case 9 -> crearDetalleVoto();
            case 10 -> consultarTodo();
            case 0 -> {}
            default -> System.out.println("⚠️ Opción no válida.");
        }
    }

    private void crearComuna() {
        System.out.print("Nombre de la comuna (ej. Concepción, Talcahuano): ");
        String nombre = scanner.nextLine();
        comunas.add(new Comuna(nombre));
        System.out.println("✅ Comuna creada con éxito.");
    }

    private void crearPartido() {
        System.out.print("Nombre del partido político: ");
        String nombre = scanner.nextLine();
        partidos.add(new PartidoPolitico(nombre));
        System.out.println("✅ Partido político creado con éxito.");
    }

    private void crearCandidato() {
        if (comunas.isEmpty() || partidos.isEmpty()) {
            System.out.println("⚠️ Primero debe crear al menos una Comuna y un Partido Político.");
            return;
        }
        System.out.print("DNI del candidato: ");
        String dni = scanner.nextLine();
        System.out.print("Nombre completo del candidato: ");
        String nombre = scanner.nextLine();

        Comuna comuna = seleccionarDeLista(comunas, "Seleccione la Comuna:");
        PartidoPolitico partido = seleccionarDeLista(partidos, "Seleccione el Partido Político:");

        Candidato c = new Candidato(dni, nombre, comuna, partido);
        candidatos.add(c);
        comuna.getCandidatos().add(c);
        partido.getCandidatos().add(c);
        System.out.println("✅ Candidato registrado con éxito.");
    }

    private void crearLocal() {
        if (comunas.isEmpty()) {
            System.out.println("⚠️ Primero debe crear al menos una Comuna.");
            return;
        }
        System.out.print("Nombre del local de votación: ");
        String nombre = scanner.nextLine();
        System.out.print("Ubicación / Dirección del local: ");
        String ubicacion = scanner.nextLine();

        Comuna comuna = seleccionarDeLista(comunas, "Seleccione la Comuna del local:");
        LocalVotacion local = new LocalVotacion(nombre, ubicacion, comuna);
        locales.add(local);
        comuna.getLocales().add(local);
        System.out.println("✅ Local de votación creado con éxito.");
    }

    private void crearMesa() {
        if (locales.isEmpty()) {
            System.out.println("⚠️ Primero debe crear al menos un Local de Votación.");
            return;
        }
        System.out.print("Número de mesa: ");
        int numero = Integer.parseInt(scanner.nextLine());
        System.out.print("Ubicación dentro del local (ej. Aula 101): ");
        String ubicacion = scanner.nextLine();
        System.out.print("Género asignado (Hombres / Mujeres): ");
        String genero = scanner.nextLine();
        System.out.print("Cantidad de votantes habilitados: ");
        int votantes = Integer.parseInt(scanner.nextLine());

        LocalVotacion local = seleccionarDeLista(locales, "Seleccione el Local de Votación:");
        MesaVotacion mesa = new MesaVotacion(numero, ubicacion, genero, votantes, local);
        mesas.add(mesa);
        local.getMesas().add(mesa);
        System.out.println("✅ Mesa de votación creada con éxito.");
    }

    private void crearVocal() {
        if (mesas.isEmpty()) {
            System.out.println("⚠️ Primero debe crear al menos una Mesa de Votación.");
            return;
        }
        System.out.print("DNI del vocal: ");
        String dni = scanner.nextLine();
        System.out.print("Nombre completo del vocal: ");
        String nombre = scanner.nextLine();
        System.out.print("¿Es presidente de mesa? (S/N): ");
        boolean esPresidente = scanner.nextLine().trim().equalsIgnoreCase("S");

        MesaVotacion mesa = seleccionarDeLista(mesas, "Seleccione la Mesa asignada:");
        VocalMesa vocal = new VocalMesa(dni, nombre, esPresidente, mesa);
        vocales.add(vocal);
        mesa.getVocales().add(vocal);
        System.out.println("✅ Vocal registrado con éxito.");
    }

    private void crearApoderado() {
        if (partidos.isEmpty() || mesas.isEmpty()) {
            System.out.println("⚠️ Primero debe crear al menos un Partido Político y una Mesa de Votación.");
            return;
        }
        System.out.print("RUT del apoderado: ");
        String rut = scanner.nextLine();
        System.out.print("Nombre completo del apoderado: ");
        String nombre = scanner.nextLine();

        PartidoPolitico partido = seleccionarDeLista(partidos, "Seleccione el Partido Político:");
        Apoderado apoderado = new Apoderado(rut, nombre, partido);

        boolean seguirAsignando = true;
        while (seguirAsignando) {
            MesaVotacion mesa = seleccionarDeLista(mesas, "Seleccione una Mesa para asignar (Máx 2 en el mismo local):");
            if (apoderado.asignarMesa(mesa)) {
                System.out.println("✅ Mesa #" + mesa.getNumero() + " asignada al apoderado.");
            } else {
                System.out.println("❌ No se pudo asignar: El apoderado ya tiene 2 mesas o la mesa pertenece a otro local.");
            }
            System.out.print("¿Desea asignar otra mesa a este apoderado? (S/N): ");
            seguirAsignando = scanner.nextLine().trim().equalsIgnoreCase("S");
        }

        apoderados.add(apoderado);
        partido.getApoderados().add(apoderado);
        System.out.println("✅ Apoderado guardado con éxito.");
    }

    private void crearEscrutinio() {
        if (mesas.isEmpty()) {
            System.out.println("⚠️ Primero debe crear al menos una Mesa de Votación.");
            return;
        }
        MesaVotacion mesa = seleccionarDeLista(mesas, "Seleccione la Mesa a escrutar:");
        if (mesa.getEscrutinio() != null) {
            System.out.println("⚠️ Esta mesa ya tiene un escrutinio registrado.");
            return;
        }
        System.out.print("Total de votos emitidos: ");
        int emitidos = Integer.parseInt(scanner.nextLine());
        System.out.print("Votos en blanco: ");
        int blancos = Integer.parseInt(scanner.nextLine());
        System.out.print("Votos nulos: ");
        int nulos = Integer.parseInt(scanner.nextLine());

        Escrutinio escrutinio = new Escrutinio(emitidos, blancos, nulos, mesa);
        escrutinios.add(escrutinio);
        mesa.setEscrutinio(escrutinio);
        System.out.println("✅ Escrutinio registrado con éxito.");
    }

    private void crearDetalleVoto() {
        if (escrutinios.isEmpty() || candidatos.isEmpty()) {
            System.out.println("⚠️ Primero debe registrar al menos un Escrutinio y un Candidato.");
            return;
        }
        Escrutinio escrutinio = seleccionarDeLista(escrutinios, "Seleccione el Escrutinio:");
        Candidato candidato = seleccionarDeLista(candidatos, "Seleccione el Candidato:");
        System.out.print("Cantidad de votos obtenidos por el candidato: ");
        int votos = Integer.parseInt(scanner.nextLine());

        DetalleVotoCandidato detalle = new DetalleVotoCandidato(votos, candidato, escrutinio);
        detallesVotos.add(detalle);
        escrutinio.getDetalles().add(detalle);

        double porcentaje = escrutinio.calcularPorcentaje(candidato);
        System.out.printf("✅ Votos registrados. Porcentaje en mesa: %.2f%%\n", porcentaje);
    }
    private void consultarTodo() {
        System.out.println("\n================ CONSULTA GENERAL DE OBJETOS ================");
        imprimirLista("1. COMUNAS", comunas);
        imprimirLista("2. PARTIDOS POLÍTICOS", partidos);
        imprimirLista("3. CANDIDATOS", candidatos);
        imprimirLista("4. LOCALES DE VOTACIÓN", locales);
        imprimirLista("5. MESAS DE VOTACIÓN", mesas);
        imprimirLista("6. VOCALES DE MESA", vocales);
        imprimirLista("7. APODERADOS", apoderados);
        imprimirLista("8. ESCRUTINIOS", escrutinios);
        imprimirLista("9. DETALLE DE VOTOS POR CANDIDATO", detallesVotos);
    }
    private <T> void imprimirLista(String titulo, List<T> lista) {
        System.out.println("\n--- " + titulo + " (" + lista.size() + ") ---");
        if (lista.isEmpty()) {
            System.out.println("  (Sin registros)");
        } else {
            for (T item : lista) {
                System.out.println("  • " + item.toString());
            }
        }
    }
    private <T> T seleccionarDeLista(List<T> lista, String mensaje) {
        System.out.println(mensaje);
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("  [" + (i + 1) + "] " + lista.get(i).toString());
        }
        while (true) {
            System.out.print("Número de opción: ");
            try {
                int idx = Integer.parseInt(scanner.nextLine()) - 1;
                if (idx >= 0 && idx < lista.size()) {
                    return lista.get(idx);
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("⚠️ Selección inválida, intente nuevamente.");
        }
    }
}