import java.util.Scanner;
public class mid_2 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int sum = 0;

        for(int i=1;i<=n;i++)
        {
            if (i % 2 == 0) {
                sum += i * i * (-1);
            } else {
                sum += i * i;
            }
        }
        
        System.out.println("The Output = " + sum);
    }
}
