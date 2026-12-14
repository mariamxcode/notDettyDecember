import java.util.Scanner;
public class TimerTeller{

public static  void main(String... args){
Scanner scanner = new Scanner(System.in);
System.out.print("Enter the time: ");
String time = scanner.nextLine();
String hour = "";
String minutes = "";
for(int index = 0; index < time.length(); index++){

}
minutes+=time.charAt(index) ;
}
System.out.println(hour);
System.out.print(minutes);
}

}
