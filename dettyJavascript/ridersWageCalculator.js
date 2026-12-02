
const wageCalculator = function(successfulDelivery){
let wage = 0;
const BASEPAY = 5000;
if(successfulDelivery < 50){

wage = Math.floor((successfulDelivery*160)+BASEPAY) ;
}else if(successfulDelivery < 59){

wage =  Math.floor((successfulDelivery*200)+BASEPAY);
}else if(successfulDelivery < 69){

wage =  Math.floor((successfulDelivery*250)+BASEPAY) ;
}else {
Math.floor(wage = (successfulDelivery*500)+BASEPAY) ;
}
return wage;
}




console.log( wageCalculator(80))
console.log( wageCalculator(25))
