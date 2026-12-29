package spellbook;

import java.util.ArrayList;
import java.util.List;

public class AVLTree {

    private Node root;
    private int size;
    private String category;
    
    // private Node class for the AVL Tree nodes
    private class Node { 
        private Spell spell;
        private Node left;
        private Node right;
        private int height;

        private Node(Spell spell) {
            this.spell=spell;
        }
    }

    // Constructor, getters, setters
    /**
     * builds the tree
     * @spell the first spell we insert into the tree
     * saves the category of the tree , the size of the tree to 1 and the spell to the root
     */
    public AVLTree(Spell spell) {
        category=spell.getCategory();
        size=1;
        root=new Node(spell);
        root.height=0;
    }


    public int getTreeHeight(){
        return root.height;
    }

    public int getSize(){

        return size;
    }

    public String getCategory() {
        return category;
    }

    /**
     * returns the spell with the same power Level as the spell we were told to find
     * @SpellName the name of the spell we want to find
     * @PowerLevel the power of the spell we want to find
     */
    public Spell search(String spellName, int powerLevel) {
        Node current=root;
        while(current!=null) {
            int order=compare(powerLevel,spellName,current.spell);
            if(order==0) {
                return current.spell;
            }
            current = order>0 ? current.right : current.left;
        }
        return null;
    }

    // orders spells by power level, and by name when the power level is the same
    private int compare(int powerLevel, String name, Spell other) {
        if(powerLevel!=other.getPowerLevel()) {
            return Integer.compare(powerLevel,other.getPowerLevel());
        }
        return name.compareTo(other.getName());
    }

    /**
     * Inserts the spell into the AVL tree with the other spells in the same category
     * @spell the spell we insert
     */
    public void insert(Spell spell) {
        root=insert_helper(spell,root);
        size=size+1;
        
    }
    /**
     * checks to see where the new value belongs
     * after this updates the height of the new node if there is a need to
     * then checks if there is a need to balance
     * then returns the new node
     * @spell the spell we want to put
     * @node the node we are currently checking
     */
    private Node insert_helper(Spell spell,Node node) {
        if(compare(spell.getPowerLevel(),spell.getName(),node.spell)>0) {
            if (node.right==null) {
                node.right=new Node(spell);
            }
            else {
                node.right=insert_helper(spell,node.right);
            }
            }
        else {
            if (node.left==null) {
                node.left=new Node(spell);
            }
            else {
                node.left=insert_helper(spell,node.left);
            }
        }
        height_update(node);
        node=balance(node);
        return node;
    }
    /**
     * checks if there is a need to balance this Node
     * if yes checks which on of the 4 balancing options it is and then balances accordingly
     * @node the node that is being checked for balance
     *
     */
    private Node balance(Node node) {
        if (balanceValue(node)==-2) {
            if(balanceValue(node.left)<=0) {
                node=rotateright(node);
                return node;
            }
            else {
                node.left = rotateleft(node.left);
                return rotateright(node);
            }
        }
        else if(balanceValue(node)==2) {
            if(balanceValue(node.right)>=0) {
                node=rotateleft(node);
                return node;
            }
            else {
                node.right = rotateright(node.right);
                return rotateleft(node);
            }
        }
        return node;
    }
    /**
     * finds out the new height of the node
     * @node the node that needs to have his height updated
     */
    private void height_update(Node node) {
        if(node.left==null && node.right==null) {
            node.height=0;
        }
        else if(node.left==null) {
            node.height=1+node.right.height;
        }
        else if(node.right==null) {
            node.height=1+node.left.height;
        }
        else {
            node.height=1+Math.max(node.left.height,node.right.height);
        }
    }
    /**
     * returns the balance value of the right and left side of the tree
     * if the tree is balanced will return a number between 1 to -1
     * if it isn't will return 2 if the right side is unbalanced
     * and will return -2 if the left side is unbalanced
     * @node the node we need to check or balance
     */
    private int balanceValue(Node node) {
        if (node.left==null) {
            return node.right.height+1;
        }
        else if (node.right==null) {
            return -node.left.height-1;
        }
        else{
            return node.right.height-node.left.height;
        }
        
    }
    /**
     * rotates the two nodes in the right sides
     */
    private Node rotateright(Node node) {
        Node new_root=node.left;
        node.left=new_root.right;
        new_root.right=node;
        height_update(node);
        height_update(new_root);
        return new_root;
    }
    /**
     * rotates the two nodes in the left sides
     */
    private Node rotateleft(Node node) {
        Node new_root=node.right;
        node.right=new_root.left;
        new_root.left=node;
        height_update(node);
        height_update(new_root);
        return new_root;
    }

    /**
     * returns the k biggest values of spells
     * @k the amount of spells the list needs
     * uses getTopKhelper
     */
    public List<Spell> getTopK(int k) {
        List<Spell> Listoftopk= new ArrayList<Spell>();
        return getTopKhelper(k,Listoftopk,root);
        
    }
    /**
     * using reverse in-order traversal (right, node, left) to add to the list k items
     * @k the amount of spells we need to add to the list
     * @Listofk the list we add the spells
     * @node starts with root always change in order to do the traversal
     */
    private List<Spell> getTopKhelper(int k,List<Spell> Listofk,Node node){
        if(node.right!=null) {
            getTopKhelper(k,Listofk,node.right);
        }
        if (Listofk.size()<k) {
            Listofk.add(node.spell);
        }
        else {
            return Listofk;
        }
        if(node.left!=null) {
            getTopKhelper(k,Listofk,node.left);
        }
        return Listofk;
    }
}
