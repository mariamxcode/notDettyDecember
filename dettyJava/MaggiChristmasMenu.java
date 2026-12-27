import java.util.Scanner;
public class MaggiChristmasMenu{
public static void main(String... args){
Scanner scanner = new Scanner(System.in);
System.out.print("What day of Christmas is it:  ");
int day = scanner.nextInt();
String[]  christmasMenu = returnMenuList();

while(day != 0){
String dayInWord = giveDayInWord(day,christmasMenu);
System.out.printf("On the day %s of Christmas, my MAGGI gave to me:%n",dayInWord);
System.out.println(theDaysSong(christmasMenu,day));
day --;
}
}
public static String [] returnMenuList(){
String[]  christmasMenu={"Fufu with egusi\n","Two gizdodo\n","Three party jollof\n","Four peppered turkey\n","Five meat pies\n","Six plates of fried rice\n","Seven portions of moi moi\n","Eight pieces of suya\n","Nine pieces of akara\n","Ten puff-puffs\n","Eleven portions of Ofada rice\n","Twelve pieces of grilled chicken\n"};
return christmasMenu;
}
public static String theDaysSong(String [] christmasMenu ,int day){

if(day >=0 && day<=christmasMenu.length){
String songOfTheDay ="";
for(int index = day-1; index >=0; index--){
if(day != 1){

songOfTheDay+=index!=0?christmasMenu[index]:"And"+christmasMenu[index];

}else{
songOfTheDay=christmasMenu[index];
}
}
return songOfTheDay;
}
return "Do you do Christmas for this long";
}

public static String giveDayInWord(int day, String [] christmasMenu){
String dayInWord= "";
String christmasDay = christmasMenu[day-1];
for(int index =0; index <= christmasDay.length(); index++){
char currentWordIndex = christmasDay.charAt(index);
if(currentWordIndex == ' '){
break;
}
dayInWord+=currentWordIndex;
}
if(dayInWord.equals("Fufu"))return "first";
else if(dayInWord.equalsIgnoreCase("Two"))return "second";
else if(dayInWord.equalsIgnoreCase("Three"))return "third";
else if(dayInWord.equalsIgnoreCase("Four"))return "fourth";
else if(dayInWord.equalsIgnoreCase("Five"))return "fifth";
else if(dayInWord.equalsIgnoreCase("Six"))return "sixth";
else if(dayInWord.equalsIgnoreCase("Seven"))return "seventh";
else if(dayInWord.equalsIgnoreCase("Eight"))return "eigth";
else if(dayInWord.equalsIgnoreCase("Nine"))return "nineth";
else if(dayInWord.equalsIgnoreCase("Ten"))return "tenth";
else if(dayInWord.equalsIgnoreCase("Eleven"))return "eleventh";
else if(dayInWord.equalsIgnoreCase("Twelve"))return "twelveth";
else return "Do you do Christmas for this long";

}

}

