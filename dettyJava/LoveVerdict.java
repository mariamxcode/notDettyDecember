import java.util.Scanner;
public class LoveVerdict{

public static void main(String ...args){
Scanner scanner = new Scanner(System.in);
System.out.print("Numbers of Petal: ");
int maleFlower = scanner.nextInt();
System.out.print("Numbers of Petal: ");
int femaleFlower = scanner.nextInt();

System.out.println(loveVerdict(maleFlower,femaleFlower));
}

public static String loveVerdict(int maleFlower, int femaleFlower){
String verdict = maleFlower%2==0 && femaleFlower%2==0 || maleFlower%2!=0 && femaleFlower%2!=0?"You are not in love":"You are in love";

return verdict;
}

}
