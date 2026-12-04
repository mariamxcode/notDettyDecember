
def value_index(numbers,value):
	verdict = -1;
	for index in range(len(numbers)):
	    if(numbers[index]== value):
		    verdict=index
		    break
	
	return verdict
	
numbers = [1,2,4,5,6,7];
print(value_index(numbers,11));
