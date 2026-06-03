import java.util.Scanner;
class ArrayDemo
{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        int n, sum = 0;
        System.out.println("Enter size of array");
        n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter elements");
        for(int i =0; i<n; i++) {
            arr[i]=sc.nextInt();
            sum = sum + arr[i];
        }
        System.out.println("sum ="+sum);
        System.out.println("Average="+(sum/n));
        sc.close();
    }
}
