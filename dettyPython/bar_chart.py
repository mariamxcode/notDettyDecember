number = 0;
count = 0;
numbers = [];
while(number != 22):
	number = int(input("Enter a number: "))
	if(number > 0 and number <= 15):
		numbers.append(number);
		count+=1
	
print("Number(1-15)     Star");

for index in range(len(numbers)):
	total = ""
	for _ in range(numbers[index]):
		total+="* "

	print(numbers[index]," :    ",total);
	
