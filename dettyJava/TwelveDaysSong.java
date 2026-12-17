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
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
  case 2:
    theDay = "second";
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
  case 3:
    theDay = "third";
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
  case 4:
    theDay = "fourth";
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
  case 5:
    theDay = "fifth";
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
  case 6:
    theDay = "sixth";
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
  case 7:
    theDay = "seventh";
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
  case 8:
    theDay = "eighth";
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
  case 9:
    theDay = "ninth";
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
  case 10:
    theDay = "tenth";
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
  case 11:
    theDay = "eleventh";
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
  case 12:
    theDay = "twelfth";
    songOfTheDay = theDaysSong(day);
    System.out.println("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    break;
}
}else{
System.out.println(theDaysSong(day));
}
}

public static String theDaysSong(int day){
String[] thingSent = {"A partridge in a pear tree ","Two turtle doves ","Three French hens ","Four calling birds ","Five golden rings ","Six geese a-laying ","Seven swans a-swimming ","Eight maids a-milking ","Nine ladies dancing ","Ten lords a-leaping ","Eleven pipers piping ","Twelve drummers drumming "};

if(day >=0 && day<=thingSent.length){
String songOfTheDay ="";
for(int index = 0; index < day; index++){
songOfTheDay+=thingSent[index];
}
return songOfTheDay;
}
return "Do you have Christmas for the long";
}

}
