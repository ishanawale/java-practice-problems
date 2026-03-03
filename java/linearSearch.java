import java.util.*;
public class linearSearch {
    public static void main(String[] args){
    int arr[]={1,4,6,456,45,78,25,86,467,234,97,35,35};
    int f=0;
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter Element to search in array: ");
    int key=sc.nextInt();    
    for(int i=0;i<13;i++){
        if(arr[i]==key){
            System.out.println("Element fount at index: "+i);
            f=1;
        }
    }
    if(f==0){
        System.out.println("Element not found.");
    }
    }
}
