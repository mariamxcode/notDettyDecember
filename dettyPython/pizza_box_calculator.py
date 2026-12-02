import math
def box_calculator(numberOfPeople,pizzaType):
    box = 0 
    numberOfSlice = 0
    if pizzaType=="Sapa Size":
        numberOfSlice =4
        box = math.ceil(numberOfPeople/numberOfSlice);
    elif pizzaType=="Small Money":
        numberOfSlice =6
        box =math.ceil(numberOfPeople/numberOfSlice);
    elif pizzaType=="Big boys":
        numberOfSlice =8
        box = math.ceil(numberOfPeople/numberOfSlice);
    elif pizzaType=="Odogwu":
        numberOfSlice =12
        box = math.ceil(numberOfPeople/numberOfSlice);
	
    return box;
numberOfPeople = int(input("Number of People: "))
pizzaType = input("Pizza Type: ")
print(box_calculator(numberOfPeople, pizzaType ))
