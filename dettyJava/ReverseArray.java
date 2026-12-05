import java.util.Arrays;
public class ReverseArray{

public static void main(String ...args){
int [] numbers = {1,2,3,4,5,6};

for(int index = 0; index < numbers.length;index++){
int holder  =0;
for(int revIndex = numbers.length-1-index; revIndex >= 0;){
holder  = numbers[revIndex];
numbers[revIndex] =numbers[index];
numbers[index] = holder;
break;
}
}
System.out.print(Arrays.toString(numbers));
}
}
