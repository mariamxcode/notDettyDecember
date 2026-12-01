def to_uppercase(text):
    word = ""
    for letter in text:
        if ord(letter) in range(97,123):
            letter = chr(ord(letter)-32)
            word+=letter
        else:
            word+=letter
    return word
    
print(to_uppercase("Mariam"))
