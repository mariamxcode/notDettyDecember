const prompt = require('prompt-sync')();
let word = prompt("Enter a word: ");

const toUpperCase=function (text){
let word = "";
for(let index = 0; index < text.length; index++){
let character = text.charCodeAt(index);
if( character>=97 && character<=122){
let calculate = Math.floor(character-32);
word+=String.fromCharCode(calculate)
}else{
word+=String.fromCharCode(character)
}
}
return word;

}

console.log(toUpperCase(word));
