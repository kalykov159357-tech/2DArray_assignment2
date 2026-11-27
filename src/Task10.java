public class Task10 {
    public static void main(String [] src){

        int[][] array = {
                {1, 0, 0},
                {0, 1, 0},
                {0, 0, 1}
        };
        int count = 0;

        // An algorithm that outputs array elements and counts the number of elements that equal to 0 of array
        for(int i=0; i<array.length; i++){
            System.out.println();

            for(int j=0; j<array[i].length; j++){
                System.out.print(array[i][j] + " ");

                if(array[i][j] == 0){
                    count++;
                }
            }
        }
        System.out.println("\nCount: " + count);
    }
}
