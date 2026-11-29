package Main;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import graph.Edge;
import graph.GrafoRed;
import java.util.List;
import java.util.Scanner;
import model.Dispositivo;
import model.NodoRed;
import service.SistemaRedService;
/**
 *
 * @author maria
 */
public class Main {

    
    public static void main(String[] args) {
        SistemaRedService sistema = new SistemaRedService();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n================ GESTION DE RED DE COMPUTADORES ================");
            System.out.println("1. Registrar elemento en la jerarquia (Sede/Area/Tipo/Dispositivo)");
            System.out.println("2. Consultar estructura jerarquica completa (Arbol)");
            System.out.println("3. Buscar elemento y ver su detalle/ubicacion");
            System.out.println("4. Mostrar recorridos del arbol (Profundidad Preorden y Por Niveles)");
            System.out.println("5. Consultar nivel, padre, hijos y altura del arbol");
            System.out.println("6. Modificar datos de un elemento de la jerarquia");
            System.out.println("7. Eliminar elemento / subarbol de la jerarquia");
            System.out.println("8. Crear enlace de red entre dos dispositivos");
            System.out.println("9. Eliminar enlace de red entre dos dispositivos");
            System.out.println("10. Consultar enlaces de un dispositivo y verificar conexion directa");
            System.out.println("11. Ejecutar recorrido BFS (por niveles de saltos)");
            System.out.println("12. Ejecutar recorrido DFS (en profundidad)");
            System.out.println("13. Calcular ruta de menor latencia entre dos dispositivos (Dijkstra)");
            System.out.println("14. Mostrar resumen estadistico del sistema");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Ingrese un numero valido: ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar salto de linea

            switch (opcion) {
                case 1 -> registrarElemento(sistema, scanner);
                case 2 -> System.out.println("\n--- JERARQUIA DE LA RED ---\n" + sistema.getArbol().representarJerarquia());
                case 3 -> {
                    System.out.print("Ingrese ID del elemento (ej. SRV-C01, SEDE-N, TIPO-CSW): ");
                    String id = scanner.nextLine();
                    sistema.mostrarDetalleDispositivo(id);
                }
                case 4 -> mostrarRecorridosArbol(sistema);
                case 5 -> consultarPropiedadesArbol(sistema, scanner);
                case 6 -> modificarElemento(sistema, scanner);
                case 7 -> eliminarElemento(sistema, scanner);
                case 8 -> crearEnlace(sistema, scanner);
                case 9 -> eliminarEnlace(sistema, scanner);
                case 10 -> consultarEnlaces(sistema, scanner);
                case 11 -> {
                    System.out.print("ID del dispositivo inicial para BFS: ");
                    String inicio = scanner.nextLine();
                    System.out.println("Orden BFS: " + sistema.getGrafo().bfs(inicio));
                }
                case 12 -> {
                    System.out.print("ID del dispositivo inicial para DFS: ");
                    String inicio = scanner.nextLine();
                    System.out.println("Orden DFS: " + sistema.getGrafo().dfs(inicio));
                }
                case 13 -> calcularRutaMinima(sistema, scanner);
                case 14 -> mostrarResumen(sistema);
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static void registrarElemento(SistemaRedService sistema, Scanner sc) {
        System.out.print("ID del nodo padre en el arbol (ej. SEDE-N, AREA-NDC, TIPO-NPC): ");
        String padreId = sc.nextLine();
        System.out.print("Es un dispositivo de red? (s/n): ");
        String esDisp = sc.nextLine().trim().toLowerCase();

        System.out.print("Nuevo ID: ");
        String id = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Descripcion: ");
        String desc = sc.nextLine();

        NodoRed nuevo;
        if (esDisp.equals("s")) {
            System.out.print("Categoria (Router/Switch/Servidor/PC/AP): ");
            String cat = sc.nextLine();
            System.out.print("Direccion IP: ");
            String ip = sc.nextLine();
            System.out.print("Estado (Activo/Mantenimiento/Inactivo): ");
            String estado = sc.nextLine();
            nuevo = new Dispositivo(id, nombre, cat, ip, estado, desc);
        } else {
            System.out.print("Tipo de nivel (SEDE/AREA/TIPO_DISPOSITIVO): ");
            String tipoNivel = sc.nextLine();
            nuevo = new NodoRed(id, nombre, tipoNivel, desc);
        }

        if (sistema.registrarElementoJerarquico(padreId, nuevo)) {
            System.out.println("Elemento registrado correctamente en la jerarquia.");
        } else {
            System.out.println("No se pudo registrar. Verifique el ID padre o que el nuevo ID no exista.");
        }
    }

    private static void mostrarRecorridosArbol(SistemaRedService sistema) {
        System.out.println("\n--- RECORRIDO EN PROFUNDIDAD (PREORDEN) ---");
        for (NodoRed n : sistema.getArbol().recorridoProfundidadPreorden()) {
            System.out.println(" - " + n);
        }

        System.out.println("\n--- RECORRIDO POR NIVELES ---");
        for (String linea : sistema.getArbol().recorridoPorNivelesDetallado()) {
            System.out.println(" - " + linea);
        }
    }

    private static void consultarPropiedadesArbol(SistemaRedService sistema, Scanner sc) {
        System.out.println("Altura total del arbol: " + sistema.getArbol().calcularAltura());
        System.out.print("Ingrese ID para consultar nivel, padre e hijos: ");
        String id = sc.nextLine();

        int nivel = sistema.getArbol().consultarNivel(id);
        if (nivel == -1) {
            System.out.println("Elemento no encontrado.");
            return;
        }
        System.out.println("Nivel: " + nivel);
        NodoRed padre = sistema.getArbol().consultarPadre(id);
        System.out.println("Padre: " + (padre != null ? padre : "No tiene (es raiz)"));
        List<NodoRed> hijos = sistema.getArbol().consultarHijos(id);
        System.out.println("Hijos directos (" + hijos.size() + "):");
        for (NodoRed h : hijos) {
            System.out.println("   * " + h);
        }
    }

    private static void modificarElemento(SistemaRedService sistema, Scanner sc) {
        System.out.print("ID del elemento a modificar: ");
        String id = sc.nextLine();
        System.out.print("Nuevo nombre (deje en blanco para conservar): ");
        String nombre = sc.nextLine();
        System.out.print("Nueva descripcion (deje en blanco para conservar): ");
        String desc = sc.nextLine();

        if (sistema.getArbol().modificarNodo(id, nombre, desc)) {
            System.out.println("Elemento actualizado.");
        } else {
            System.out.println("No se encontro el elemento.");
        }
    }

    private static void eliminarElemento(SistemaRedService sistema, Scanner sc) {
        System.out.print("ID del elemento/subarbol a eliminar: ");
        String id = sc.nextLine();
        List<NodoRed> eliminados = sistema.eliminarElementoJerarquico(id);
        if (eliminados.isEmpty()) {
            System.out.println("No se elimino ningun elemento (verifique el ID o que no sea la raiz).");
        } else {
            System.out.println("Elementos eliminados (" + eliminados.size() + "):");
            for (NodoRed n : eliminados) {
                System.out.println(" - " + n);
            }
        }
    }

    private static void crearEnlace(SistemaRedService sistema, Scanner sc) {
        System.out.print("ID dispositivo origen: ");
        String origen = sc.nextLine();
        System.out.print("ID dispositivo destino: ");
        String destino = sc.nextLine();
        System.out.print("Tipo de enlace (Fibra/UTP/Enlace WAN): ");
        String tipo = sc.nextLine();
        System.out.print("Latencia en ms (ej. 4.5): ");
        double latencia = Double.parseDouble(sc.nextLine().replace(",", "."));

        if (sistema.agregarEnlaceRed(origen, destino, latencia, tipo)) {
            System.out.println("Enlace creado en ambas direcciones (grafo no dirigido).");
        } else {
            System.out.println("No se pudo crear el enlace. Verifique que ambos dispositivos existan y no esten ya conectados.");
        }
    }

    private static void eliminarEnlace(SistemaRedService sistema, Scanner sc) {
        System.out.print("ID dispositivo origen: ");
        String origen = sc.nextLine();
        System.out.print("ID dispositivo destino: ");
        String destino = sc.nextLine();

        if (sistema.eliminarEnlaceRed(origen, destino)) {
            System.out.println("Enlace eliminado.");
        } else {
            System.out.println("No existia enlace entre esos dispositivos.");
        }
    }

    private static void consultarEnlaces(SistemaRedService sistema, Scanner sc) {
        System.out.print("ID dispositivo a consultar: ");
        String id = sc.nextLine();
        List<Edge> enlaces = sistema.getGrafo().consultarConexiones(id);
        System.out.println("Grado del vertice " + id.toUpperCase() + ": " + enlaces.size());
        for (Edge e : enlaces) {
            System.out.println("   " + e);
        }

        System.out.print("Verificar conexion directa con otro ID (o deje en blanco para omitir): ");
        String otro = sc.nextLine();
        if (!otro.isBlank()) {
            boolean directa = sistema.getGrafo().existeConexionDirecta(id, otro);
            System.out.println("Conexion directa entre " + id.toUpperCase() + " y " + otro.toUpperCase() + ": " + (directa ? "SI" : "NO"));
        }
    }

    private static void calcularRutaMinima(SistemaRedService sistema, Scanner sc) {
        System.out.print("Dispositivo origen: ");
        String origen = sc.nextLine();
        System.out.print("Dispositivo destino: ");
        String destino = sc.nextLine();

        GrafoRed.ResultadoRuta res = sistema.getGrafo().rutaMenorLatencia(origen, destino);
        if (!res.existe) {
            System.out.println("No existe un camino entre " + origen.toUpperCase() + " y " + destino.toUpperCase());
        } else {
            System.out.println("Camino de menor latencia: " + String.join(" -> ", res.camino));
            System.out.println("Latencia total acumulada: " + res.latenciaTotalMs + " ms");
        }
    }

    private static void mostrarResumen(SistemaRedService sistema) {
        System.out.println("\n--- RESUMEN DEL SISTEMA ---");
        System.out.println("Total nodos en el arbol: " + sistema.getArbol().contarNodos() + " (Minimo requerido: 15)");
        System.out.println("Altura del arbol: " + sistema.getArbol().calcularAltura());
        System.out.println("Total vertices en el grafo: " + sistema.getGrafo().cantidadVertices() + " (Minimo requerido: 12)");
        System.out.println("Total conexiones en el grafo: " + sistema.getGrafo().cantidadAristasNoDirigidas() + " (Minimo requerido: 18)");
    }
 }
    

