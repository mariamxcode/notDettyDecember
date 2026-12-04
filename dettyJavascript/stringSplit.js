

const split = function(word){
let counter = 0;
for(let index = 0; index < word.length; index++){
if(word.charAt(index) == ' '){
counter++;
}
}
let eachWord = "";
let count = 0;
let text = new Array (counter+1) ;
for(let index = 0; index < word.length;index++){
 if(word.charAt(index) != ' '){;
 }
 else{
if( count < text.length+1){
text[count]=eachWord;
eachWord = "";
count++;
 }
}
 eachWord+=word.charAt(index);
 text[counter]=eachWord;
}

return text;
}
console.log(split("Mariam is an Angel"));
