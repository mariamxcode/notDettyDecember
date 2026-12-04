import java.util.Arrays;
public class FibonacciNumber{

public static void main(String ...args){
int [] fibonacci = new int [100];
fibonacci[0]=0;
fibonacci[1] = 1;
for(int number = 2; number < 100 ; number++){
fibonacci[number] = fibonacci[number-1] + fibonacci[number-2];
}
System.out.print(Arrays.toString(fibonacci));
}
}
