public class Task6 {
    public static void main(String [] src){
        int[] array = {5, 9, 0, -1, 14, -6, 2, 6};
        int count = 0;

        // A loop that outputs array elements
        System.out.print("Array: ");
        for(int current : array){
            System.out.print(current + " ");
        }

        // An algorithm that counts the number of elements that larger than first element
        for(int i=1; i<array.length; i++){
            if(array[i] > array[0]){
                count++;
            }
        }

        if(count == 0){
            System.out.println("\nIn array do not have elements greater than first element.");
        }else {
            System.out.println("\nCount: " + count);
        }
    }
}
