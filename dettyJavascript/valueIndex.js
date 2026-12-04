
let numbers = [1,2,4,5,6,7];
console.log(valueIndex(numbers,1));

function valueIndex(numbers,value){
let verdict = -1;
for(let index = 0; index < numbers.length; index++){
if(numbers[index]== value){
	verdict=index;
	break;
}
}
return verdict;
}
