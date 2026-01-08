public class armstrong {
    public static void main(String[] args) {
        int n = 123;
        int x = n;
        int sum = 0;
        int y = 0;
        
        int temp = n;
        int count = 0;

        // First loop → count digits
        while(temp != 0){
            temp = temp / 10;
            count++;
        }

        // Second loop → Armstrong sum
        while(n != 0){
            y = n % 10;
            int mul = 1;
            for (int i = 1; i <= count; i++) {
                mul *= y;
            }
            sum += mul;
            n = n / 10;
        }

        if(sum == x){
            System.out.println("The number is armstrong");
        } else {
            System.out.println("The number is not armstrong");
        }
    }
}
