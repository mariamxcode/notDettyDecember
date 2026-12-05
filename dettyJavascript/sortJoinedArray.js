
let firstArray = [1,2,3,4,8,9];
let sortedFirstArray = sort(firstArray);
let secondArray = [1,27,13,44,82,91];
let sortedSecondArray = sort(secondArray);
let joinedArray= new  Array(firstArray.length + secondArray.length);

for(let index = 0; index < firstArray.length; index++){
joinedArray[index] = sortedFirstArray[index];
}

for(let  index =0 ; index < secondArray.length; index++){
joinedArray[firstArray.length+index] = sortedSecondArray[index];
}

let sortedJoinedArray = sort(joinedArray);

console.log(sortedJoinedArray);

function sort(numbers){

for(let index = 0; index < numbers.length - 1; index++){
for(let checkingIndex = 0; checkingIndex < numbers.length - 1 - index; checkingIndex++){
if (numbers[checkingIndex] > numbers[checkingIndex + 1]){				
numbers[checkingIndex] = numbers[checkingIndex] + numbers[checkingIndex + 1];				numbers[checkingIndex + 1] = numbers[checkingIndex] - numbers[checkingIndex + 1];					numbers[checkingIndex] = numbers[checkingIndex] - numbers[checkingIndex + 1];
					
	}

}
}
return numbers;
}
