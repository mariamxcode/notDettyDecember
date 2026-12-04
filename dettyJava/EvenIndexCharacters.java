
public class EvenIndexCharacters{

public static void main(String ...args){
String word = "Mariam is an Angel";

for(int index = 0; index < word.length(); index++){
if(index %2 == 0){
System.out.print(word.charAt(index));
}
}
System.out.println();
}
}

