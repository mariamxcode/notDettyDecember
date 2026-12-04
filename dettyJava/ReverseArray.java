import java.util.Arrays;
public class ReverseArray{

public static void main(String ...args){
int [] numbers = {1,2,3,4,5,6};

for(int index = 0; index < numbers.length;index++){
for(int revIndex = numbers.length-1; revIndex >= 0;revIndex--){
int holder  = numbers[revIndex];
numbers[revIndex] =numbers[index];
numbers[index]=holder;
}
}
System.out.print(Arrays.toString(numbers));
}
}
