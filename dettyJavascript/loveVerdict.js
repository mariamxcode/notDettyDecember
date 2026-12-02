const loveVerdict = function (maleFlower,femaleFlower){
verdict = maleFlower%2==0 && femaleFlower%2==0 || maleFlower%2!=0 && femaleFlower%2!=0?"You are not in love":"You are in love";

return verdict;
}
console.log(loveVerdict(2,3))
