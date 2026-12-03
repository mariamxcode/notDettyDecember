def love_verdict (male_flower,female_flower):
	if male_flower%2==0 and female_flower%2==0 or male_flower%2!=0 and female_flower%2!=0:
		return "You are not in love"
	return "You are in love";
print(love_verdict(2,3))
