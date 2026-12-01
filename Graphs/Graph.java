package Graphs;

public class Graph {
    int size;             // Total number of vertices (e.g., 5)
    String[] vertices;    // Vertices ke naam store karne ke liye (e.g., "A", "B", "C")
    boolean[][] a;        // Adjacency Matrix: true = edge exists, false = no edge

    // 1. Constructor: Vertices ka array leta hai aur khali (false) matrix banata hai
    public Graph(String[] args) {
        size = args.length;
        vertices = new String[size];
        System.arraycopy(args, 0, vertices, 0, size);
        a = new boolean[size][size]; // Java mein by-default sab 'false' (0) hota hai
    }

    // 2. Edge Add Karna: Do vertices v aur w ke beech undirected edge lagana
    public void add(String v, String w) {
        int i = index(v), j = index(w);
        a[i][j] = a[j][i] = true; // Undirected hai, isliye dono side true!
    }

    // 3. Pooray Graph ko readable String mein print karna: {A:BC,B:ACD,...}
    public String toString() {
        if (size == 0) return "{}";
        StringBuffer buf = new StringBuffer("{" + vertex(0));
        for (int i = 1; i < size; i++)
            buf.append("," + vertex(i));
        return buf + "}";
    }

    // 4. Helper: Kisi vertex name (e.g., "C") ka array index (e.g., 2) dhoondhna
    private int index(String v) {
        for (int i = 0; i < size; i++)
            if (vertices[i].equals(v)) return i;
        return a.length; // Agar vertex na mile to out-of-bounds return karega
    }

    // 5. Helper: Aik vertex aur uske saare neighbors ki string banana (e.g., "A:BC")
    private String vertex(int i) {
        StringBuffer buf = new StringBuffer(vertices[i] + ":");
        for (int j = 0; j < size; j++)
            if (a[i][j]) buf.append(vertices[j]);
        return buf + "";
    }

    public static void main(String[] args) {
        String[] nodes = {"A", "B", "C", "D"};
        Graph g = new Graph(nodes);

        g.add("A", "B");
        g.add("A", "C");
        g.add("B", "C");
        g.add("B", "D");
        g.add("C", "D");

        System.out.println(g.toString()); // Output: {A:BC,B:ACD,C:ABD,D:BC}
    }
}
