public class Task5 {
    public static void main(String [] src){

        int[] array = {2, -2, 4, 0, 14, -7};

        // A loop that outputs array elements
        System.out.print("Original: ");
        for(int current : array){
            System.out.print(current + " ");
        }

        // An loop that add 5 to every array elements and outputs these new elements
        System.out.print("\nModified: ");
        for(int i=0; i<array.length; i++){
            array[i] += 5;
            System.out.print(array[i] + " ");
        }
    }
}
