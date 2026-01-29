import java.util.*;
import pkg.*;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();

        if(diff == 1){
            int round = 1;
            boolean gameOver = false;

            while(!gameOver){
                String[] sequence = new String[round];
                System.out.println("\nRound " + round + ": Memorize the sequence!");

                for(int i = 0; i < round; i++){
                    sequence[i] = getColorWord();
                    Colors.println(sequence[i]);
                }

                System.out.println("\nMemorize the colors! Starting countdown:");
                delay(5);
                clearScreen();

                String[] userInput = new String[round];
                System.out.println("Enter the colors one at a time:");
                for(int i = 0; i < round; i++){
                    userInput[i] = sc.nextLine();
                }

                boolean correct = true;
                for(int i = 0; i < round; i++){
                    if(!userInput[i].equalsIgnoreCase(sequence[i])) { correct = false; break; }
                }

                if(correct){
                    Colors.println("Correct! Moving to next round.\n", "GREEN");
                    round++;
                } else {
                    Colors.println("Incorrect! Game Over.", "RED");
                    System.out.print("The correct sequence was: "); printArray(sequence);
                    gameOver = true;
                }
            }
        }
        else if(diff == 2){
            int round = 1;
            boolean gameOver = false;
            String[] colors = {"Red", "Blue", "Green", "Yellow", "Purple"};

            while(!gameOver){
                String[] sequenceWords = new String[round];
                String[] sequenceColors = new String[round];
                boolean[] checkWord = new boolean[round];

                System.out.println("\nRound " + round + ": Memorize the sequence!");

                for(int i = 0; i < round; i++){
                    sequenceWords[i] = getColorWord();
                    sequenceColors[i] = colors[rand.nextInt(colors.length)];
                    checkWord[i] = rand.nextBoolean();

                    Colors.println(sequenceWords[i], "BRIGHT_" + sequenceColors[i].toUpperCase());
                }

                System.out.println("\nMemorize the colors! Starting countdown:");
                delay(5);
                clearScreen();

                String[] userInput = new String[round];
                System.out.println("Enter the colors one at a time:");
                for(int i = 0; i < round; i++){ userInput[i] = sc.nextLine(); }

                boolean correct = true;
                for(int i = 0; i < round; i++){
                    if(checkWord[i]){
                        if(!userInput[i].equalsIgnoreCase(sequenceWords[i])) { correct = false; break; }
                    } else {
                        if(!userInput[i].equalsIgnoreCase(sequenceColors[i])) { correct = false; break; }
                    }
                }

                if(correct){
                    Colors.println("Correct! Moving to next round.\n", "GREEN");
                    round++;
                } else {
                    Colors.println("Incorrect! Game Over.", "RED");
                    System.out.print("The correct sequence was: ");
                    for(int i = 0; i < round; i++){
                        System.out.print((checkWord[i] ? sequenceWords[i] : sequenceColors[i]) + " ");
                    }
                    System.out.println();
                    gameOver = true;
                }
            }
        }
        else if(diff == 3){
            int round = 1;
            boolean gameOver = false;
            String[] colors = {"Red", "Blue", "Green", "Yellow", "Purple"};
            String[] backgrounds = {"BG_RED", "BG_BLUE", "BG_GREEN", "BG_YELLOW", "BG_PURPLE"};

            while(!gameOver){
                String[] sequenceWords = new String[round];
                String[] sequenceColors = new String[round];
                String[] sequenceBG = new String[round];
                int[] checkType = new int[round];

                System.out.println("\nRound " + round + ": Memorize the sequence!");

                for(int i = 0; i < round; i++){
                    sequenceWords[i] = getColorWord();
                    sequenceColors[i] = colors[rand.nextInt(colors.length)];
                    sequenceBG[i] = backgrounds[rand.nextInt(backgrounds.length)];
                    checkType[i] = rand.nextInt(3);

                    Colors.println(sequenceWords[i], "BRIGHT_" + sequenceColors[i].toUpperCase(), sequenceBG[i]);
                }

                System.out.println("\nMemorize the colors! Starting countdown:");
                delay(5);
                clearScreen();

                String[] userInput = new String[round];
                System.out.println("Enter the colors one at a time:");
                for(int i = 0; i < round; i++){ userInput[i] = sc.nextLine(); }

                boolean correct = true;
                for(int i = 0; i < round; i++){
                    if(checkType[i] == 0 && !userInput[i].equalsIgnoreCase(sequenceWords[i])) correct = false;
                    if(checkType[i] == 1 && !userInput[i].equalsIgnoreCase(sequenceColors[i])) correct = false;
                    if(checkType[i] == 2 && !userInput[i].equalsIgnoreCase(sequenceBG[i].replace("BG_",""))) correct = false;
                    if(!correct) break;
                }

                if(correct){
                    Colors.println("Correct! Moving to next round.\n", "GREEN");
                    round++;
                } else {
                    Colors.println("Incorrect! Game Over.", "RED");
                    System.out.print("The correct sequence was: ");
                    for(int i = 0; i < round; i++){
                        String answer = "";
                        if(checkType[i] == 0) answer = sequenceWords[i];
                        else if(checkType[i] == 1) answer = sequenceColors[i];
                        else answer = sequenceBG[i].replace("BG_","");
                        System.out.print(answer + " ");
                    }
                    System.out.println();
                    gameOver = true;
                }
            }
        }
        else{
            System.out.println("Wrong number, try again.");
        }
    }

    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }

    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }

    public static void delay(int count){
        for(int i = 0; i < count; i++){
            System.out.print(count-i + " ");
            try{ Thread.sleep(1000); } catch(InterruptedException e){ e.printStackTrace(); }
        }
        System.out.println();
    }

    public static void clearScreen(){
        for(int i = 0; i < 50; i++) System.out.println();
    }
}
