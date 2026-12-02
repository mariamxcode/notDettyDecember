def loveVerdict (maleFlower,femaleFlower):
	if maleFlower%2==0 and femaleFlower%2==0 or maleFlower%2!=0 and femaleFlower%2!=0:
		return "You are not in love"
	return "You are in love";
print(loveVerdict(2,3))
