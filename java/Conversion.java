public class Conversion {
    public static void main(String[] args) {
       
        //string into integers
        //integer class conatins some methods
        // which will help us convert number into string
        //and strings into numbers
        String num= "54";
       // Integer.pareseInt();-->takes a string and returns
       //it's integer representation in base -10(decimal system);
       int val = Integer.parseInt(num);
       System.out.println(val*val);
       //converting a binary into decimal
        System.out.println(Integer.parseInt("11011",2));
        //converting a hexa decimal into decimal
        System.out.println(Integer.parseInt("1b",16));
        //converting a octal string into decimal value
        System.out.println(Integer.parseInt("33",8));
        //integer to string convertion
        //toString() is used to convert a number into a string
        int x=27;
        System.out.println(Integer.toString(x,2));
        //binary of 27
        System.out.println(Integer.toString(x,2));
        //octal of 27
        System.out.println(Integer.toString(x,8));
        //hexadecimal of 27
        System.out.println(Integer.toString(x,16));
        String hexString = "1fa2d";
        System.out.println (Integer.toString(Integer.parseInt(hexString,16),2));
        //Integer.toHexString()-->base 16
        //Integer.tobinarystring()-->base 2
        //Integer.tooctalString()-->base 8

    
        

    }
    
}
