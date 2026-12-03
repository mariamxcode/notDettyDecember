

def negative_counter(numbers):
    counter = 0
    for index in numbers:
	    if index < 0:
	        counter+=1
    return counter
numbers = [1,-2,-3,-4,5];
print(negative_counter(numbers));
