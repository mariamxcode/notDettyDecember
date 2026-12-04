import java.util.Scanner;
public class WordCounter{

public static void main(String ...args){
System.out.println(wordCounter("Maria is an Angel"));
}

public static int wordCounter(String word){
int counter = 0;
String eachWord="";
for(int index = 0; index < word.length();index++){
 if(word.charAt(index) != ' '){;
 eachWord+=word.charAt(index);
 }
 else{
if(eachWord.length()==5){
counter++;
}
eachWord = "";
 }
}
}

return counter;
}
}
