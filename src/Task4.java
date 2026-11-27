public class Task4 {
    public static void main(String [] src){

        int[] array = {2, -2, 4, 0, 14, -7, -7};
        int min = array[0];
        int minIndex = -1;

        // A loop that outputs array elements
        System.out.print("Array: ");
        for(int current : array){
            System.out.print(current + " ");
        }

        // An algorithm that finds min element of the array
        for(int i=0; i<array.length; i++){
            if(min > array[i]){
                min = array[i];
            }
        }

        // An algorithm that finds firstly min element and store its index in variable - 'minIndex'
        for(int j=0; j<array.length; j++){
            if(min == array[j]){
                minIndex = j;
                break;
            }
        }

        System.out.println("\nMin: " + min);
        System.out.println("Index: " + minIndex);

    }
}
