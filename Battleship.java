import jdk.swing.interop.SwingInterOpUtils;

import java.util.Random;
import java.util.Scanner;
class Battleship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int s = 1;
        int s1 = 1;
        int shots = 0;
        int yourShips = 3;
        int enemyShips = 3;
        char[][] display = {  //Мой дисплей
                {' ', 'A', 'B', 'C', 'D', 'E','F','G','H','I',},
                {'1', '~', '~', '~', '~', '~','~','~','~','~',},
                {'2', '~', '~', '~', '~', '~','~','~','~','~',},
                {'3', '~', '~', '~', '~', '~','~','~','~','~',},
                {'4', '~', '~', '~', '~', '~','~','~','~','~',},
                {'5', '~', '~', '~', '~', '~','~','~','~','~',},
                {'6','~','~','~','~','~','~','~','~','~',},
                {'7','~','~','~','~','~','~','~','~','~',},
                {'8','~','~','~','~','~','~','~','~','~',},
                {'9','~','~','~','~','~','~','~','~','~',}
        };
        char[][] enemiesDisplay = {  //Дисплей компьютера
                {' ', 'A', 'B', 'C', 'D', 'E','F','G','H','I',},
                {'1', '~', '~', '~', '~', '~','~','~','~','~',},
                {'2', '~', '~', '~', '~', '~','~','~','~','~',},
                {'3', '~', '~', '~', '~', '~','~','~','~','~',},
                {'4', '~', '~', '~', '~', '~','~','~','~','~',},
                {'5', '~', '~', '~', '~', '~','~','~','~','~',},
                {'6','~','~','~','~','~','~','~','~','~',},
                {'7','~','~','~','~','~','~','~','~','~',},
                {'8','~','~','~','~','~','~','~','~','~',},
                {'9','~','~','~','~','~','~','~','~','~'}
        };
        for(;yourShips>0||enemyShips>0;){ //Начало игры, если у тебя или у противника будет по 0 кораблей то игра завершается
            System.out.println("Legend: ~ = water; S = ship; 0 = missed shot; X = shot");
        System.out.println("==Your display==");
        for (int i = 0; i < display.length; i++) {
            for (int j = 0; j < display[i].length; j++) {
                System.out.print(display[i][j] + " ");
            }
            System.out.println();
        }
        System.out.print("==Enemy's display==\n");
        for (int i = 0; i < enemiesDisplay.length; i++) {
            for (int j = 0; j < enemiesDisplay[i].length; j++) {
                if(enemiesDisplay[i][j]=='S') // Условие для скрытия лодок противника
                    System.out.print("~ ");
                else
                System.out.print(enemiesDisplay[i][j] + " ");
            }
            System.out.println();
        }
        //Тут размещение лодок
        while (s <= 3) {

            int col;
            int row;
            //Сначала колонны
            for (; ; ) {
                System.out.println("Where do you want to place your ship(A-I): ");
                String colString = sc.next().toUpperCase();
                if (colString.equals("A") || colString.equals("B") || colString.equals("C") || colString.equals("D") || colString.equals("E")||colString.equals("F")||colString.equals("G")||colString.equals("H")||colString.equals("I")) {
                    col = colString.charAt(0) - 'A' + 1;//Перевод букв в цифры
                    break;
                }
            }

            //Теперь строки
            for (; ; ) {
                System.out.println("Where do you want to place your ship(1-9): ");
                row = sc.nextInt();
                if (row >= 1 && row <= 9)// условие чтобы не ввели больше чем 9 или меньше чем 1
                    break;
                else
                    continue;
            }
            if (display[row][col] == 'S')//Если эта точка уже была выбрана
                System.out.println("This point already was chosen");
            else {
                display[row][col] = 'S';
                s++;
            }
        }

        while (s1 <= 3) {//Расположение лодок врага
            int Erow = rand.nextInt(9) + 1;
            int ECol = rand.nextInt(9) + 1;
            if (enemiesDisplay[Erow][ECol] == 'S')
                continue;
            else {
                enemiesDisplay[Erow][ECol] = 'S';
                s1++;
            }
        }


        //Тут уже начнется механика стреляния
        for(;;) {
            int rowS = 0;
            int colS = 0;

            for (; ; ) {
                System.out.println("Where to shoot(A-I): ");
                String colShoot = sc.next().toUpperCase();
                if (colShoot.equals("A") || colShoot.equals("B") || colShoot.equals("C") || colShoot.equals("D") || colShoot.equals("E")||colShoot.equals("F")||colShoot.equals("G")||colShoot.equals("H")||colShoot.equals("I")) {
                    colS = colShoot.charAt(0) - 'A' + 1;
                    break;
                }
            }


            //Теперь строки
            for (; ; ) {
                System.out.println("Where to shoot(1-9): ");
                rowS = sc.nextInt();
                if (rowS >= 1 && rowS <= 9)
                    break;
            }

            if (enemiesDisplay[rowS][colS] == 'X' || enemiesDisplay[rowS][colS] == '0')//Условие чтобы не было повтора
                System.out.println("You've already shot here");
            else if (enemiesDisplay[rowS][colS] == '~') {
                enemiesDisplay[rowS][colS] = '0';
                break;
            }
            else if (enemiesDisplay[rowS][colS] == 'S') {
                enemiesDisplay[rowS][colS] = 'X';
                enemyShips-=1;
                break;
            }
        }
        for(;;){   //Выстрелы противника
            int EShotR = rand.nextInt(9)+1;
            int EShotC = rand.nextInt(9)+1;
            if(display[EShotR][EShotC]=='X'||display[EShotR][EShotC]=='0')
                continue;
            else if(display[EShotR][EShotC]=='S'){
                display[EShotR][EShotC]='X';
                yourShips-=1;
                shots+=1;
                break;
            }
            else if(display[EShotR][EShotC]=='~'){
                display[EShotR][EShotC]='0';
                shots+=1;
                break;
            }

        }

        }
        if(yourShips==0&&enemyShips==0)//Условие ничьи
            System.out.println("Its a draw! Shots was made: "+shots);

        else if(yourShips==0)//Условие проигрыша
            System.out.println("Game over! You lose. Shots was made: "+shots);

        else if(enemyShips==0)//Условие победы
            System.out.println("You win! Shots was made: "+shots);
        sc.close();
    }
}
