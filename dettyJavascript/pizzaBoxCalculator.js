const prompt = require('prompt-sync')();
const boxCalculator = function (numberOfPeople,pizzaType){
let box =0 
let numberOfSlice =0
if(pizzaType=="Sapa Size"){
	 numberOfSlice =4
	 box = Math.ceil(numberOfPeople/numberOfSlice);
}else if(pizzaType=="Small Money"){
	 numberOfSlice =6
	 box =Math.ceil(numberOfPeople/numberOfSlice);
}else if(pizzaType=="Big boys"){
   	numberOfSlice =8
   box = Math.ceil(numberOfPeople/numberOfSlice);
}else if(pizzaType=="Odogwu"){
   	numberOfSlice =12
   box = Math.ceil(numberOfPeople/numberOfSlice);
}
return box;
}

let numberOfPeople = Number(prompt("Number of People: "))
let pizzaType = prompt("Pizza Type: ")
console.log(boxCalculator(numberOfPeople, pizzaType ))
