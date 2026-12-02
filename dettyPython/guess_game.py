import random
rand = random.random()
correctGuess=random.randInt(1,100);
attempt = 1;
number = 0;
print(correctGuess);
while(number != correctGuess):
	number = input("Enter a number");
	if(number == correctGuess):
		break
	if(number < correctGuess):
		print("Lower ! Try Again");
		attempt+=1
	elif(number > correctGuess){
		print("Higher ! Try Again");
		attempt+=1
    else:
        hjhjprint("Invalid Input");
print(f"You won :) after   Attempts");
