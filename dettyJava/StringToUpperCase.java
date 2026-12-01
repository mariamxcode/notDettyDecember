import java.util.Scanner;

public class StringToUpperCase{

public static void main(String ...args){
Scanner scanner = new Scanner(System.in);
System.out.print("Enter a word: ");
String word = scanner.nextLine();
System.out.println(toUpperCase(word));
}

public static String toUpperCase(String text){
String word = "";
for(int index = 0; index < text.length(); index++){
char character = text.charAt(index);
if((int)character >=97 && (int)character <=122){
int calculate = (int)character-32;
character=(char)calculate;
word+=character;
}else{
word+=character;
}
}
return word;
}
}


