import java.util.Scanner;
public class Practice {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = s.nextInt();
        if (a<=1 || a%2==0){
            System.out.println("Its a non Prime number");
        }else{
            System.out.println("Its a Prime Number");
        }
    }
}

