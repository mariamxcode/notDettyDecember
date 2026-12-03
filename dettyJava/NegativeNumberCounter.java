import java.util.Scanner;
public class NegativeNumberCounter{

public static void main(String ...args){
int [] numbers = {1,-2,-3,-4,5};
System.out.println(negativeCounter(numbers));
}
public static int negativeCounter(int [] numbers){
int counter = 0;
for( int index = 0; index <numbers.length; index++){
if(numbers[index] < 0){
counter++;
}
}
return counter;
}
}
