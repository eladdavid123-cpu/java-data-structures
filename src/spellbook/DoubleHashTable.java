package spellbook;

public class DoubleHashTable {
    private SpellSimple[] table;
    private int capacity;
    private int size;
    private int steps=0;

    public DoubleHashTable(int capacity) {
        this.capacity=capacity;
        this.table=new SpellSimple[capacity];
    }

    /**
     * puts a new spell in the hashtable
     * @spell the spell we put in the table
     * returns true if the spell has been put on table false otherwise
     */
    public boolean put(SpellSimple spell) {
        steps=0;
        if (size==capacity) {
            return false;
        }
        else {
            for(int i=0;i<capacity;i++) {
                int index=((hash1(spell.getName())+i*hash2(spell.getName()))%capacity);
                if (table[index]== null ) {
                    table[index]=spell;
                    size=size+1;
                    return true;
                }
                steps=steps+1;
            }
        }
        return false;
     }


    /**
     * returns the words needed to cast a spell
     * @name the name of the spell we need the word
     */
    public String getCastWords(String name) {
        steps=0;
        for(int i=0;i<capacity;i++) {
            int index=(hash1(name)+i*hash2(name))%capacity;
            if (table[index] == null ) {
                return null;
            }
            if (table[index].getName().equals(name)) {
                return table[index].getWords();
            }
            steps=steps+1;
        }
        return null;
    }

    /**
     * returns the amount of used spaces in hastable;
     */
    public int getSize() {
        return size;
    }

    /**
     * return the steps that happened in the last put/get
     */
    public int getLastSteps() {
        return steps;
        }

    private int hash1(String name) {
        //calculates hash1
        int hash=0;
        for (int i=0;i<name.length();i++) {
            hash = hash +name.charAt(i)*31;
        }
        return (hash%capacity);

    }

    private int hash2(String name) {
        //calculates hash2
        int hash=0;
        for (int i=0;i<name.length();i++) {
            hash = hash +name.charAt(i)*13;
        }
        return (1+hash%(capacity-2));
    }
}
