import java.util.Scanner;
public class array6 {
    public static void main(String[] args) {
        Scanner SC=new Scanner(System.in);
        int n=SC.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=SC.nextInt();
        }
        int data=SC.nextInt();
        for(int i=0;i<n;i++){
            if(arr[i]==data){
                data=arr[i];
            }
        }
        System.out.println(data);
        SC.close(); 
    }
}
