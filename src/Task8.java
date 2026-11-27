public class Task8 {
    public static void main(String [] src){

        int[] temperature = {25, 19, 10, 3, 4, 9, 9};
        int sum = 0, count = 0;
        double average;

        // An algorithm that outputs array elements and counts the sum of every elements
        System.out.print("Temperature: ");
        for(int current : temperature){
            System.out.print(current + " ");
            sum += current;
        }

        average = (double)sum / temperature.length;

        // An algorithm that counts the number of elements that above the average
        for(int current : temperature){
            if(average < current){
                count++;
            }
        }

        System.out.println("\nAverage: " + average);
        System.out.println("Above: " + count);
    }
}
