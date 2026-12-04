import java.util.Arrays;
public class FibonaccunacciNumber{

public static void main(String ...args){
int [] fibonaccu = new int [100];
fibonaccu[0]=0;
fibonaccu[1] = 1;
for(int number = 2; number < 100 ; number++){
fibonaccu[number] = fibonaccu[number-1] + fibonaccu[number-2];
}
System.out.print(Arrays.toString(fibonaccu));
}
}
