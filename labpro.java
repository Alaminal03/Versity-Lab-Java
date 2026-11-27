import java.util.Scanner;

public class labpro {
    public static void main(String[] args)
    {
        
        int count = 2,i=12;

        while (i <= 47)
        {
           
            int temp = 0;
            if(count%2 !=0)
            {
                temp = i * (-1);
                System.out.print(temp + " ");
            }
            else {
                temp = i;
                System.out.print(temp + " ");
            }
            i += 7;
            count++;

        }



        //System.out.println(n);

        
        

    }
}
