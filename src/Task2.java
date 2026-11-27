public class Task2 {
    public static void main(String [] src){
        int[] array = {-1, -2, 3, -4, 5, -6, 7, 8, -9, 10};
        int sum=0;

        // An algorithm that calculates the sum of positive number
        for(int i=0; i<array.length; i++){
            if(array[i] > 0){
                sum+=array[i];
            }
        }
        System.out.println("Sum: " + sum);
    }
}
