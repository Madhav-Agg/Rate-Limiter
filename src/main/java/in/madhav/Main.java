package in.madhav;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
            TokenBucket bucket = new TokenBucket(5,1);
            for(int i=1;i<=8;i++){
                if(bucket.allowRequest()){
                    System.out.println("Request" + i + " :Allowed");
                }else{
                    System.out.println("Request" + i + " :Rejected");
                }
            }
            Thread.sleep(2000);
            System.out.println("/nAfter 2 second sleep:");
            if(bucket.allowRequest()){
                System.out.println("Request Allowed");
            }else{
                System.out.println("Request Rejected");
            }
        }
    }
