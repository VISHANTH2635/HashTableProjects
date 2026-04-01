import java.util.*;

public class MultiLevelCache {

    private LinkedHashMap<String,String> L1 =
            new LinkedHashMap<>(10000,0.75f,true){
                protected boolean removeEldestEntry(Map.Entry eldest){
                    return size()>10000;
                }
            };

    private HashMap<String,String> L2=new HashMap<>();
    private HashMap<String,String> database=new HashMap<>();

    public String getVideo(String id){

        if(L1.containsKey(id)){
            System.out.println("L1 Cache HIT");
            return L1.get(id);
        }

        if(L2.containsKey(id)){
            System.out.println("L2 Cache HIT → Promoted to L1");
            L1.put(id,L2.get(id));
            return L2.get(id);
        }

        if(database.containsKey(id)){
            System.out.println("Database HIT → Added to L2");
            L2.put(id,database.get(id));
            return database.get(id);
        }

        return null;
    }

    public static void main(String[] args){

        MultiLevelCache cache=new MultiLevelCache();

        cache.database.put("video_123","MovieData");

        cache.getVideo("video_123");
        cache.getVideo("video_123");
    }
}