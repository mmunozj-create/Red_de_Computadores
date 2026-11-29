/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author maria
 */
public class NodoRed {
    private String id;
    private String nombre;
    private String tipoEstructura;
    private String descripcion;
    
    public NodoRed(String id, String nombre, String tipoEstructura, String descripcion){
        
        this.id = id.trim();
        this.nombre = nombre.trim();
        this.tipoEstructura = tipoEstructura.trim();
        this.descripcion = descripcion.trim();
    }
    
    public String getId(){
        return id;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre.trim();
    }
    
    public String getTipoEstructura(){
        return tipoEstructura;
    }
    
    public String getDescripcion(){
        return descripcion;
    }
    
    public void setDescripcion(String descripcion){
        this.descripcion = descripcion.trim();
    }    
    
    @Override
    public String toString(){
        return "[" + id + "]" + nombre + " (" + tipoEstructura + ")";
    }
}
