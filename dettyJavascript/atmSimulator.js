const prompt = require('prompt-sync')();

let number = 0;
let balance = 1000;
let atmMenu="Welcome to OUR Bank\n1.Deposit\n2.Withdraw\n3.Check Balance\n-1. Exit";
while(number != -1){
console.log(atmMenu);
number = Number(prompt("Choose an Option:"));
switch(number){
case 1:
   let depositAmount = Number(prompt("Enter Amount: "));
  if(depositAmount  <= 99){
 console.log("This Amount is too small to be Deposited");
  }else{
    balance +=depositAmount;
   console.log(depositAmount+" Successfully added");
   console.log("Total Balance: "+balance);
  }
  break;
case 2:
  let withdrawAmount = Number(prompt("Enter Amount: "));
  if(withdrawAmount  > balance){
 console.log("Insufficient Fund");
  }else{
    balance -=withdrawAmount;
   console.log(withdrawAmount+" Successfully withdrawed");
   console.log("Total Balance: "+balance);
  }
  break;
case 3:
   console.log("Total Balance: "+ balance);
  break;
case -1:
  break;
}
}
