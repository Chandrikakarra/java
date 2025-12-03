public class StringExample1 {
    public static void main(String[] args) {
       String S="hello world";
        //acess -->str_name[index],s[0],s[10];
        //to acess characters from string
        //you nedd to use charAt() method
        //String_name.charAt(index_Value);
        int len=S.length();
        System.out.println(len);
        //run a loop on string
        for(int i=0;i<S.length();i++){
            System.out.println(S.charAt(i));
        }

        //run a loop in reverse
        for(int j=S.length()-1;j>=0;j--){
            System.out.println(S.charAt(j));
        }

        }
    }
    

