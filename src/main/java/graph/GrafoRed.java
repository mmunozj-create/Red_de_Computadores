/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
/**
 *
 * @author maria
 */
public class GrafoRed {
    private final Map<String, List<Edge>> adyacencias;

    public GrafoRed() {
        this.adyacencias = new LinkedHashMap<>();
    }

    public boolean agregarVertice(String id) {
        if (id == null || id.isBlank()) return false;
        String key = id.trim().toUpperCase();
        if (adyacencias.containsKey(key)) return false;
        adyacencias.put(key, new ArrayList<>());
        return true;
    }

    public boolean eliminarVertice(String id) {
        if (id == null) return false;
        String key = id.trim().toUpperCase();
        if (!adyacencias.containsKey(key)) return false;

        adyacencias.remove(key);
        for (List<Edge> lista : adyacencias.values()) {
            lista.removeIf(edge -> edge.getDestinoId().equalsIgnoreCase(key));
        }
        return true;
    }

    public boolean agregarConexion(String origenId, String destinoId, double latenciaMs, String tipoEnlace) {
        if (origenId == null || destinoId == null) return false;
        String o = origenId.trim().toUpperCase();
        String d = destinoId.trim().toUpperCase();

        if (o.equals(d) || !adyacencias.containsKey(o) || !adyacencias.containsKey(d)) {
            return false;
        }
        if (existeConexionDirecta(o, d)) {
            return false;
        }

        // Grafo no dirigido: se agrega en ambos sentidos
        adyacencias.get(o).add(new Edge(d, latenciaMs, tipoEnlace));
        adyacencias.get(d).add(new Edge(o, latenciaMs, tipoEnlace));
        return true;
    }

    public boolean eliminarConexion(String origenId, String destinoId) {
        if (origenId == null || destinoId == null) return false;
        String o = origenId.trim().toUpperCase();
        String d = destinoId.trim().toUpperCase();

        if (!adyacencias.containsKey(o) || !adyacencias.containsKey(d)) return false;

        boolean removedO = adyacencias.get(o).removeIf(e -> e.getDestinoId().equalsIgnoreCase(d));
        boolean removedD = adyacencias.get(d).removeIf(e -> e.getDestinoId().equalsIgnoreCase(o));
        return removedO || removedD;
    }

    public List<Edge> consultarConexiones(String id) {
        if (id == null) return Collections.emptyList();
        return adyacencias.getOrDefault(id.trim().toUpperCase(), Collections.emptyList());
    }

    public boolean existeConexionDirecta(String origenId, String destinoId) {
        if (origenId == null || destinoId == null) return false;
        String o = origenId.trim().toUpperCase();
        String d = destinoId.trim().toUpperCase();
        List<Edge> vecinos = adyacencias.get(o);
        if (vecinos == null) return false;
        for (Edge e : vecinos) {
            if (e.getDestinoId().equalsIgnoreCase(d)) return true;
        }
        return false;
    }

    public int consultarGrado(String id) {
        return consultarConexiones(id).size();
    }

    public int cantidadVertices() {
        return adyacencias.size();
    }

    public int cantidadAristasNoDirigidas() {
        int total = 0;
        for (List<Edge> lista : adyacencias.values()) {
            total += lista.size();
        }
        return total / 2;
    }

    public Set<String> getVertices() {
        return adyacencias.keySet();
    }

    // BFS usando cola (explora por niveles de saltos)
    public List<String> bfs(String inicioId) {
        List<String> visitadosOrden = new ArrayList<>();
        String inicio = inicioId.trim().toUpperCase();
        if (!adyacencias.containsKey(inicio)) return visitadosOrden;

        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();

        visitados.add(inicio);
        cola.add(inicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            visitadosOrden.add(actual);

            for (Edge arista : adyacencias.get(actual)) {
                String vecino = arista.getDestinoId();
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }
        return visitadosOrden;
    }

    // DFS usando pila explicita (explora una rama en profundidad antes de retroceder)
    public List<String> dfs(String inicioId) {
        List<String> visitadosOrden = new ArrayList<>();
        String inicio = inicioId.trim().toUpperCase();
        if (!adyacencias.containsKey(inicio)) return visitadosOrden;

        Set<String> visitados = new HashSet<>();
        Stack<String> pila = new Stack<>();
        pila.push(inicio);

        while (!pila.isEmpty()) {
            String actual = pila.pop();
            if (!visitados.contains(actual)) {
                visitados.add(actual);
                visitadosOrden.add(actual);

                // Se recorren en reversa para que el primer vecino sea el primero en procesarse
                List<Edge> vecinos = adyacencias.get(actual);
                for (int i = vecinos.size() - 1; i >= 0; i--) {
                    String vecino = vecinos.get(i).getDestinoId();
                    if (!visitados.contains(vecino)) {
                        pila.push(vecino);
                    }
                }
            }
        }
        return visitadosOrden;
    }

    // Problema concreto: Ruta de menor latencia (Dijkstra)
    public ResultadoRuta rutaMenorLatencia(String origenId, String destinoId) {
        String origen = origenId.trim().toUpperCase();
        String destino = destinoId.trim().toUpperCase();

        if (!adyacencias.containsKey(origen) || !adyacencias.containsKey(destino)) {
            return new ResultadoRuta(false, Double.POSITIVE_INFINITY, Collections.emptyList());
        }

        Map<String, Double> distancia = new HashMap<>();
        Map<String, String> anterior = new HashMap<>();
        for (String v : adyacencias.keySet()) {
            distancia.put(v, Double.POSITIVE_INFINITY);
        }
        distancia.put(origen, 0.0);

        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingDouble(distancia::get));
        pq.add(origen);

        while (!pq.isEmpty()) {
            String actual = pq.poll();
            if (actual.equals(destino)) break;

            for (Edge arista : adyacencias.get(actual)) {
                String vecino = arista.getDestinoId();
                double nuevaDist = distancia.get(actual) + arista.getLatenciaMs();
                if (nuevaDist < distancia.get(vecino)) {
                    distancia.put(vecino, nuevaDist);
                    anterior.put(vecino, actual);
                    pq.remove(vecino);
                    pq.add(vecino);
                }
            }
        }

        if (distancia.get(destino) == Double.POSITIVE_INFINITY) {
            return new ResultadoRuta(false, Double.POSITIVE_INFINITY, Collections.emptyList());
        }

        LinkedList<String> camino = new LinkedList<>();
        String paso = destino;
        while (paso != null) {
            camino.addFirst(paso);
            paso = anterior.get(paso);
        }

        return new ResultadoRuta(true, distancia.get(destino), camino);
    }

    public static class ResultadoRuta {
        public final boolean existe;
        public final double latenciaTotalMs;
        public final List<String> camino;

        public ResultadoRuta(boolean existe, double latenciaTotalMs, List<String> camino) {
            this.existe = existe;
            this.latenciaTotalMs = latenciaTotalMs;
            this.camino = camino;
        }
    }
    
}
