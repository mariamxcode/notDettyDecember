import java.util.Scanner;
public class TwelveDaysSong{
public static void main(String... args){
Scanner scanner = new Scanner(System.in);
String theDay="";
String songOfTheDay="";
System.out.print("What day of Christmas is it:  ");
int day = scanner.nextInt();
if(day >=0  && day<=12){
switch(day){
  case 1:
    theDay = "first";
    songOfTheDay = theDaysSong(1);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
   
  case 2:
    theDay = "second";
    songOfTheDay = theDaysSong(2);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    
  case 3:
    theDay = "third";
    songOfTheDay = theDaysSong(3);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
  
  case 4:
    theDay = "fourth";
    songOfTheDay = theDaysSong(4);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
   
  case 5:
    theDay = "fifth";
    songOfTheDay = theDaysSong(5);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
   
  case 6:
    theDay = "sixth";
    songOfTheDay = theDaysSong(6);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
  
  case 7:
    theDay = "seventh";
    songOfTheDay = theDaysSong(7);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
   
  case 8:
    theDay = "eighth";
    songOfTheDay = theDaysSong(8);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    
  case 9:
    theDay = "ninth";
    songOfTheDay = theDaysSong(8);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
   
  case 10:
    theDay = "tenth";
    songOfTheDay = theDaysSong(9);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
   
  case 11:
    theDay = "eleventh";
    songOfTheDay = theDaysSong(11);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
   
  case 12:
    theDay = "twelfth";
    songOfTheDay = theDaysSong(12);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
   
}
}else{
System.out.println(theDaysSong(day));
}
}

public static String theDaysSong(int day){
String[] thingSent ={"A partridge in a pear tree\n","Two turtle doves\n","Three French hens\n","Four calling birds\n","Five golden rings\n","Six geese a-laying\n","Seven swans a-swimming\n","Eight maids a-milking\n","Nine ladies dancing\n","Ten lords a-leaping\n","Eleven pipers piping\n","Twelve drummers drumming\n"};
if(day >=0 && day<=thingSent.length){
String songOfTheDay ="";
for(int index = day-1; index >=0; index--){
songOfTheDay+=thingSent[index];
}
return songOfTheDay;
}
return "Do you have Christmas for this long";
}

}




