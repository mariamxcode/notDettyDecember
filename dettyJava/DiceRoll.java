import java.security.SecureRandom;
import java.util.Arrays;
public class DiceRoll{
	public static void main(String... args){
	SecureRandom random = new SecureRandom();
	 int [] tally = new int [13];
	 
	for(int count = 1; count <= 36000000;count++){
	int sum = (1 +random.nextInt(6)) +  (1 +random.nextInt(6));
	tally[sum]++;
	}
	
	System.out.println(Arrays.toString(tally));
	
	}
}
