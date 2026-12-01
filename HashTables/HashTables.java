// // class country{
// //     String name;
// //     int population;
// //     String Language;

// //     country(String name, int population, String Language){
// //         this.name = name;
// //         this.population = population;
// //         this.Language = Language;
// //     }
    
// //     @Override
// //     public String toString(){
// //         return "Country: " + name + ", Population: " + population + ", Language: " + Language;
// //     }
// // }


// // public class HashTables implements IHashTables {
// //     private Entry[] entries = new Entry[11];
// //     private int size;
// //     Entry NIL = new Entry(null, null);

// //     private class Entry {
// //         Object key;
// //         Object value;
// //          Entry(Object key, Object value) {
// //             this.key = key;
// //             this.value = value;
// //         }
// //     }

// //     public int size() {
// //         return size;
// //     }

// //     public int hash(Object key) {
// //         return Math.abs(key.hashCode()) % entries.length;
// //     }

// //     // public Object get(Object key){
// //     //     return entries[hash(key)].value;
// //     // }

// //     public Object get(Object key){
// //         int h = hash(key);
// //         for (int i = 0; i < entries.length; i++) {
// //             int j = (h + i) % entries.length;
// //             Entry entry = entries[j];
// //             if (entry == null) {
// //                 break;
// //             }
// //             if (entry == NIL){
// //                 continue;
// //             }
// //             if (entry.key.equals(key)) {
// //                 return entry.value;
// //             }
// //         }
// //         return null;
// //     }

// //     // public Object put(Object key, Object value){
// //     //     entries[hash(key)] = new Entry(key,value);
// //     //     ++size;
// //     //     return null;
// //     // }

// //     public Object put(Object key, Object value){
// //         int h = hash(key);
// //         for (int i = 0; i < entries.length; i++) {
// //             int j = (h + i) % entries.length;
// //             Entry entry = entries[j];
// //             if (entry == null ){
// //                 entries[j] = new Entry(key, value);
// //                 ++size;
// //                 return null;
// //             }
// //             throw new IllegalStateException("Hash table is full");
// //         }
// //         return null;
// //     }
            
// //     // public Object remove(Object key){
// //     //     Object temp = entries[hash(key)].value;
// //     //     entries[hash(key)] = null;
// //     //     --size;
// //     //     return temp;
// //     // }

// //     public Object remove(Object key){
// //         int h = hash(key);
// //         for (int i = 0; i < entries.length; i++) {
// //             int j = (h + i) % entries.length;
// //             Entry entry = entries[j];
// //             if (entry == null) {
// //                 break;
// //             }
// //             if (entry.key.equals(key)) {
// //                 Object temp = entry.value;
// //                 entries[j] = NIL;
// //                 --size;
// //                 return temp;
// //             }
// //         }
// //         return null;
// //     }        
// // }


// // class Main {
// //     public static void main(String[] args) {
// //         HashTables ht = new HashTables();
// //         country c1 = new country("USA", 331000000, "English");
// //         country c2 = new country("India", 1380000000, "Hindi");
// //         country c3 = new country("China", 1439323776, "Mandarin");
// //         country c4 = new country("France", 67000000, "French");
// //         country c5 = new country("Pakistan", 220000000, "Urdu");

// //         ht.put("US", c1);
// //         ht.put("IN", c2);
// //         ht.put("CN", c3);
// //         ht.put("FR", c4);
// //         ht.put("PK", c5);

// //         System.out.println(ht.get("US"));
// //         System.out.println(ht.get("IN"));
// //         System.out.println(ht.get("CN"));
// //         System.out.println(ht.get("FR"));
// //         System.out.println(ht.get("PK"));
// //     }
// // }    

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

// public class HashTables implements IHashTables {

//     // Inner class: Har array slot mein Key aur Value ko jor kar rakhne ka dabba
//     private class Entry {
//         Object key;
//         Object value;

//         Entry(Object key, Object value) {
//             this.key = key;
//             this.value = value;
//         }
//     }

//     private Entry[] entries = new Entry[11]; // 11 slots ka array (initially sab null)
//     private int size;                        // Abhi kitne records store hain (starts at 0)

//     public int size() {
//         return size;
//     }

//     public int hash(Object key) {
//         return Math.abs(key.hashCode()) % entries.length;
//     }

//     public Object put(Object key, Object value) {
//         entries[hash(key)] = new Entry(key, value);
//         ++size;
//         return null;
//     }

//     public Object get(Object key) {
//         return entries[hash(key)].value;
//     }

//     public Object remove(Object key) {
//         Object temp = entries[hash(key)].value;
//         entries[hash(key)] = null;
//         --size;
//         return temp;
//     }
// }

// class Main {
//     public static void main(String[] args) {
//         HashTables ht = new HashTables();

//         Country c1 = new Country("USA", 331000000, "English");
//         Country c2 = new Country("India", 1380000000, "Hindi");
//         Country c3 = new Country("China", 1439323776, "Mandarin");
//         Country c4 = new Country("France", 67000000, "French");
//         Country c5 = new Country("Pakistan", 220000000, "Urdu");

//         ht.put("US", c1);
//         ht.put("IN", c2);
//         ht.put("CN", c3);
//         ht.put("FR", c4);
//         ht.put("PK", c5);

//         System.out.println(ht.get("US"));
//         System.out.println(ht.get("IN"));
//         System.out.println(ht.get("CN"));
//         System.out.println(ht.get("FR"));
//         System.out.println(ht.get("UK")); // This will return null since "UK" is not in the hash table
//     }
// }