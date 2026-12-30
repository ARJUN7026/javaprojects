public class MazeEscape {
    static final String[] maze = {
        "#########",
        "#S#.....#",
        "#.#.###.#",
        "#...#...#",
        "###.#.###",
        "#...#..E#",
        "#########"
    };
    static void draw(int row, int col) {
        for (int r = 0; r < maze.length; r++) {
            for (int c = 0; c < maze[r].length(); c++)
                System.out.print(r == row && c == col ? '@' : maze[r].charAt(c));
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int row = 1, col = 1, moves = 0;
        System.out.println("Reach E. Move with W A S D, or Q to quit.");
        while (true) {
            draw(row, col);
            if (maze[row].charAt(col) == 'E') {
                System.out.println("Escaped in " + moves + " moves!"); return;
            }
            String input = Console.line("Move: ").toLowerCase(java.util.Locale.ROOT);
            int dr = 0, dc = 0;
            switch (input) {
                case "w": dr = -1; break;
                case "s": dr = 1; break;
                case "a": dc = -1; break;
                case "d": dc = 1; break;
                case "q": return;
                default: System.out.println("Use W, A, S, D or Q."); continue;
            }
            int nr = row + dr, nc = col + dc;
            if (nr < 0 || nr >= maze.length || nc < 0 || nc >= maze[nr].length() || maze[nr].charAt(nc) == '#') {
                System.out.println("Wall!"); continue;
            }
            row = nr; col = nc; moves++;
        }
    }
}
