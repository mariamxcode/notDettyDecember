public class RidersWageCalculator{

public static void main(String ...args){

System.out.println( wageCalculator(80));
System.out.println( wageCalculator(25));

}

public static int wageCalculator(int successfulDelivery){
int wage = 0;
final int BASEPAY = 5000;
if(successfulDelivery < 50){

wage = (successfulDelivery*160)+BASEPAY ;
}else if(successfulDelivery < 59){

wage = (successfulDelivery*200)+BASEPAY ;
}else if(successfulDelivery < 69){

wage = (successfulDelivery*250)+BASEPAY ;
}else {
wage = (successfulDelivery*500)+BASEPAY ;
}
return wage;
}

}

