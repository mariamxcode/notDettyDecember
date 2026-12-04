let numbers = {1,2,3,4,5,6};

for index in range(len(numbers)):
    for revIndex in range(len(numbers)-1,0,-1){
        holder  = numbers[revIndex];
        numbers[revIndex] =numbers[index];
        numbers[index]=holder;

print(numbers)
