


def word_counter(word):
counter = 0;
eachWord="";
for index in range(len(word)):
	 if(word[index] != ' '):
	 	eachWord+=word[index];
	 else:
		if(eachWord.length==5):
			counter+=1
		eachWord = ""
	 

return counter;
}
}

print(wordCounter("Maria is an Angel"))
