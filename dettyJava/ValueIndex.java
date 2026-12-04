import java.util.Arrays;
public class ValueIndex{

public static void main(String ...args){
int [] numbers = {1,2,4,5,6,7};
System.out.println(valueIndex(numbers,1));
}
public static int valueIndex(int [] numbers,int value){
int verdict = -1;
for(int index = 0; index < numbers.length; index++){
if(numbers[index]== value){
	verdict=index;
	break;
}
}
return verdict;
}
}

