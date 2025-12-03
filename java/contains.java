import java.util.Arrays;

public class contains {
    public static void main(String[] args) {
        String sentence="java is a goat programming language";
        String word="goat";
        char ch='g';
        boolean ans=sentence.contains(word);
        System.out.println(ans);
        System.out.println(sentence.contains("mmi"));
        System.out.println(sentence.contains("lnu"));
        String vowels="aeiouAEIOU";
        System.out.println(sentence.contains(""+ch));
        //splitting using space
        String words[]=sentence.split(" ");
        for(int i=0;i<words.length;i++){
            System.out.println(words[i]);
            //printing date
            String date="28-7-2025";
            System.out.println(Arrays.toString(date.split("-")));
            word="james gosling";
            char ch1='e';
            char ch2='z';
            char ch3='a';
            System.out.println(word.indexOf(ch1));
            System.out.println(word.indexOf(ch2));
            word="java";
            System.out.println(word.indexOf(ch3,2));
        }
    }
}
