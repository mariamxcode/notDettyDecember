

const  negativeCounter = function(numbers){
let counter = 0;
for(let index = 0; index <numbers.length; index++){
if(numbers[index] < 0){
counter++;
}
}
return counter;

}
const numbers = [1,-2,-3,-4,5];
console.log(negativeCounter(numbers));
