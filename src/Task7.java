public class Task7 {
    public static void main(String [] src){

        int [] array = {2, -5, 9, -8, 15, 12, -13, 10};
        int count = 0;

        // A loop that outputs array elements
        System.out.print("Original: ");
        for(int current : array){
            System.out.print(current + " ");
        }

        // An algorithm that counts the number of even elements for insertion into the second array as its size
        for(int i=0; i<array.length; i++){

            if(array[i] % 2 == 0){
                count++;
            }
        }

        int[] array_even = new int[count]; // A second array for even numbers
        int j = 0;

        // An algorithm that stores even elements into the second array
        for(int i=0; i<array.length; i++){

            if(array[i] % 2 == 0){

                while(j < array_even.length){
                    array_even[j] = array[i];
                    break;
                }
                j++;
            }
        }

        System.out.print("\nModified: ");
        for(int current : array_even){
            System.out.print(current + " ");
        }

    }
}
