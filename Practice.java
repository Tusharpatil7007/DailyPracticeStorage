@FunctionalInterface
interface Square{
    int getSquare(int n); //abstract method 
}
public class Practice {
    public static void main(String x[]){
        // int result = ((Square)(int n) -> n*n).getSquare(10);
        System.out.println("Square is : "+((Square)(int n) -> n*n).getSquare(10));
    }
}