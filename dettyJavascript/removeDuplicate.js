



const removeDuplicateIn = function(numbers){
let  uniqueNumber = new Array(1);
let digit = 0;
for(let index = 0; index < numbers.length; index++){ 
let found = 0;
for(let uniqueIndex = 0; uniqueIndex < digit; uniqueIndex++){
if(uniqueNumber[uniqueIndex]==numbers[index]){
found = 1;
break;
}
}
if(found==0){
if(digit == uniqueNumber.length){
let grow = new Array(uniqueNumber.length+1); 
for(let newIndex =0;newIndex < uniqueNumber.length; newIndex++){
grow[newIndex] = uniqueNumber[newIndex];
}
uniqueNumber= grow;
}
uniqueNumber[digit]=numbers[index];
digit++;
}
}
return uniqueNumber;
}

let numbers = [1,2,3,4,2,1];
console.log(removeDuplicateIn(numbers));
