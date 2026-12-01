// class Country {
//     String name;
//     int population;
//     String language;

//     Country(String name, int population, String language) {
//         this.name = name;
//         this.population = population;
//         this.language = language;
//     }

//     @Override
//     public String toString() {
//         return "Country: " + name + ", Population: " + population + ", Language: " + language;
//     }
// }

// public class QHashTables implements IHashTables {
//     private Entry[] entries;
//     private int size, used;
//     private float loadFactor;
//     private final Entry NIL = new Entry(null, null); // Dummy tombstone for deleted slots

//     // Inner class for Key-Value pair
//     private class Entry {
//         Object key, value;

//         Entry(Object k, Object v) {
//             key = k;
//             value = v;
//         }
//     }

//     // --- 3 Constructors (Constructor Overloading) ---
//     public QHashTables(int capacity, float loadFactor) {
//         entries = new Entry[capacity];
//         this.loadFactor = loadFactor;
//     }

//     public QHashTables(int capacity) {
//         this(capacity, 0.5F); // Default load factor = 50%
//     }

//     public QHashTables() {
//         this(101);             // Default prime capacity = 101
//     }

//     public int size() {
//         return size;
//     }

//     // --- Core Helper 1: Hash Function ---
//     public int hash(Object key) {
//         if (key == null) throw new IllegalArgumentException();
//         return (key.hashCode() & 0x7FFFFFFF) % entries.length;
//     }

//     // --- Core Helper 2: Linear Probing Formula ---
//     private int nextProbe(int h, int i) {
//         return (h + i*i) % entries.length; // Checks h, h+1, h+2, ... with wrap-around
//     }

//     // --- 1. GET Method ---
//     public Object get(Object key) {
//         int h = hash(key);
//         for (int i = 0; i < entries.length; i++) {
//             int j = nextProbe(h, i);
//             Entry entry = entries[j];
//             if (entry == null) break;                   // Khali dabba -> aage key ho hi nahi sakti
//             if (entry == NIL) continue;                 // Deleted dabba -> ruko mat, aage check karo
//             if (entry.key.equals(key)) return entry.value; // Mil gaya!
//         }
//         return null; // Key not found (No crash!)
//     }

//     // --- 2. PUT Method (Insert + Update + Auto Rehash) ---
//     public Object put(Object key, Object value) {
//         if (used > loadFactor * entries.length) rehash();
//         int h = hash(key);
//         for (int i = 0; i < entries.length; i++) {
//             int j = nextProbe(h, i);
//             Entry entry = entries[j];
//             if (entry == null) {
//                 entries[j] = new Entry(key, value);
//                 ++size;
//                 ++used;
//                 return null; // Brand new insertion success
//             }
//             if (entry == NIL) continue;
//             if (entry.key.equals(key)) {
//                 Object oldValue = entry.value;
//                 entries[j].value = value;
//                 return oldValue; // Existing key updated!
//             }
//         }
//         return null; // Table overflow
//     }

//     // --- 3. REMOVE Method (Tombstone Deletion) ---
//     public Object remove(Object key) {
//         int h = hash(key);
//         for (int i = 0; i < entries.length; i++) {
//             int j = nextProbe(h, i);
//             Entry entry = entries[j];
//             if (entry == null) break;
//             if (entry == NIL) continue;
//             if (entry.key.equals(key)) {
//                 Object oldValue = entry.value;
//                 entries[j] = NIL; // null nahi, NIL rakha!
//                 --size;           // Notice: 'used' kam NAHI hota!
//                 return oldValue;
//             }
//         }
//         return null; // Key not found
//     }

//     // --- 4. REHASH Method (Grow + Clean all NILs) ---
//     private void rehash() {
//         Entry[] oldEntries = entries;
//         entries = new Entry[2 * oldEntries.length + 1]; // Double + 1 (e.g., 11 -> 23)
//         for (int k = 0; k < oldEntries.length; k++) {
//             Entry entry = oldEntries[k];
//             if (entry == null || entry == NIL) continue; // Khali aur NIL kachra chhor do
//             int h = hash(entry.key);                     // Naye length ke hisaab se naya hash!
//             for (int i = 0; i < entries.length; i++) {
//                 int j = nextProbe(h, i);
//                 if (entries[j] == null) {
//                     entries[j] = entry;
//                     break;
//                 }
//             }
//         }
//         used = size; // Saare NIL saaf ho gaye, ab used == size!
//     }
// }

// class Main {
//     public static void main(String[] args) {
//         QHashTables ht = new QHashTables(11); // Size 11 rakh kar collision test karte hain

//         ht.put("US", new Country("USA", 331000000, "English"));        // index 1
//         ht.put("IN", new Country("India", 1380000000, "Hindi"));       // index 9
//         ht.put("CN", new Country("China", 1439323776, "Mandarin"));    // index 10
//         ht.put("DE", new Country("Germany", 83000000, "German"));      // index 10 -> COLLISION! Probes to 0!
//         ht.put("PK", new Country("Pakistan", 220000000, "Urdu"));      // index 3

//         System.out.println("China:   " + ht.get("CN"));
//         System.out.println("Germany: " + ht.get("DE")); // Dono zinda hain!
//         System.out.println("Missing: " + ht.get("UK")); // Ab crash nahi, clean 'null' aayega!

//         // Tombstone (NIL) Test: China ko delete karo, phir Germany dhoondho!
//         ht.remove("CN");
//         System.out.println("After removing CN, Germany is still found: " + ht.get("DE"));
//     }
// }