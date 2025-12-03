public class task7 {
    public static void main(String[] args) {
        String s1="123";
        String reversed=new StringBuilder(s1).reverse().toString();
        System.out.println(s1.equals(reversed));
        //equalignorecase
        String s2="abc";
        String s3="ABC";
        System.out.println(s2.equalignorecase(s3));
       
        }
      
    }
    

