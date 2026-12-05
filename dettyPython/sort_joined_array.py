def sort(numbers):

    for index in range(len(numbers)-1):
        for checkingIndex in range(len(numbers)- 1 - index):
            if numbers[checkingIndex] > numbers[checkingIndex + 1]:		
                numbers[checkingIndex] = numbers[checkingIndex] + numbers[checkingIndex + 1]
                numbers[checkingIndex + 1] = numbers[checkingIndex] - numbers[checkingIndex + 1]				
                numbers[checkingIndex] = numbers[checkingIndex] - numbers[checkingIndex + 1]
    return numbers
first_array = [1,2,3,4,8,9];
sorted_first_array = sort(first_array)
second_array = [1,27,13,44,82,91]
sorted_second_array = sort(second_array)
joined_array=[]
for index in range(len(first_array)):
	joined_array.append(sorted_first_array[index])

for index in range(len(second_array)):
	joined_array.append(sorted_second_array[index])
sorted_joined_array = sort(joined_array)

print(sorted_joined_array)
