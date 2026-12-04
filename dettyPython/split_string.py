

def split(word):
    text = []
    each_word = ""
    for index in range(len(word)):
        if word[index] != ' ':
            each_word+=word[index];
        else:
            text.append(each_word);
            each_word = "" 
        #each_word = "" 
      #  each_word+=word[index];
    text.append(each_word)
    return text;
print(split("Mariam is an Angel"));
