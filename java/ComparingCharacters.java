public class ComparingCharacters {
    public static void main(String[] args) {
        char ch1 = 'a'; //97
        char ch2 ='b';  //98
        if(ch1>ch2) System.out.println("yes");
        else System.out.println("No");
        System.out.println((int)ch1);
        System.out.println(ch2-ch1);
        int x=121;
        System.out.println(x);
        System.out.println((char)x);
        String s3="arjun";
        String s4="arun";
        int res = s3.compareTo(s4);
        if(res<0) System.out.println("s3 is smaller than s4");
        else if(res>0)System.out.println("s3 is greate than s3");
        else System.out.println("s3 is euals to s4");
    }
    
}
