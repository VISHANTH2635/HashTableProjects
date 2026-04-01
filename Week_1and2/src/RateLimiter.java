import java.util.*;

class TokenBucket {
    int tokens;
    long lastRefill;
    int maxTokens;
    int refillRate;

    TokenBucket(int maxTokens, int refillRate) {
        this.tokens = maxTokens;
        this.maxTokens = maxTokens;
        this.refillRate = refillRate;
        this.lastRefill = System.currentTimeMillis();
    }

    synchronized boolean allowRequest() {
        long now = System.currentTimeMillis();
        long seconds = (now - lastRefill) / 1000;
        int refill = (int)(seconds * refillRate);
        if (refill > 0) {
            tokens = Math.min(maxTokens, tokens + refill);
            lastRefill = now;
        }
        if (tokens > 0) {
            tokens--;
            return true;
        }
        return false;
    }

    int remaining() {
        return tokens;
    }
}

public class RateLimiter {
    private HashMap<String, TokenBucket> clients = new HashMap<>();

    public boolean checkRateLimit(String clientId) {
        clients.putIfAbsent(clientId, new TokenBucket(1000, 1000/3600));
        TokenBucket bucket = clients.get(clientId);
        boolean allowed = bucket.allowRequest();

        if (allowed)
            System.out.println("Allowed (" + bucket.remaining() + " requests remaining)");
        else
            System.out.println("Denied (0 requests remaining)");

        return allowed;
    }

    public static void main(String[] args) {
        RateLimiter limiter = new RateLimiter();
        limiter.checkRateLimit("abc123");
        limiter.checkRateLimit("abc123");
    }
}