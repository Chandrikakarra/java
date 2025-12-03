import java.util.Scanner;
public class chand {
    public static void main(String[] args) {
        Scanner SC=new Scanner(System.in);
        int n=SC.nextInt();
        int[] arr=new int[n];
            int first=arr[0];
            int second=arr[0];
            for(int i=0;i<n;i++){
                    if(arr[i]>first){
                        second=first;
                        first=arr[i];
                    }
                    else if(arr[i]>second){
                        second=arr[i];
                    }    
                    }
                    System.out.println("second:"+second);
            }
            }

