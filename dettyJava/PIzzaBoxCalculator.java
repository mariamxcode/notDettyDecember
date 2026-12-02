import java.util.Scanner;
public class PIzzaBoxCalculator{

public static void main(String ...args){
Scanner scanner = new Scanner(System.in);
System.out.print("Number of People: ");
int numberOfPeople = scanner.nextInt();
scanner.nextLine();
System.out.print("Pizza Type: ");
String pizzaType = scanner.nextLine();

System.out.println(boxCalculator(numberOfPeople, pizzaType));
}

public static int boxCalculator(int numberOfPeople, String pizzaType){
int box =0 ;
int numberOfSlice =0;
if(pizzaType.equalsIgnoreCase(" Sapa Size")){
	 numberOfSlice =4;
	 box = (int)Math.ceil(numberOfPeople/(double)numberOfSlice);
}else if(pizzaType.equalsIgnoreCase("Small Money")){
	 numberOfSlice =6;
	 box =(int)Math.ceil(numberOfPeople/(double)numberOfSlice);
}else if(pizzaType.equalsIgnoreCase("Big boys")){
   	numberOfSlice =8;
   box = (int)Math.ceil(numberOfPeople/(double)numberOfSlice);
}else if(pizzaType.equalsIgnoreCase("Odogwu")){
   	numberOfSlice =12;
   box = (int) Math.ceil(numberOfPeople/(double)numberOfSlice);
}
return box;
}

}

