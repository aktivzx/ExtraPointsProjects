import java.util.Scanner;
class MazeExplorer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] maze = new int[5][5];
        int wall = 1;
        int exit = 2;
        maze[3][3] = exit;
        int playerRow = 1;
        int playerCol = 1;
        int moves = 0;
        for (; ; ) {
            if (maze[playerRow][playerCol] == exit) {//Условие для победы
                System.out.print("Congratulations! You escaped from maze. Amount of moves: " + moves);
                sc.close();
                System.exit(0);
            }
            System.out.println("\nLegend: # wall, . path, E exit, P player, Moves: " + moves);//Инструкция
            for (int i = 0; i < maze.length; i++) {
                for (int j = 0; j < maze[i].length; j++) {
                    if (i == 0 || i == 4 || j == 0 || j == 4 || i == 2 & j == 2) {//Для обозначения стен
                        System.out.print("# ");
                        maze[i][j] = wall;
                    }
                    else if (maze[i][j] == 2) {//Выход
                        System.out.print("E ");
                        maze[i][j] = exit;
                    }
                    else if (playerRow == i && playerCol == j)//Игрок
                        System.out.print("P ");
                    else {//Путь
                        System.out.print(". ");
                    }
                }
                System.out.println();
            }
            System.out.print("Move: ");
            String move = sc.next().toUpperCase();//Перевод в капс чтобы программа могла распознать слово любыми буквами
            if (move.contains("QUIT")) {//Условие для выхода
                System.out.print("Thank you for playing! Your moves: "+moves);
                sc.close();
                System.exit(0);
            }
            if (move.contains("RIGHT")) {//Для продвижения вправо
                playerCol += 1;//Меняется координата и игрок двигается на 1 клетку по столбцам вперед
                moves += 1;
                if (maze[playerRow][playerCol] == 1) {//Условие если игрок походил в стену
                    System.out.print("You cant go there");
                    playerCol -= 1;
                    moves -= 1;
                }
            } else if (move.contains("LEFT")) {
                playerCol -= 1;
                moves += 1;
                if (maze[playerRow][playerCol] == 1) {
                    System.out.print("You cant go there");
                    playerCol += 1;
                    moves -= 1;
                }
            } else if (move.contains("UP")) {
                playerRow -= 1;
                moves += 1;
                if (maze[playerRow][playerCol] == 1) {
                    System.out.print("You cant go there");
                    playerRow += 1;
                    moves -= 1;
                }
            } else if (move.contains("DOWN")) {
                playerRow += 1;
                moves += 1;
                if (maze[playerRow][playerCol] == 1) {
                    System.out.print("You cant go there");
                    playerRow -= 1;
                    moves -= 1;
                }
            } else//Условие для всех остальных слов кроме нужных
                System.out.println("Invalid move! Please choose between RIGHT, LEFT, UP, DOWN OR QUIT");
        }
    }
}

