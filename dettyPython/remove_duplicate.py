



def remove_duplicate_in( (numbers):
	unique_number = new Array(1);
	digit = 0;
	for index in range(len(numbers)):
		found = 0;
		for unique_index in range(len(unique_number))
		    if(unique_number[unique_index]==numbers[index]):
		        found = 1
		        break;
		
		if(found==0):
		    if(digit == unique_number.length):
		        let grow = new Array(unique_number.length+1); 
		        for(let newIndex =0;newIndex < unique_number.length; newIndex++)
		        grow[newIndex] = unique_number[newIndex]
		    unique_number= grow;
		
		unique_number[digit]=numbers[index];
		digit+=1
	
	return unique_number;
	}

numbers = [1,2,3,4,2,1];
print(remove_duplicate_in(numbers));
