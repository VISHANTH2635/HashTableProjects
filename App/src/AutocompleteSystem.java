import java.util.*;

public class AutocompleteSystem {

    private HashMap<String, Integer> queryFreq = new HashMap<>();

    public void addQuery(String query) {
        queryFreq.put(query, queryFreq.getOrDefault(query, 0) + 1);
    }

    public void search(String prefix) {

        PriorityQueue<Map.Entry<String,Integer>> pq =
                new PriorityQueue<>((a,b)->b.getValue()-a.getValue());

        for (Map.Entry<String,Integer> e : queryFreq.entrySet()) {
            if (e.getKey().startsWith(prefix))
                pq.add(e);
        }

        int rank = 1;
        while (!pq.isEmpty() && rank <= 10) {
            Map.Entry<String,Integer> e = pq.poll();
            System.out.println(rank + ". " + e.getKey() + " (" + e.getValue() + " searches)");
            rank++;
        }
    }

    public static void main(String[] args) {

        AutocompleteSystem system = new AutocompleteSystem();

        system.addQuery("java tutorial");
        system.addQuery("javascript");
        system.addQuery("java download");
        system.addQuery("java tutorial");

        system.search("jav");
    }
}