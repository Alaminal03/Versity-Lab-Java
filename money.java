import java.util.Scanner;

public class money {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        if(a<0&&a<168)
        {
            System.out.println("Invalid");
        }
       else if (a <= 40) {
            System.out.println(a * 200);
        } else {
            System.out.println((8000 + (a - 40) * 300));
        }

    }
}
