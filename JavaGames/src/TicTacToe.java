import java.util.Arrays;

public class TicTacToe {
    static final char[] board = new char[9];
    static final int[][] lines = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
    static void show() {
        for (int i = 0; i < 9; i++) {
            System.out.print(" " + (board[i] == ' ' ? String.valueOf(i + 1) : String.valueOf(board[i])) + " ");
            System.out.print(i % 3 == 2 ? "\n" : "|");
            if (i % 3 == 2 && i < 8) System.out.println("---+---+---");
        }
    }
    static boolean wins(char c) {
        for (int[] l : lines) if (board[l[0]] == c && board[l[1]] == c && board[l[2]] == c) return true;
        return false;
    }
    public static void main(String[] args) {
        Arrays.fill(board, ' ');
        char player = 'X';
        for (int turn = 0; turn < 9; turn++) {
            show();
            int pos;
            do {
                pos = Console.number("Player " + player + " choose square: ", 1, 9) - 1;
                if (board[pos] != ' ') System.out.println("Square occupied.");
            } while (board[pos] != ' ');
            board[pos] = player;
            if (wins(player)) { show(); System.out.println(player + " wins!"); return; }
            player = player == 'X' ? 'O' : 'X';
        }
        show();
        System.out.println("Draw!");
    }
}
