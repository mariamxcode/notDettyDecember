def each_collection_length(words):
    word_len=[]
    for text in words:
        word_len.append(len(text))
    return word_len

print(each_collection_length(["Apple","Banana","Cherry","Pear"]))
