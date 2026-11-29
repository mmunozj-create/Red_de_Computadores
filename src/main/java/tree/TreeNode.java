/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tree;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.NodoRed;
/**
 *
 * @author maria
 */
public class TreeNode {
    private NodoRed data;
    private TreeNode parent;
    private List<TreeNode> children;
    
    public TreeNode(NodoRed data, TreeNode parent){
        
        this.data = data;
        this.parent = parent;
        this.children = new ArrayList<>();
    }
    
    public NodoRed getData(){
        return data;
    }
    
    public TreeNode getParent(){
        return parent;
    }
    
    public void setParent(TreeNode parent){
        this.parent = parent;
    }
    
    public List<TreeNode> getChildren(){
        return Collections.unmodifiableList(children);
    }
    
    public void addChild(TreeNode child){
        child.setParent(this);
        this.children.add(child);
    }
    
    public boolean removeChild(TreeNode child){
        if (this.children.remove(child)){
            child.setParent(null);
            return true;
        }
        return false;
    }
    
    public boolean isLeaf(){
        return children.isEmpty();
    }
    
}
