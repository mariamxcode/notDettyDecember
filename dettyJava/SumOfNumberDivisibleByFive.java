public class SumOfNumberDivisibleByFive{
public static void main(String ...args){
int sum = 0;
for(int number= 0; number < 100; number++){
if(number %5 == 0){
sum+=number;
}
}
System.out.println(sum);
}
}

