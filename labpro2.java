import java.util.Scanner;

public class labpro2 {
    public static void main(String[] args) {

        int sum = 0;
        int max = 0;
        float avg = 0;

        int i = 1;
        int count = 0;
        while (i <= 10) {
            Scanner sc = new Scanner(System.in);
            int x = sc.nextInt();

            if (x % 2 != 0 && x > 0) {
                sum += x;
                count++;
            }
            if (x >= max) {
                max = x;
            }

            i++;

        }

        if (sum == 0) {
            System.out.println("No odd positive int number");
        }

        avg = (float) sum / count;

        System.out.println("Sum = " + sum);
        System.out.println("Maximum = " + max);
        System.out.println("Average = "  + avg);

    }
    

}