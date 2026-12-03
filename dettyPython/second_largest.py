def second_largest(numbers):
    largest = numbers[0]
    second = 0
    for index in numbers:
        if index > largest:
            second = largest
            largest = index
        elif second >index and index != largest:
            second=index
    return second
numbers = [1,2,3,4,5];
print(second_largest(numbers));












