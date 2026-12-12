import random
import math
def shuffled_index(word):
	indexes_shuffled = ''
	indexes_gotten= list(range(len(word)))
	for index in range(len(indexes_gotten)) :
		generated_random = random.randrange(len(indexes_gotten))
		chosen=indexes_gotten.pop(generated_random)
		indexes_shuffled+=str(chosen)
	return indexes_shuffled

def shuffled_word_generation(indexes,word):
    generated_word=''
    for index in range(len(indexes)):
        generated_word+=word[int(indexes[index])]
    return generated_word

def list_outcome(word):
    checked_letters = "" 
    generated_outcome =[]
    outcomes = math.factorial(len(word))
    
    for letter  in word:
            if letter not in checked_letters:
                checked_letters+=letter
                count = 0
                for char in word:
                    if char == letter:
                        count+=1
                outcomes = outcomes // math.factorial(count)   
    counter = 0
    while counter != outcomes:
        indexes_shuffled = shuffled_index(word) 
        new_word = shuffled_word_generation(indexes_shuffled,word)
        if new_word in generated_outcome:
            continue
        else:
            generated_outcome.append(new_word)
            counter+=1
    return generated_outcome

    
word = input("Enter a word: ")
print(list_outcome(word))
