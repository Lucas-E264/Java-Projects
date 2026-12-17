import java.util.Random;
import javax.swing.JOptionPane;

public class TicTacToe
{
    public static void main(String[] args)
    {
        String winLossTie = "";
        char[][] gameBoard = {{'1', '2', '3'}, {'4', '5', '6'}, {'7', '8', '9'}};
        boolean[] testGame = {false, false, false, false, false, false, false, false, false, false};
        String board = gameBoard[0][0] + " " + gameBoard[0][1] + " " + gameBoard[0][2]
        + "\n" + gameBoard[1][0] + " " + gameBoard[1][1] + " " + gameBoard[1][2]
        + "\n" + gameBoard[2][0] + " " + gameBoard[2][1] + " " + gameBoard[2][2];
        JOptionPane.showMessageDialog(null, "Welcome to Tic Tac Toe!");
        while(true)
        {
            String input = JOptionPane.showInputDialog(board + "\nEnter in a position: (1-9)");
            int pos = Integer.parseInt(input);
            if(testGame[pos-1] == true)
            {
                JOptionPane.showMessageDialog(null, "Position taken!");
            }
            placePiece(gameBoard, pos, "player", testGame);
            Random rand = new Random();
            int cpuPos = rand.nextInt(9) + 1;
            while(testGame[cpuPos-1] == true)
            {
                cpuPos = rand.nextInt(9) + 1;
            }
            placePiece(gameBoard, cpuPos, "cpu", testGame);
            board = gameBoard[0][0] + " " + gameBoard[0][1] + " " + gameBoard[0][2]
            + "\n" + gameBoard[1][0] + " " + gameBoard[1][1] + " " + gameBoard[1][2]
            + "\n" + gameBoard[2][0] + " " + gameBoard[2][1] + " " + gameBoard[2][2];
            //Test win V
            if(gameBoard[0][0] == 'X' && gameBoard[0][1] == 'X' && gameBoard[0][2] == 'X')
            {
                winLossTie = "You Win!";
                break;
            }
            if(gameBoard[1][0] == 'X' && gameBoard[1][1] == 'X' && gameBoard[1][2] == 'X')
            {
                winLossTie = "You Win!";
                break;
            }
            if(gameBoard[2][0] == 'X' && gameBoard[2][1] == 'X' && gameBoard[2][2] == 'X')
            {
                winLossTie = "You Win!";
                break;
            }
            if(gameBoard[0][0] == 'X' && gameBoard[1][0] == 'X' && gameBoard[2][0] == 'X')
            {
                winLossTie = "You Win!";
                break;
            }
            if(gameBoard[0][1] == 'X' && gameBoard[1][1] == 'X' && gameBoard[2][1] == 'X')
            {
                winLossTie = "You Win!";
                break;
            }
            if(gameBoard[0][2] == 'X' && gameBoard[1][2] == 'X' && gameBoard[2][2] == 'X')
            {
                winLossTie = "You Win!";
                break;
            }
            if(gameBoard[0][0] == 'X' && gameBoard[1][1] == 'X' && gameBoard[2][2] == 'X')
            {
                winLossTie = "You Win!";
                break;
            }
            if(gameBoard[0][2] == 'X' && gameBoard[1][1] == 'X' && gameBoard[2][0] == 'X')
            {
                winLossTie = "You Win!";
                break;
            }
            //Test loss V
            if(gameBoard[0][0] == 'O' && gameBoard[0][1] == 'O' && gameBoard[0][2] == 'O')
            {
                winLossTie = "You Lose!";
                break;
            }
            if(gameBoard[1][0] == 'O' && gameBoard[1][1] == 'O' && gameBoard[1][2] == 'O')
            {
                winLossTie = "You Lose!";
                break;
            }
            if(gameBoard[2][0] == 'O' && gameBoard[2][1] == 'O' && gameBoard[2][2] == 'O')
            {
                winLossTie = "You Lose!";
                break;
            }
            if(gameBoard[0][0] == 'O' && gameBoard[1][0] == 'O' && gameBoard[2][0] == 'O')
            {
                winLossTie = "You Lose!";
                break;
            }
            if(gameBoard[0][1] == 'O' && gameBoard[1][1] == 'O' && gameBoard[2][1] == 'O')
            {
                winLossTie = "You Lose!";
                break;
            }
            if(gameBoard[0][2] == 'O' && gameBoard[1][2] == 'O' && gameBoard[2][2] == 'O')
            {
                winLossTie = "You Lose!";
                break;
            }
            if(gameBoard[0][0] == 'O' && gameBoard[1][1] == 'O' && gameBoard[2][2] == 'O')
            {
                winLossTie = "You Lose!";
                break;
            }
            if(gameBoard[0][2] == 'O' && gameBoard[1][1] == 'O' && gameBoard[2][0] == 'O')
            {
                winLossTie = "You Lose!";
                break;
            }
            boolean allPositionsTaken = testGame[0] && testGame[1] && testGame[2] && testGame[3] && testGame[4] && testGame[5]
            && testGame[6] && testGame[7] && testGame[8];
            if(allPositionsTaken && winLossTie.isEmpty())
            {
                winLossTie = "It's a tie!";
                break;
            }
        }
        JOptionPane.showMessageDialog(null, winLossTie);
    }
    public static void placePiece(char[][] gameBoard, int pos, String user, boolean[] testGame)
    {
        char symbol = ' ';
        if(user.equals("player"))
        {
            symbol = 'X';
        }
        else if(user.equals("cpu"))
        {
            symbol = 'O';
        }
        if(pos == 1 && testGame[0] != true)
        {
            gameBoard[0][0] = symbol;
            testGame[0] = true;
        }
        if(pos == 2 && testGame[1] != true)
        {
            gameBoard[0][1] = symbol;
            testGame[1] = true;
        }
        if(pos == 3 && testGame[2] != true)
        {
            gameBoard[0][2] = symbol;
            testGame[2] = true;
        }
        if(pos == 4 && testGame[3] != true)
        {
            gameBoard[1][0] = symbol;
            testGame[3] = true;
        }
        if(pos == 5 && testGame[4] != true)
        {
            gameBoard[1][1] = symbol;
            testGame[4] = true;
        }
        if(pos == 6 && testGame[5] != true)
        {
            gameBoard[1][2] = symbol;
            testGame[5] = true;
        }   
        if(pos == 7 && testGame[6] != true)
        {
            gameBoard[2][0] = symbol;
            testGame[6] = true;
        }
        if(pos == 8 && testGame[7] != true)
        {
            gameBoard[2][1] = symbol;
            testGame[7] = true;
        }
        if(pos == 9 && testGame[8] != true)
        {
            gameBoard[2][2] = symbol;
            testGame[8] = true;
        }
    }
}