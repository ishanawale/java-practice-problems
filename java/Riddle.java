import java.util.Scanner;

public class Riddle {
    public static void main(String[] args) {
        // Write your code here 💖
        Scanner sc =new Scanner(System.in);
        String ans="";
       while (!ans.equalsIgnoreCase("echo")) {
        System.out.println("to Escape this room solve this \nI speak without a mouth and hear without ears. I have no body, but I come alive with the wind. What am I?\nAsn: ");
        ans=sc.nextLine();
    
           if (!ans.equalsIgnoreCase("echo")) {
                System.out.println("\nYour ans is wrong \nPlease try again!!!!!\n");
            }
        }
        System.out.print("congratulation you are right!!!!!!");
    }
}
