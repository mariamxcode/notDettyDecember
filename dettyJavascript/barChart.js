const prompt = require('prompt-sync')();
let number = 0;
let count = 0;
let numbers = [];
while(number != 22){
number = prompt("Enter a number: ");
if(number > 0 && number <= 15){
numbers.push(number);
count++;
}
}
console.log(`Number(1-15)     Star`);

for(let index = 0 ; index < numbers.length; index++){
let total = ""
for(let star = 0; star < numbers[index]; star++){
total+="* "
}
console.log(numbers[index]+" :    "+total);
}
