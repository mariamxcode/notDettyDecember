let fibonacci = new Array(100)
fibonacci[0]=0;
fibonacci[1] = 1;
for(int number = 2; number < 100 ; number++){
fibonacci[number] = fibonacci[number-1] + fibonacci[number-2];
}
console.log(fibonacci);
