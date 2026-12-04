fibonacci= []
fibonacci[0]=0;
fibonacci[1] = 1;
for number in range(100){
fibonacci[number] = fibonacci[number-1] + fibonacci[number-2];
}
console.log(fibonacci);
