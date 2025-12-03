import java.util.Scanner;
public class patterns2 {
    public static void main(String[] args) {
        Scanner SC=new Scanner(System.in);
        int n=SC.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" 1");
            }
            System.out.println();
        }
        SC.close();
    }    
}
