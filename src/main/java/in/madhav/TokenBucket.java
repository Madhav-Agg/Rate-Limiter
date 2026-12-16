package in.madhav;

public class TokenBucket {
    private final int capacity;
    private final double refillrate;

    private double tokens;
    private long lastRefillTime;

    public TokenBucket(int capacity, double refillrate){
        this.capacity = capacity;
        this.refillrate =refillrate;

        this.tokens = tokens;
        this.lastRefillTime = System.nanoTime();
    }

    private void refill(){
        long currentTime = System.nanoTime();

        double elapsedTime = (currentTime - lastRefillTime) * 1_000_000_000.0;

        double newTokens = elapsedTime * refillrate;

        //min- so we dont exceed bucket capacity
        tokens =Math.min(capacity, tokens+newTokens);


        lastRefillTime = currentTime;
    }
    public boolean allowRequest(){
        refill();
        //allow or reject requests
        if(tokens >=1){
            tokens--;
            return true;
        }
        return false;
    }

}
