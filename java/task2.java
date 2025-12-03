public class task2 {
    static boolean isfactor(int a,int b){
        if(b%a==0) return true;
        else return false;
    }
    public static void main(String[] args) {
        boolean result = isfactor(12,24);
        System.out.println(result);
    }
}
