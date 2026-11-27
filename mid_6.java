import java.util.Scanner;
public class mid_6 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int val = 0;

        for(int i=2;i<=n/2;i++)
        {
            if (n % i == 0) {
                val = 1;
            }
        }
        
        if(val==1)
        {
            System.out.println("Not prime Number");
        }
        else
        {
            System.out.println("prime number");
        }
    }
}
