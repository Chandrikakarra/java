import java.util.Scanner;
public class String {
    public static void main(String[] args) {
        Scanner SC=new Scanner(System.in);
        int n=SC.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=SC.nextInt();
        }
        for(int i=n-1;i>=0;i--){
            System.out.println(arr[i]);
        }
    }  
}
