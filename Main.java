import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        String binaryNum = "";
        Scanner scan = new Scanner(System.in);
        System.out.print("\nEnter a number: ");
        int num = scan.nextInt();
        while(num > 0){
            if (num % 2 != 0) {
                binaryNum = "1" + binaryNum;
            }
            else{
                binaryNum = "0" + binaryNum;
            }
            num = num / 2;
        }
        System.out.println("Binary representation: " + binaryNum + "\n");
    }
}