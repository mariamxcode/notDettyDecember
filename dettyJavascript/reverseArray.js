let numbers = {1,2,3,4,5,6};

for(let index = 0; index < numbers.length;index++){
for(letrevIndex = numbers.length-1; revIndex >= 0;revIndex--){
let holder  = numbers[revIndex];
numbers[revIndex] =numbers[index];
numbers[index]=holder;
}
}
console.log(numbers);
}
}
