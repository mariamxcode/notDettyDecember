import java.util.Scanner;
import java.util.Arrays;
public class TicTacToe{
public static void main(String... args){
Scanner scanner = new Scanner(System.in);
char[][] board = {
{'1','2','3'},
{'4','5','6'},
{'7','8','9'}
};
boolean turn = true;

for(int position = 1; position <=9; position++){
char  player = turn ? 'X' :'O';
System.out.println("Player "+player+", Pick position from 1-9:");
int choice = scanner.nextInt();
while(choice < 1 || choice > 9){
System.out.println("Player "+player+", Pick position from 1-9:");
choice = scanner.nextInt();
}
int row = (choice-1)/3;
int colunm = (choice -1)%3;
while(board[row][colunm]=='X'|| board[row][colunm]=='O'){
System.out.println("That space has been occupied. Choose another: ");
choice = scanner.nextInt();

while(choice < 1 || choice > 9){
System.out.println("Pick position from 1-9:");
choice = scanner.nextInt();
}
row = (choice-1)/3;
colunm = (choice -1)%3;
}
board[row][colunm]=player;
if(checkWinner(board,player)){
System.out.println("Player "+player+" is the Winner");
System.out.println(Arrays.deepToString(board));
break;
}
if(position == 8){
System.out.println("Its a Tie :)");
}
turn = !turn;
System.out.println(Arrays.deepToString(board));
}

}
public static boolean checkWinner(char[][]board,char player){
for(int row = 0; row < 3; row++){
if(board[row][0]==player && board[row][1]==player && board[row][2]==player){
return true;
}
}
for(int colunm= 0; colunm < 3; colunm++){
if(board[0][colunm]==player && board[1][colunm]==player && board[2][colunm]==player){
return true;
}
}
if(board[0][0]==player && board[1][1]==player && board[2][2]==player){
return true;
}
if(board[0][2]==player && board[1][1]==player && board[2][0]==player){
return true;
}
return false;
}
}
