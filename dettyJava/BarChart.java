import java.util.Scanner;

public class BarChart{

public static void main(String ...args){
Scanner scanner = new Scanner(System.in);
int number = 0;
int count = 0;
int [] digits = new int [1];
int [] numbers;
while(number != 22){
System.out.print("Enter a number: ");
number = scanner.nextInt();
if(number > 0 && number <= 15){
digits=new int [digits.length+1];
numbers = new int[digits.length] ;
digits[count]=number;
numbers[count] = digits[count];
count++;
}
}

System.out.printf("%s %15s %n","Number(1-15) ","Star");
for(int digit : numbers){
System.out.printf("%4d %20s",digit,"");
for(int star = 0; star < digit; star++){
System.out.print("* ");
}
System.out.println();
}
}

}
