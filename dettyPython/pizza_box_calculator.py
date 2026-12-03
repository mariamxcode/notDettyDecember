import math
def box_calculator(number_of_people,pizza_type):
    box = 0 
    number_of_slice = 0
    if pizza_type=="Sapa Size":
        number_of_slice =4
       box = math.ceil(number_of_people/number_slice);
    elif pizza_type=="Small Money":
         number_of_slice =6
        box = math.ceil(number_of_people/number_slice);
    elif pizza_type=="Big boys":
         number_of_slice =8
        box = math.ceil(number_of_people/number_slice);
    elif pizza_type=="Odogwu":
      number_of_slice=12
        box = math.ceil(number_of_people/number_slice);
	
    return box;
number_of_people = int(input("Number of People: "))
pizza_type = input("Pizza Type: ")
print(box_calculator(number_of_people, pizza_type ))
