/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tree;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import model.NodoRed;
/**
 *
 * @author maria
 */
public class ArbolRed {
    private TreeNode root;
    
    public ArbolRed(NodoRed rootData){
        this.root = new TreeNode(rootData, null);
    }
    
    public TreeNode getRoot(){
        return root;
    }
    
    public TreeNode buscarNodo(String id){
        if (root == null || id == null) return null;
        return buscarRecursivo(root, id.trim());
    }
    
    private TreeNode buscarRecursivo(TreeNode actual, String id){
        if (actual.getData().getId().equalsIgnoreCase(id)){
            return actual;
        }
        for (TreeNode hijo : actual.getChildren()){
            TreeNode encontrado = buscarRecursivo(hijo, id);
            if (encontrado !=null) return encontrado;
        }
        return null;
    }
    
    public boolean insertarNodo(String parentId, NodoRed nuevoDato){
        if (buscarNodo(nuevoDato.getId()) != null){
            return false;
        }
        TreeNode padre = buscarNodo(parentId);
        if (padre == null){
            return false;
        }
        padre.addChild(new TreeNode(nuevoDato, padre));
        return true;
    }
    
    public boolean modificarNodo(String id, String nuevoNombre, String nuevaDescripcion){
        TreeNode objetivo = buscarNodo(id);
        if (objetivo == null) return false;
        if (nuevoNombre != null && !nuevoNombre.isBlank()){
            objetivo.getData().setNombre(nuevoNombre);
        }
        
        if (nuevaDescripcion != null && !nuevaDescripcion.isBlank()){
            objetivo.getData().setDescripcion(nuevaDescripcion);
        }
        return true;
    }
    
    public List<NodoRed> eliminarSubarbol(String id){
        List<NodoRed> eliminados = new ArrayList<>();
        TreeNode objetivo = buscarNodo(id);
        if (objetivo == null || objetivo == root){
            return eliminados;
        }
        
        recolectarPreorden(objetivo, eliminados);
        TreeNode padre = objetivo.getParent();
        if (padre != null){
            padre.removeChild(objetivo);
        }
        return eliminados;
    }
    
    public List<NodoRed> consultarHijos(String id){
        TreeNode nodo = buscarNodo(id);
        List<NodoRed> resultado = new ArrayList<>();
        if (nodo == null) return resultado;
        for (TreeNode hijo : nodo.getChildren()){
            resultado.add(hijo.getData());
        }
        return resultado;
    }
    
    public NodoRed consultarPadre(String id){
        TreeNode nodo = buscarNodo(id);
        if (nodo == null || nodo.getParent() == null) return null;
        return nodo.getParent().getData();
    }
    
    public int consultarNivel(String id){
        TreeNode nodo = buscarNodo(id);
        if (nodo == null) return -1;
        int nivel = 0;
        TreeNode actual = nodo;
        while (actual.getParent() != null){
            nivel++;
            actual = actual.getParent();
        }
        return nivel;
    }
    
    public int calcularAltura(){
        return calcularAlturaNodo(root);
    }
    
    public int calcularAlturaNodo(TreeNode nodo){
        if (nodo == null) return -1;
        if (nodo.isLeaf()) return 0;
        int maxAlturaHijos = 0;
        for (TreeNode hijo : nodo.getChildren()){
            maxAlturaHijos = Math.max(maxAlturaHijos, calcularAlturaNodo(hijo));
        }
        return 1 + maxAlturaHijos;
    }
    
    public int contarNodos(){
        return recorridoProfundidadPreorden().size();
    }
    
    public List<NodoRed> recorridoProfundidadPreorden() {
        List<NodoRed> lista = new ArrayList<>();
        recolectarPreorden(root, lista);
        return lista;
    }
    
    private void recolectarPreorden(TreeNode actual, List<NodoRed> lista) {
        if (actual == null) return;
        lista.add(actual.getData());
        for (TreeNode hijo : actual.getChildren()) {
            recolectarPreorden(hijo, lista);
        }
    }
    
    public List<String> recorridoPorNivelesDetallado() {
        List<String> salida = new ArrayList<>();
        if (root == null) return salida;

        Queue<TreeNode> cola = new LinkedList<>();
        Queue<Integer> niveles = new LinkedList<>();
        cola.add(root);
        niveles.add(0);

        while (!cola.isEmpty()) {
            TreeNode actual = cola.poll();
            int nivelActual = niveles.poll();
            salida.add("Nivel " + nivelActual + " -> " + actual.getData().toString());

            for (TreeNode hijo : actual.getChildren()) {
                cola.add(hijo);
                niveles.add(nivelActual + 1);
            }
        }
        return salida;
    }

    public String representarJerarquia() {
        StringBuilder sb = new StringBuilder();
        construirTextoJerarquia(root, "", true, sb);
        return sb.toString();
    }

    private void construirTextoJerarquia(TreeNode nodo, String prefijo, boolean esUltimo, StringBuilder sb) {
        if (nodo == null) return;
        sb.append(prefijo)
          .append(esUltimo ? "└── " : "├── ")
          .append(nodo.getData().toString())
          .append("\n");

        List<TreeNode> hijos = nodo.getChildren();
        for (int i = 0; i < hijos.size(); i++) {
            boolean ultimoHijo = (i == hijos.size() - 1);
            String nuevoPrefijo = prefijo + (esUltimo ? "    " : "│   ");
            construirTextoJerarquia(hijos.get(i), nuevoPrefijo, ultimoHijo, sb);
        }
    
    }
}
