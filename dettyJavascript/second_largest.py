def second_largest(numbers):
	largest = numbers[0]
	second = 0
	for index in numbers:
	if numbers[index] > largest:
		second = largest
		largest = numbers[index]
	elif second > numbers[index] and numbers[index] != largest:
		second=numbers[index];
	return second;
numbers = [1,2,3,4,5];
print(secondLargest(numbers));












