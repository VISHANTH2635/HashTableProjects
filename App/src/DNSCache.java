import java.util.*;

class DNSEntry {
    String domain;
    String ipAddress;
    long expiryTime;

    DNSEntry(String domain, String ipAddress, long ttlSeconds) {
        this.domain = domain;
        this.ipAddress = ipAddress;
        this.expiryTime = System.currentTimeMillis() + (ttlSeconds * 1000);
    }

    boolean isExpired() {
        return System.currentTimeMillis() > expiryTime;
    }
}

public class DNSCache {

    private final int MAX_SIZE = 5;

    private LinkedHashMap<String, DNSEntry> cache =
            new LinkedHashMap<String, DNSEntry>(16, 0.75f, true) {
                protected boolean removeEldestEntry(Map.Entry<String, DNSEntry> eldest) {
                    return size() > MAX_SIZE;
                }
            };

    private int hits = 0;
    private int misses = 0;

    public String resolve(String domain) {

        if (cache.containsKey(domain)) {
            DNSEntry entry = cache.get(domain);

            if (!entry.isExpired()) {
                hits++;
                return "Cache HIT → " + entry.ipAddress;
            } else {
                cache.remove(domain);
                System.out.println("Cache EXPIRED → Query upstream");
            }
        }

        misses++;
        String ip = queryUpstreamDNS(domain);
        cache.put(domain, new DNSEntry(domain, ip, 300));

        return "Cache MISS → Query upstream → " + ip + " (TTL: 300s)";
    }

    private String queryUpstreamDNS(String domain) {

        if (domain.equals("google.com"))
            return "172.217.14." + (200 + new Random().nextInt(20));

        if (domain.equals("youtube.com"))
            return "142.250.190." + (100 + new Random().nextInt(20));

        return "93.184.216.34";
    }

    public void getCacheStats() {

        int total = hits + misses;
        double hitRate = total == 0 ? 0 : (hits * 100.0 / total);

        System.out.println("Hit Rate: " + hitRate + "%");
    }

    public static void main(String[] args) throws Exception {

        DNSCache dns = new DNSCache();

        System.out.println("resolve(\"google.com\") → " + dns.resolve("google.com"));

        System.out.println("resolve(\"google.com\") → " + dns.resolve("google.com"));

        System.out.println("... waiting for expiry simulation ...");

        Thread.sleep(2000);

        System.out.println("resolve(\"google.com\") → " + dns.resolve("google.com"));

        dns.getCacheStats();
    }
}