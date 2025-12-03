import java.util.Scanner;
import java.util.Arrays;
public class chandu {
    public static void main(String[] args) {
        Scanner SC=new Scanner(System.in);
        int n=SC.nextInt();
        int[] arr=new int[n];
         Arrays.sort(arr);
        for(int res:arr){
            System.out.println(res);
        }
    }
}
