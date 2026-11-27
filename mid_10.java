
public class mid_10 {
    public static void main(String[] args)
    {
        int sum = 0;

        for(int i=12;i<=30;i+=3)
        {
            if ( i % 2 == 0) {
                sum += i;
            } else {
                sum = sum - i;
            }
        }
        System.out.println(sum);

    }
    
}
