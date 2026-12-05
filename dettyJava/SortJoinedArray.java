import java.util.Arrays;
public class SortJoinedArray{
public static void main(String[]args){
int [] firstArray = {1,2,3,4,8,9};
int[] sortedFirstArray = sort(firstArray);
int [] secondArray = {1,27,13,44,82,91};
int[] sortedSecondArray = sort(secondArray);
int [] joinedArray= new int [firstArray.length + secondArray.length];

for(int index = 0; index < firstArray.length; index++){
joinedArray[index] = sortedFirstArray[index];
System.out.println(joinedArray[index]);
}
System.out.println(joinedArray[0]);
for(int index =0 ; index < secondArray.length; index++){
joinedArray[firstArray.length+index] = sortedSecondArray[index];
System.out.println(joinedArray[index]);
}

int[] sortedJoinedArray = sort(joinedArray);

System.out.println(Arrays.toString(sortedJoinedArray));
}
public static int[]sort(int [] numbers){

for(int index = 0; index < numbers.length - 1; index++){
for(int checkingIndex = 0; checkingIndex < numbers.length - 1 - index; checkingIndex++){
if (numbers[checkingIndex] > numbers[checkingIndex + 1]){				
numbers[checkingIndex] = numbers[checkingIndex] + numbers[checkingIndex + 1];				numbers[checkingIndex + 1] = numbers[checkingIndex] - numbers[checkingIndex + 1];					numbers[checkingIndex] = numbers[checkingIndex] - numbers[checkingIndex + 1];
					
	}

}
}
return numbers;
}
}
