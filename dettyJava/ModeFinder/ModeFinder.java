public class ModeFinder{

public static int mode(int [] numbers){
int mode= 0;
int counter = 0;
for(int number : numbers){
int digit = 0;
for(int index = 0; index < numbers.length; index++){
if(number == numbers[index]){
digit++;
}
}
if(digit > counter){
counter= digit;
mode = number;
}
}
mode;
}
