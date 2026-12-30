import java.util.Scanner;
import java.util.Arrays;
public class SevenSegment{
public static void main(String... args){
Scanner scanner = new Scanner(System.in);
System.out.print("Enter an 8-bit binary: ");
String binaryInput = scanner.nextLine();
while(binaryInput.length() != 8){
System.out.print("Enter an 8-bit binary: ");
binaryInput = scanner.nextLine();
}
char  [] charArray = convertInput(binaryInput);
char [][] convertedArray = correspondanceToLetter(charArray);
formatedDisplay(convertedArray);
}
public static  char [] convertInput(String userInput){
char [] userInputArray = userInput.toCharArray();

return userInputArray;
}
public static char [][] correspondanceToLetter( char [] convertedInput){
char number[][] = {
{'a','a','a','a'},
{'f',' ',' ','b'},
{'g','g','g','g'},
{'e',' ',' ','c'},
{'d','d','d','d'}
};
if(convertedInput[0]=='0'){
for(char index :number[0])index=' ';
}
if(convertedInput[1]=='0') number[1][3]=' ';
if(convertedInput[2]=='0') number[3][3]=' ';
if(convertedInput[3]=='0'){
for(char index :number[4])index=' ';
}
if(convertedInput[4]=='0') number[3][1]=' ';
if(convertedInput[5]=='0')number[1][1]=' ';
if(convertedInput[6]=='0'){
for(char index :number[2])index=' ';
}
for(int  index = 0; index < number.length; index++){
for(int convertToStar = 0 ; convertToStar < number[index].length; convertToStar++){
if(number[index][convertToStar] != ' '){
number[index][convertToStar]='#';
}
}
}
return number;
}
public static void formatedDisplay( char [][] convertedLetters){
for(int  index = 0; index < convertedLetters.length; index++){
for(int star = 0 ; star < convertedLetters[index].length; star++){
System.out.print(convertedLetters[index][star]);
}
System.out.println();
}
}
}

