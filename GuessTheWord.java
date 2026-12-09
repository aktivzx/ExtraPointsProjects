import jdk.swing.interop.SwingInterOpUtils;

import java.util.Random;
import java.util.Scanner;
class GuessTheWord {
    public static void main(String[] args){
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        String[] words = new String[5];
        int score = 0;

        words[0]="APPLE";
        words[1]="GAME";
        words[2]= "JAVA";
        words[3]= "CODING";
        words[4]= "CUTE";

        String guessedLetters="";//Сюда сохраняются угаданные буквы

        String guess;
        String invalidChar="";//Сюда сохраняются буквы которые неправильные и использованные
        int index = rand.nextInt(words.length);
        int counter = words[index].length();//Он нужен для определеня победы, за каждое угаданное слово -1 от длины
        for(int i=1;i<=6;i++){
            System.out.print("WORD: ");
            for(int j = 0;j<words[index].length();j++){
                boolean isGuessed = false;
                for(int k = 0;k<guessedLetters.length();k++) {
                    if (words[index].charAt(j) == guessedLetters.charAt(k)) {//Условие которое проверяет каждый символ с другим
                        isGuessed = true;
                        break;
                    }
                }
                if(isGuessed) {
                    System.out.print(words[index].charAt(j) + " ");
                    counter-=1;
                    score+=10;
                }
                else {
                    System.out.print("_ ");
                }

            }
            if(counter==0){//Когда букв которые надо угадать станет 0, то Игрок победит
                System.out.println("\nThe word was guessed! Total score is " + score);
                sc.close();
                System.exit(0);
            }
            System.out.println("\nScore: "+ score);

           System.out.print("\nGuess: ");
            guess = sc.next().toUpperCase();
            if (guess.length() != 1 || guess.charAt(0) < 'A' || guess.charAt(0) > 'Z') {//Условие для некоректных символов
                System.out.println("Invalid input! Enter one letter A-Z.");
                i--;
                continue;
            }
            if(guessedLetters.contains(guess)||invalidChar.contains(guess)) {//Условие если этот символ уже использован
                System.out.println("This letter was used");
                i--;
            }
            else if(words[index].contains(guess)){
                System.out.println("You guess letter! Keep going");
                guessedLetters+=guess;
                i--;
            }
            else {
                System.out.println("Not guessed! Try again");
                invalidChar+=guess;
                guess = "";
            }
            if(i==6) {//Условия для проигрыша
                System.out.println("Game over! Word was "+words[index]+" and score is "+score);
            }
            counter=words[index].length();
            score = 0;
        }
    }
}
