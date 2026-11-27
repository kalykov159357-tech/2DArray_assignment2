public class Task1 {
    public static void main(String [] src){
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8};

        System.out.print("Array: ");
        for(int i=0; i<array.length; i+=2){ // A loop that print values at indices 0, 2, 4, and 6.
            System.out.print(array[i] + " ");
        }
    }

}
