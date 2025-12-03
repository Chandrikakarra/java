public class dimensionarray {
    public static void main(String[] args) {
        /*int[][] arr={{10,20},{30,40},{50,60}};
        System.out.println(arr.length);
        System.out.println(arr[1][1]);
        System.out.println(arr[0][1]);
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }*/
        String[] moneyHeist={"professor","berlin","tokyo"};
        String[] squidGame={"player_456","player_100","player_222"};
        String[] breakingBad={"walter","jesse","skyler"};
        String[][] webSeriesCaSt={moneyHeist,squidGame,breakingBad};
        for(int i=0;i<webSeriesCaSt.length;i++){
            for(int j=0;j<webSeriesCaSt[i].length;j++){
                System.out.println(webSeriesCaSt[i][j]+" ");
            }
        }
    
        
    }
}
