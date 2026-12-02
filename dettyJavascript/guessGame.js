const prompt = require('prompt-sync')();

let correctGuess=Math.floor(Math.random()*100);
let attempt = 1;
let number = 0;
console.log(correctGuess);
while(number != correctGuess){
number = prompt("Enter a number");
if(number == correctGuess){break;}
if(number < correctGuess){
console.log("Lower ! Try Again");
attempt++;
}else if(number > correctGuess){
console.log("Higher ! Try Again");
attempt++;
}else{
console.log("Invalid Input");
}
}
console.log(`You won :) after ${attempt} Attempts`);
