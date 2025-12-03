public class ArrayClone {
    public static void main(String[] args) {
        int A[]={10,20,30};
        int [] B=A.clone();// duplicate array using clone
        B[1]=200;
        System.out.println(A[1]);
        //using of foreachloop
        int[] C={10,20,30};
        for(int eachvalue:C){
            System.out.println(eachvalue*eachvalue);
            String[] names={"alice","boby","jan"};
            for(String eachName:names){
                System.out.println(eachName.charAt(0));
            }
        }
    }
    
}
