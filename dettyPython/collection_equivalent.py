def collection_equivalent(numbers):
    for index in range(len(numbers)):
        if(index % 2):
            numbers[index]=True 
        else:
            numbers[index]=False
    return numbers

print(collection_equivalent([1,2,3,4,5]))
