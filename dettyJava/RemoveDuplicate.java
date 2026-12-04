import java.util.Scanner;
import java.util.Arrays;
public class RemoveDuplicate{

public static void main(String ...args){
int [] numbers = {1,2,3,2,1};
System.out.print(Arrays.toString(removeDuplicateIn(numbers)));
}


public  static int [] removeDuplicateIn(int [] numbers){
int [] uniqueNumber = new int[1];
int digit = 0;
for(int index = 0; index < numbers.length; index++){ 
int found = 0;
for(int uniqueIndex = 0; uniqueIndex < digit; uniqueIndex++){
if(uniqueNumber[uniqueIndex]==numbers[index]){
found = 1;
break;
}
}
if(found==0){
if(digit == uniqueNumber.length){
int [] grow = new int[uniqueNumber.length+1]; 
for(int newIndex =0;newIndex < uniqueNumber.length; newIndex++){
grow[newIndex] = uniqueNumber[newIndex];
}
uniqueNumber= grow;
}
uniqueNumber[digit]=numbers[index];
digit++;
}
}
return uniqueNumber;
}
}

