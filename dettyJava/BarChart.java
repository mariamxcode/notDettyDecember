import java.util.Scanner;

public class BarChart{

public static void main(String ...args){
Scanner scanner = new Scanner(System.in);
int number = 0;
int count = 0;
int [] numbers = new int [120];
while(number != 22){
System.out.print("Enter a number: ");
number = scanner.nextInt();
if(number > 0 && number <= 15){
numbers[count]=number;
count++;
}
}
System.out.println();
for(int digit : numbers){
if(digit==0){
continue;
}else{
System.out.print(digit+":");
for(int star = 0; star < digit; star++){
System.out.print("*");
}
System.out.println();
}
}

}

}
