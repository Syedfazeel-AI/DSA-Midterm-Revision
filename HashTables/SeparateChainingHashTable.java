package HashTables;

class Country {
    String name;
    int population;
    String language;

    Country(String name, int population, String language) {
        this.name = name;
        this.population = population;
        this.language = language;
    }

    @Override
    public String toString() {
        return "Country: " + name + ", Population: " + population + ", Language: " + language;
    }
}

public class SeparateChainingHashTable implements IHashTables {
    private Entry[] entries;
    private int size;
    private float loadFactor;

    // Inner class: Ab is mein 'next' pointer aa gaya (Linked List Node ban gaya!)
    private class Entry {
        Object key, value;
        Entry next;

        Entry(Object k, Object v, Entry n) {
            key = k;
            value = v;
            next = n;
        }

        public String toString() {
            return key + "=" + (Country) value;
        }
    }

    // --- 3 Constructors ---
    public SeparateChainingHashTable(int capacity, float loadFactor) {
        entries = new Entry[capacity];
        this.loadFactor = loadFactor;
    }

    public SeparateChainingHashTable(int capacity) {
        this(capacity, 0.75F);
    }

    public SeparateChainingHashTable() {
        this(101);
    }

    public int size() {
        return size;
    }

    // --- Hash Function (Exact Same!) ---
    public int hash(Object key) {
        if (key == null) throw new IllegalArgumentException();
        return (key.hashCode() & 0x7FFFFFFF) % entries.length;
    }

    // --- 1. GET Method (Bucket ki Linked List mein search) ---
    public Object get(Object key) {
        int h = hash(key);
        for (Entry e = entries[h]; e != null; e = e.next) {
            if (e.key.equals(key)) return e.value; // Success!
        }
        return null; // Key not found
    }

    // --- 2. PUT Method (Update OR Insert at Head of Chain) ---
    public Object put(Object key, Object value) {
        int h = hash(key);
        // Step 1: Check karo kahin key pehle se is bucket ki chain mein to nahi?
        for (Entry e = entries[h]; e != null; e = e.next) {
            if (e.key.equals(key)) {
                Object oldValue = e.value;
                e.value = value;
                return oldValue; // Successful update
            }
        }
        // Step 2: Nahi mila -> naya node chain ke bilkul HEAD par jor do!
        entries[h] = new Entry(key, value, entries[h]);
        ++size;
        if (size > loadFactor * entries.length) rehash();
        return null; // Successful insertion
    }

    // --- 3. REMOVE Method (Standard Linked List Deletion using prev & e) ---
    public Object remove(Object key) {
        int h = hash(key);
        for (Entry e = entries[h], prev = null; e != null; prev = e, e = e.next) {
            if (e.key.equals(key)) {
                Object oldValue = e.value;
                if (prev == null) entries[h] = e.next; // Agar pehla (head) node delete ho raha hai
                else prev.next = e.next;               // Agar beech ya aakhir ka node delete ho raha hai
                --size;
                return oldValue; // Success!
            }
        }
        return null; // Key not found
    }

    // --- 4. REHASH Method (Purane nodes ko naye buckets mein shift karna) ---
    private void rehash() {
        Entry[] oldEntries = entries;
        entries = new Entry[2 * oldEntries.length + 1];
        for (int k = 0; k < oldEntries.length; k++) {
            for (Entry old = oldEntries[k]; old != null; ) {
                Entry e = old;         // 1. Hold current node ka reference
                old = old.next;        // 2. Agle node ka address pehle hi bacha lo!
                int h = hash(e.key);   // 3. Naye array length ke hisaab se naya bucket index nikalo
                e.next = entries[h];   // 4. Node ko naye bucket ke head par jor do
                entries[h] = e;
            }
        }
    }
}

class Main {
    public static void main(String[] args) {
        SeparateChainingHashTable ht = new SeparateChainingHashTable(11);

        ht.put("US", new Country("USA", 331000000, "English"));     // bucket 1
        ht.put("PK", new Country("Pakistan", 220000000, "Urdu"));   // bucket 3
        ht.put("CN", new Country("China", 1439323776, "Mandarin")); // bucket 10
        ht.put("DE", new Country("Germany", 83000000, "German"));   // bucket 10 -> Chain ban gayi: [DE -> CN -> null]

        System.out.println("China:   " + ht.get("CN"));
        System.out.println("Germany: " + ht.get("DE"));
        System.out.println("Missing: " + ht.get("UK")); // null (no crash)

        // Delete head of bucket 10 ("DE"), "CN" bilkul safe rahega!
        ht.remove("DE");
        System.out.println("After removing DE, China is still found: " + ht.get("CN"));
    }
}