package searchtree;

public class Map<T extends Comparable<T>,E> {
    //map constructor
    public Map() {
        this.bst=new BinarySearchTree<map_object<T,E>>();
        size=0;
    }
    //adds a new object called map object to the tree its placement is based on the key
    public boolean add(T key, E value) {
        map_object<T, E> current_object =new map_object<T,E>(key,value);
        if(bst.add(current_object)){
            size++;
            return true;
        }
        return false;
    }
    //returns the value of a certain key first finds the key in the tree then returns the value
    public E get(T key) {
        map_object<T, E> current_object =new map_object<T,E>(key,null);
        if(bst.contains(current_object)){
            map_object<T,E> newobj= bst.get(current_object);
            return newobj.getValue();
        }
        return null;
    }
    //returns the size
    public int size() {
        return size;
    }
    //checks if a ket is inside the tree
    public boolean contains(T key) {
        map_object<T, E> current_object =new map_object<T,E>(key,null);
        return bst.contains(current_object);
    }

    private BinarySearchTree<map_object<T,E>> bst;
    private int size;
}
//a new comparable object which gets a key and a value comparable only with key
class map_object<T extends Comparable<T>,E> implements Comparable<map_object<T, E>> {
    public T key;
    public E value;
    //consturctor
    public map_object(T key, E value) {
        this.key = key;
        this.value = value;
    }
    //compartor
    public int compareTo(map_object<T, E> object2) {
        return this.key.compareTo(object2.key);
    }
    //returns key
    public T getKey() {
        return key;
    }
    //returns value
    public E getValue() {
        return value;
    }
}
