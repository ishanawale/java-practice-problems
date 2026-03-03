//The Prime Sieve: Write a program that 
// finds all prime numbers up to a given integer $n$ using the Sieve of 
// Eratosthenes algorithm.
import java.util.*;
public class prob1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("Enter no.: ");
        n=sc.nextInt();
        int i;
        System.out.println("prime number upto "+n+"are: ");
        for(i=2;i<n;i++){
            int f=0;
            for(int j=2;j<i;j++){
                if(i%j==0){
                    f=1;
                }
            }
            if (f==0) {
                System.out.println(i);
            }

        }



    }
}

 /*  
 Sugested code:::
 
 Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        System.out.println("Prime numbers up to " + n + ":");
        for (int i = 2; i <= n; i++) {
            if (isPrime[i]) {
                System.out.print(i + " ");
            }
        }
    }
}*/