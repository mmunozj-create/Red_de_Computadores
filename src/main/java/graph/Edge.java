/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package graph;

/**
 *
 * @author maria
 */
public class Edge {
    private String destinoId;
    private double latenciaMs;
    private String tipoEnlace; // Fibra, UTP, Enlace WAN, Wi-Fi

    public Edge(String destinoId, double latenciaMs, String tipoEnlace) {
        this.destinoId = destinoId.trim();
        this.latenciaMs = latenciaMs;
        this.tipoEnlace = tipoEnlace.trim();
    }

    public String getDestinoId() {
        return destinoId;
    }

    public double getLatenciaMs() {
        return latenciaMs;
    }

    public void setLatenciaMs(double latenciaMs) {
        this.latenciaMs = latenciaMs;
    }

    public String getTipoEnlace() {
        return tipoEnlace;
    }

    @Override
    public String toString() {
        return "--> [" + destinoId + "] (" + tipoEnlace + ", " + latenciaMs + " ms)";
    }
    
}
