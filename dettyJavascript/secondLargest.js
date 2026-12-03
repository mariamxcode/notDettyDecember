

const  secondLargest = function(numbers){
let largest = numbers[0];
let second = 0;
for( let index = 0; index <numbers.length; index++){
if(numbers[index] > largest){
second = largest;
largest = numbers[index];
}else if(second > numbers[index] && numbers[index] != largest){
second=numbers[index];
}

}
return second;

}
const numbers = [1,2,3,4,5];
console.log(secondLargest(numbers));












