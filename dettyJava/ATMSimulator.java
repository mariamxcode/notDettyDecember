import java.util.Scanner;
public class ATMSimulator{

public static void main(String ...args){
Scanner scanner = new Scanner(System.in);
int number = 0;
int balance = 1000;

while(number != -1){
String atmMenu="""
		Welcome to OUR Bank
		1.Deposit
		2.Withdraw
		3.Check Balance
		-1. Exit
		Choose an Option: 
""";
System.out.print(atmMenu);
number = scanner.nextInt();
switch(number){
case 1:
  System.out.print("Enter Amount: ");
  int depositAmount = scanner.nextInt();
  if(depositAmount  <= 99){
  System.out.println("This Amount is too small to be Deposited");
  }else{
    balance +=depositAmount;
    System.out.println(depositAmount+" Successfully added");
    System.out.println("Total Balance: "+balance);
  }
  break;
case 2:
  System.out.print("Enter Amount: ");
  int withdrawAmount = scanner.nextInt();
  if(withdrawAmount  > balance){
  System.out.println("Insufficient Fund");
  }else{
    balance -=withdrawAmount;
    System.out.println(withdrawAmount+" Successfully withdrawed");
    System.out.println("Total Balance: "+balance);
  }
  break;
case 3:
    System.out.println("Total Balance: "+balance);
  break;
case -1:
  break;
}
}
}
}
