
console.log(wordCounter("Maria is an Angel"));

function wordCounter(word){
let counter = 0;
let eachWord="";
for(let index = 0; index < word.length;index++){
 if(word.charAt(index) != ' '){;
 eachWord+=word.charAt(index);
 }
 else{
if(eachWord.length==5){
counter++;
}
eachWord = "";
 }
}
}

return counter;
}
}
