import java.util.Scanner;
import java.util.Arrays;
public class StringSplit{

public static void main(String ...args){
System.out.println(Arrays.toString(split("Mariam is an Angel")));
}

public static String [] split(String word){
int counter = 0;
for(int index = 0; index < word.length(); index++){
if(word.charAt(index) == ' '){
counter++;
}
}
String eachWord = "";
int count = 0;
String [] text = new String [counter+1] ;
for(int index = 0; index < word.length();index++){
 if(word.charAt(index) != ' '){;
 }
 else{
if( count < text.length+1){
text[count]=eachWord;
eachWord = "";
count++;
 }
}
 eachWord+=word.charAt(index);
 text[counter]=eachWord;
}

return text;
}
}
