const prompt = require('prompt-sync')();
let theDay="";
let songOfTheDay="";
let day = Number(prompt("What day of Christmas is it:  "));
if(day >=0  && day<=12){
switch(day){
  case 1:
    theDay = "first";
    songOfTheDay = theDaysSong(1);
    console.log("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    
  case 2:
    theDay = "second";
    songOfTheDay = theDaysSong(2);
    console.log("On the "+theDay+" my true love sent to me: \n"+songOfTheDay);
    
  case 3:
    theDay = "third";
    songOfTheDay = theDaysSong(3);
    console.log("On the "+theDay+" day my true love sent to me: \n"+songOfTheDay);
    
  case 4:
    theDay = "fourth";
    songOfTheDay = theDaysSong(4);
    console.log("On the "+theDay+" day my true love sent to me: \n"+songOfTheDay);
    
  case 5:
    theDay = "fifth";
    songOfTheDay = theDaysSong(5);
    console.log("On the "+theDay+" day my true love sent to me: \n"+songOfTheDay);
    
  case 6:
    theDay = "sixth";
    songOfTheDay = theDaysSong(6);
    console.log("On the "+theDay+" day my true love sent to me: \n"+songOfTheDay);
    
  case 7:
    theDay = "seventh";
    songOfTheDay = theDaysSong(7);
    console.log("On the "+theDay+" day my true love sent to me: \n"+songOfTheDay);
    
  case 8:
    theDay = "eighth";
    songOfTheDay = theDaysSong(8);
    console.log("On the "+theDay+" day my true love sent to me: \n"+songOfTheDay);
    
  case 9:
    theDay = "ninth";
    songOfTheDay = theDaysSong(9);
    console.log("On the "+theDay+" day my true love sent to me: \n"+songOfTheDay);
    
  case 10:
    theDay = "tenth";
    songOfTheDay = theDaysSong(10);
    console.log("On the "+theDay+" day my true love sent to me: \n"+songOfTheDay);
    
  case 11:
    theDay = "eleventh";
    songOfTheDay = theDaysSong(11);
    console.log("On the "+theDay+" day my true love sent to me: \n"+songOfTheDay);
    
  case 12:
    theDay = "twelfth";
    songOfTheDay = theDaysSong(12);
    console.log("On the "+theDay+" day my true love sent to me: \n"+songOfTheDay);
    
}
}else{
console.log(theDaysSong(day));
}


function theDaysSong(day){
let thingSent = ["A partridge in a pear tree\n","Two turtle doves\n","Three French hens\n","Four calling birds\n","Five golden rings\n","Six geese a-laying\n","Seven swans a-swimming\n","Eight maids a-milking\n","Nine ladies dancing\n","Ten lords a-leaping\n","Eleven pipers piping\n","Twelve drummers drumming\n"];

if(day >=0 && day<=thingSent.length){
let songOfTheDay ="";
for(let  index = day-1; index >=0; index--){
songOfTheDay+=thingSent[index];
}
return songOfTheDay;
}
return "Do you have Christmas for the long";
}

