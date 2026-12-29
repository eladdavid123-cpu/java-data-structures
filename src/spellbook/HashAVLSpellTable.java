package spellbook;

import java.util.LinkedList;
import java.util.List;

public class HashAVLSpellTable {
    private LinkedList<AVLTree> buckets[];
    private int tableSize;
    private int numSpells;

    public HashAVLSpellTable(int size) {
        this.tableSize=size;
        buckets=new LinkedList[tableSize];
    }

    private int hash(String category) {
        int hash1=0;
        for (int i=0;i<category.length();i++) {
            hash1 = hash1 +category.charAt(i);
        }
        return (hash1 % tableSize);
    }

    public void addSpell(Spell s) {
        numSpells=numSpells+1;
        int placement=hash(s.getCategory()) ;
        if(buckets[placement]==null) {
            buckets[placement]= new LinkedList<AVLTree>();
            buckets[placement].add(new AVLTree(s));
        }
        else if(category_place(s.getCategory(),placement)!=-1) {
            AVLTree Updated=buckets[placement].get(category_place(s.getCategory(),placement));
            Updated.insert(s);
            buckets[placement].set(category_place(s.getCategory(),placement),Updated);
        }
        else {
            buckets[placement].add(new AVLTree(s));
        }
        
        
    }
    /**
     * finds the place of the linked list
     */
    private int category_place(String category,int placement) {
        int index=0;
        if(buckets[placement]==null) {
            return -1;
        }
        while(index<buckets[placement].size()) {
            if(buckets[placement].get(index).getCategory().equals(category)) {
                return index;
            }
            index=index+1;
        }
        return -1;
    }

    /**
     * finds the spell with the category spellname and powerlevel
     * @category the category of the spell
     * @spellname the name of the spell we need to find
     * @powerLevel the level of the spell we need to find
     */
    public Spell searchSpell(String category, String spellName, int powerLevel) {
        int placement=hash(category);
        int Linkedlistplace=category_place(category,placement);
        if (Linkedlistplace==-1) {
            return null;
        }
        return buckets[placement].get(Linkedlistplace).search(spellName, powerLevel);
    }

    public int getNumberSpells(){
        //returns the number of spells
        return numSpells;
    }

    /**
     * returns the number of spells in the category
     * @category name of the category
     */
    public int getNumberSpells(String category){
        int placement=hash(category);
        int Linkedlistplace=category_place(category,placement);
        if (Linkedlistplace==-1) {
            return 0;
        }
        return buckets[placement].get(Linkedlistplace).getSize();
    }

    /**
     * returns the topK spells in the  category
     * @category the category of the spells
     * @k the amount of spells we need to pick
     */
    public List<Spell> getTopK(String category, int k) {
        int placement=hash(category);
        int Linkedlistplace=category_place(category,placement);
        if (Linkedlistplace==-1) {
            return new LinkedList<Spell>();
        }
        return buckets[placement].get(Linkedlistplace).getTopK(k);
    }
}
