/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import graph.Edge;
import graph.GrafoRed;
import java.util.List;
import model.Dispositivo;
import model.NodoRed;
import tree.ArbolRed;
import tree.TreeNode;
/**
 *
 * @author maria
 */
public class SistemaRedService {
    private final ArbolRed arbol;
    private final GrafoRed grafo;

    public SistemaRedService() {
        this.arbol = new ArbolRed(new NodoRed("RED-00", "Red Corporativa TechNet", "RED", "Infraestructura troncal corporativa"));
        this.grafo = new GrafoRed();
        cargarDatosIniciales();
    }

    public ArbolRed getArbol() {
        return arbol;
    }

    public GrafoRed getGrafo() {
        return grafo;
    }

    public boolean registrarElementoJerarquico(String parentId, NodoRed nuevoElemento) {
        boolean insertado = arbol.insertarNodo(parentId, nuevoElemento);
        if (insertado && nuevoElemento instanceof Dispositivo) {
            grafo.agregarVertice(nuevoElemento.getId());
        }
        return insertado;
    }

    public List<NodoRed> eliminarElementoJerarquico(String id) {
        List<NodoRed> eliminados = arbol.eliminarSubarbol(id);
        for (NodoRed nodo : eliminados) {
            if (nodo instanceof Dispositivo) {
                grafo.eliminarVertice(nodo.getId());
            }
        }
        return eliminados;
    }

    public boolean agregarEnlaceRed(String origenId, String destinoId, double latenciaMs, String tipoEnlace) {
        return grafo.agregarConexion(origenId, destinoId, latenciaMs, tipoEnlace);
    }

    public boolean eliminarEnlaceRed(String origenId, String destinoId) {
        return grafo.eliminarConexion(origenId, destinoId);
    }

    public String obtenerUbicacionCompleta(String dispositivoId) {
        TreeNode nodo = arbol.buscarNodo(dispositivoId);
        if (nodo == null) return "Ubicacion no encontrada";

        StringBuilder ruta = new StringBuilder();
        TreeNode actual = nodo;
        while (actual != null) {
            if (ruta.length() > 0) {
                ruta.insert(0, " > ");
            }
            ruta.insert(0, actual.getData().getNombre());
            actual = actual.getParent();
        }
        return ruta.toString();
    }

    public void mostrarDetalleDispositivo(String id) {
        TreeNode nodo = arbol.buscarNodo(id);
        if (nodo == null) {
            System.out.println("No existe ningun elemento con ID: " + id);
            return;
        }
        System.out.println("Elemento: " + nodo.getData());
        System.out.println("Jerarquia: " + obtenerUbicacionCompleta(id));
        System.out.println("Nivel en arbol: " + arbol.consultarNivel(id));
        NodoRed padre = arbol.consultarPadre(id);
        System.out.println("Padre directo: " + (padre != null ? padre.toString() : "Ninguno (Raiz)"));

        if (nodo.getData() instanceof Dispositivo) {
            List<Edge> enlaces = grafo.consultarConexiones(id);
            System.out.println("Grado en la red (enlaces activos): " + enlaces.size());
            for (Edge e : enlaces) {
                System.out.println("   " + e);
            }
        }
    }

    // 18 nodos en el arbol (5 niveles) y 12 vertices + 18 enlaces en el grafo
    private void cargarDatosIniciales() {
        // Nivel 1: Sedes (2)
        arbol.insertarNodo("RED-00", new NodoRed("SEDE-N", "Sede Norte", "SEDE", "Campus principal norte"));
        arbol.insertarNodo("RED-00", new NodoRed("SEDE-C", "Sede Centro", "SEDE", "Oficinas administrativas y centro de datos"));

        // Nivel 2: Areas (3)
        arbol.insertarNodo("SEDE-N", new NodoRed("AREA-NDC", "Data Center Norte", "AREA", "Servidores y core de red norte"));
        arbol.insertarNodo("SEDE-N", new NodoRed("AREA-NAD", "Administracion Norte", "AREA", "Puestos de trabajo administrativos"));
        arbol.insertarNodo("SEDE-C", new NodoRed("AREA-CDC", "Data Center Centro", "AREA", "Servidores centrales y respaldo"));

        // Nivel 3: Tipos de dispositivo (4)
        arbol.insertarNodo("AREA-NDC", new NodoRed("TIPO-NRTR", "Routers Norte", "TIPO_DISPOSITIVO", "Enrutamiento perimetral y WAN"));
        arbol.insertarNodo("AREA-NDC", new NodoRed("TIPO-NSRV", "Servidores Norte", "TIPO_DISPOSITIVO", "Aplicaciones y bases de datos locales"));
        arbol.insertarNodo("AREA-NAD", new NodoRed("TIPO-NPC", "PCs Administracion", "TIPO_DISPOSITIVO", "Estaciones de usuario"));
        arbol.insertarNodo("AREA-CDC", new NodoRed("TIPO-CSW", "Switches Centro", "TIPO_DISPOSITIVO", "Conmutacion de distribucion y acceso"));

        // Nivel 4: Dispositivos (12 equipos -> 18 nodos en total en el arbol y 12 vertices en el grafo)
        Dispositivo[] equipos = {
            new Dispositivo("RTR-N01", "Router Core Norte", "Router", "10.1.0.1", "Activo", "Enlace principal Sede Norte"),
            new Dispositivo("SW-N01", "Switch Distribucion N1", "Switch", "10.1.1.2", "Activo", "Switch Data Center Norte"),
            new Dispositivo("SW-N02", "Switch Acceso Admin", "Switch", "10.1.2.2", "Activo", "Switch area administracion"),
            new Dispositivo("SRV-N01", "Servidor Web Norte", "Servidor", "10.1.1.10", "Activo", "Aloja portal interno"),
            new Dispositivo("SRV-N02", "Servidor Archivos Norte", "Servidor", "10.1.1.11", "Activo", "Almacenamiento departamental"),
            new Dispositivo("PC-N01", "Estacion Contabilidad 1", "PC", "10.1.2.10", "Activo", "Equipo de contabilidad"),
            new Dispositivo("PC-N02", "Estacion RRHH 2", "PC", "10.1.2.11", "Activo", "Equipo de recursos humanos"),
            new Dispositivo("RTR-C01", "Router Core Centro", "Router", "10.2.0.1", "Activo", "Enlace principal Sede Centro"),
            new Dispositivo("SW-C01", "Switch Distribucion C1", "Switch", "10.2.1.2", "Activo", "Switch principal Sede Centro"),
            new Dispositivo("SW-C02", "Switch Respaldo C2", "Switch", "10.2.1.3", "Mantenimiento", "Switch secundario de respaldo"),
            new Dispositivo("SRV-C01", "Servidor BD Central", "Servidor", "10.2.1.10", "Activo", "Base de datos corporativa"),
            new Dispositivo("PC-C01", "Estacion Gerencia 1", "PC", "10.2.2.10", "Activo", "Estacion de gerencia")
        };

        registrarElementoJerarquico("TIPO-NRTR", equipos[0]);
        registrarElementoJerarquico("TIPO-NRTR", equipos[1]);
        registrarElementoJerarquico("TIPO-NSRV", equipos[3]);
        registrarElementoJerarquico("TIPO-NSRV", equipos[4]);
        registrarElementoJerarquico("TIPO-NPC", equipos[2]);
        registrarElementoJerarquico("TIPO-NPC", equipos[5]);
        registrarElementoJerarquico("TIPO-NPC", equipos[6]);
        registrarElementoJerarquico("TIPO-CSW", equipos[7]);
        registrarElementoJerarquico("TIPO-CSW", equipos[8]);
        registrarElementoJerarquico("TIPO-CSW", equipos[9]);
        registrarElementoJerarquico("TIPO-CSW", equipos[10]);
        registrarElementoJerarquico("TIPO-CSW", equipos[11]);

        // 18 conexiones entre los 12 dispositivos (incluye rutas alternativas y distintas latencias)
        grafo.agregarConexion("RTR-N01", "SW-N01", 1.5, "Fibra");
        grafo.agregarConexion("RTR-N01", "SW-N02", 2.0, "Fibra");
        grafo.agregarConexion("RTR-N01", "RTR-C01", 14.0, "Enlace WAN");
        grafo.agregarConexion("SW-N01", "SW-N02", 3.0, "Fibra");
        grafo.agregarConexion("SW-N01", "SRV-N01", 0.8, "UTP");
        grafo.agregarConexion("SW-N01", "SRV-N02", 0.9, "UTP");
        grafo.agregarConexion("SW-N01", "RTR-C01", 16.5, "Enlace WAN");
        grafo.agregarConexion("SW-N02", "PC-N01", 1.2, "UTP");
        grafo.agregarConexion("SW-N02", "PC-N02", 1.4, "UTP");
        grafo.agregarConexion("SRV-N01", "SRV-N02", 1.1, "Fibra");
        grafo.agregarConexion("RTR-C01", "SW-C01", 1.5, "Fibra");
        grafo.agregarConexion("RTR-C01", "SW-C02", 2.5, "Fibra");
        grafo.agregarConexion("RTR-C01", "SW-C01", 1.5, "Fibra"); // ignorada por duplicada
        grafo.agregarConexion("SW-C01", "SW-C02", 2.0, "Fibra");
        grafo.agregarConexion("SW-C01", "SRV-C01", 0.7, "UTP");
        grafo.agregarConexion("SW-C01", "PC-C01", 1.3, "UTP");
        grafo.agregarConexion("SW-C02", "SRV-C01", 1.2, "UTP");
        grafo.agregarConexion("SW-C02", "PC-C01", 1.8, "UTP");
        grafo.agregarConexion("SRV-C01", "PC-C01", 2.2, "UTP");
    }
    
}
