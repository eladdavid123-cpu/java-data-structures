package searchtree;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

public class BinarySearchTree<T extends Comparable<T>> implements Iterable<T>{

    public BinarySearchTree() {
        this.root = null;
    }

    public int size() {
        return size;
    }

    public Node<T> getRoot() {
        return this.root;
    }

    public boolean contains(T value) {
        Node<T> current_node=root;
        //seaches the tree
        while(current_node!=null){
            if(value.compareTo(current_node.getValue())==0){
                return true;
            } else if (value.compareTo(current_node.getValue())<0) {
                current_node=current_node.getLeft();
            } else if (value.compareTo(current_node.getValue())>0) {
                current_node=current_node.getRight();
            }
        }
        return false;
    }

    public T get(T value) {
        //searches the tree
        Node<T> current_node=root;
        while(current_node!=null){
            if(value.compareTo(current_node.getValue())==0){
                return current_node.getValue();
            } else if (value.compareTo(current_node.getValue())<0) {
                current_node=current_node.getLeft();
            } else if (value.compareTo(current_node.getValue())>0) {
                current_node=current_node.getRight();
            }
        }
        return null;
    }

    public Iterator<T> iterator() {
        return new InOrderIterator<>(root);
    }
    //adds a value to the tree
    public boolean add(T value) {
        //starts the tree
        if(root == null) {
            root= new Node<>(value);
            size++;
            return true;
        }
        else {
            Node<T> current_node = root;
            while(true) {
                //if value exsits return false
                if (value.compareTo(current_node.getValue()) ==0) {
                    return false;
                }
                //if value doesnt exsit we check next possible place the value can be added
                else if (value.compareTo(current_node.getValue()) < 0) {
                    if(current_node.getLeft() == null) {
                        current_node.left = new Node<>(value);
                        size++;
                        return true;
                    }
                    else {
                        current_node = current_node.getLeft();
                    }
                }
                else if (value.compareTo(current_node.getValue()) > 0) {
                    if(current_node.getRight() == null) {
                        current_node.right = new Node<>(value);
                        size++;
                        return true;
                    }
                    else {
                        current_node = current_node.getRight();
                    }
                }
            }

        }
    }

    private Node<T> root;
    private int size;

    public static class Node<T> {

        Node(T value) {
            this.value = value;
            right=null;
            left=null;
        }

        public Node<T> getRight() {
            return right;
        }

        public Node<T> getLeft() {
            return left;
        }

        public T getValue() {
            return value;
        }

        private Node<T> right;
        private Node<T> left;
        private T value;
    }

    /*
    creats an iterator using in order iterator
     */
    public static class InOrderIterator<T> implements Iterator<T> {
        public InOrderIterator(Node<T> root) {
            current_node=root;
            if(current_node!=null) {
                update_stack(current_node);
            }
        }
        private void update_stack(Node<T> root){
            if(root.getRight()!=null){
                update_stack(root.getRight());
            }
            nodes_stack.push(root);
            if(root.getLeft()!=null){
                update_stack(root.getLeft());
            }
        }


        @Override
        public boolean hasNext() {
            return !nodes_stack.isEmpty();
        }


        @Override
        public T next() {
            if(hasNext()){
                return nodes_stack.pop().getValue();

            }
            else {
                throw new NoSuchElementException();
            }
        }
        private Node<T> current_node;
        private Stack<Node<T>> nodes_stack=new Stack<>();
    }
}
