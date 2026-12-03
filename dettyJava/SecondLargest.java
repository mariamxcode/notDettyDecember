import java.util.Scanner;
public class SecondLargest{

public static void main(String ...args){
int [] numbers = {1,2,3,4,5};
System.out.println(secondLargest(numbers));
}
public static int secondLargest(int [] numbers){
int largest = numbers[0];
int second = 0;
for( int index = 0; index <numbers.length; index++){
if(numbers[index] > largest){
second = largest;
largest = numbers[index];
}else if(second > numbers[index] && numbers[index] != largest){
second=numbers[index];
}

}
return second;
}
}
