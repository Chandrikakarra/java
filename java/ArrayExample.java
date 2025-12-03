
public class ArrayExample {
    public static void main(String[] args) {
        int [] arr={10,20,30,40,50};
        System.out.println(arr.length);
        System.out.println(arr[2]);
        for(int i=0;i<arr.length;i++){
            System.out.println(i+"-->"+arr[i]);
            for(int j=arr.length;j>=0;j--){
                System.out.println(j+"-->"+arr[j]);
            }
        }
        String[] name={"ram","don","geetha"};
        System.out.println(name.length);
        System.out.println(name[2]);
        
    }
        
    }
        
    
    

