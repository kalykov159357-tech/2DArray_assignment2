import java.util.Scanner;

public class Task3 {
    public static void main(String [] src){
        Scanner input = new Scanner(System.in);

        int[] array = new int[8];
        int count = 0;
        int min = -1, max = -1;
        boolean hasMin = false, hasMax = false;

        /* An algorithm that applies to enter the elements
           into array, and finds the numbers: 10 and 20,
           and stores indexes of 10 and 20 in min and max */
        System.out.println("Enter 8 integer numbers: ");
        for(int i=0; i<array.length; i++){
            array[i] = input.nextInt();
            if(array[i] == 10){
                min = i;
            }
            if(array[i] == 20){
                max = i;
            }
        }

        // An algorithm that compares the variables: min and max
        // If MIN == -1 OR MAX == -1, the algorithm outputs message
        // If MIN == index of 10 AND MAX == index of 20, the algorithm performs 'else'
        if(min == -1 || max == -1){
            System.out.println("In array do not have the number: 10 or 20");

        }else{

            // An algorithm that compares to index of MIN and index of MAX
            // If index of MIN == 2, index of MAX == 4, to the algorithm performs 'if'
            // If index of MIN == 4, index of MAX == 2, to the algorithm performs 'else'
            if(min < max){

                // A loop that counts the number of elements with MIN before MAX
                for (int i = min; i <= max; i++) {
                    count++;
                }

            }else{
                // A loop that counts the number of elements with MAX before MIN
                for (int i = max; i <= min; i++) {
                    count++;
                }
            }
        }
        System.out.println("Count: " + count);
    }
}
