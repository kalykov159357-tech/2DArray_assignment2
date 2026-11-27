public class Task9 {
    public static void main(String [] src){
        int[][] array = {{1, 2, 3}, {4, 5, 6}};

        for(int i=0; i<array.length; i++){
            System.out.println();

            for(int j=0; j<array[i].length; j++){
                System.out.print(array[i][j] + " ");
            }
        }


    }
}
