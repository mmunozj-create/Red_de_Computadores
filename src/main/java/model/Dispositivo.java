/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.util.Objects;
/**
 *
 * @author maria
 */
public class Dispositivo extends NodoRed{
    private String ip;
    private String categoriaEquipo; // Router, Switch, Servidor, PC, Access Point
    private String estado;          // Activo, Mantenimiento, Inactivo

    public Dispositivo(String id, String nombre, String categoriaEquipo, String ip, String estado, String descripcion) {
        super(id, nombre, "DISPOSITIVO", descripcion);
        this.categoriaEquipo = categoriaEquipo.trim();
        this.ip = ip.trim();
        this.estado = estado.trim();
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip.trim();
    }

    public String getCategoriaEquipo() {
        return categoriaEquipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado.trim();
    }

    @Override
    public String toString() {
        return super.toString() + " - IP: " + ip + " | " + categoriaEquipo + " | Estado: " + estado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Dispositivo)) return false;
        Dispositivo that = (Dispositivo) o;
        return Objects.equals(getId().toLowerCase(), that.getId().toLowerCase());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId().toLowerCase());
    }
}
