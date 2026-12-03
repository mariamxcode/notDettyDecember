import random
rand = random.random()
correct_guess=random.randInt(1,100);
attempt = 1;
number = 0;
print(correct_guess);
while(number != correct_guess):
	number = input("Enter a number");
	if(number == correct_guess):
		break
	if(number < correct_guess):
		print("Lower ! Try Again");
		attempt+=1
	elif(number > correct_guess){
		print("Higher ! Try Again");
		attempt+=1
    else:
        print("Invalid Input");
print(f"You won :) after   Attempts");
