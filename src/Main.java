import java.util.Scanner;
import java.util.Random;
import javax.sound.sampled.*;
import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;


public class Main {
   public static void main(String[] args){

//---------------👑 MAD LIBS GAME-----------------
//        Scanner scanner = new Scanner(System.in);
//
//        String adj1;
//        String adj2;
//        String adj3;
//        String noun1;
//        String verb1;
//
//        System.out.println("give an adjective 1 :");
//        adj1 = scanner.nextLine();
//
//        System.out.println("give an adjective 2:");
//        adj2= scanner.nextLine();
//
//        System.out.println("give an verb with ing :");
//        verb1 = scanner.nextLine();
//
//        System.out.println("give a noun of person or animal :");
//        noun1 = scanner.nextLine();
//
//        System.out.println("give an adjective 3 :");
//        adj3 = scanner.nextLine();
//
//
//
//        System.out.println("today i went to a " + adj1 + " zoo.");
//        System.out.println("And I saw a " + noun1 + ".");
//        System.out.println(noun1 + " was so " + adj2 + " and it was " + verb1+"!") ;
//        System.out.println("I was "+ adj3 + ".");
//
//
//
//scanner.close();



//-----------👑 Shopping Cart Program----------

//        Scanner scanner = new Scanner(System.in);
//        int quantityo;
//        double priceo;
//        double totalo;
//        String object;
//
//        System.out.print("What do you wanna buy? :"  );
//        object = scanner.nextLine();
//
//        System.out.print("What is the price of this " + object +" :"  );
//        priceo = scanner.nextDouble();
//        System.out.print("how many of "+ object + " you wants ? :"  );
//        quantityo = scanner.nextInt();
//
//        totalo = quantityo * priceo;
//        System.out.println("you bought " + quantityo + " " + object + " the total is : "+ totalo + "$");
//
//
//
//----------------👑Coumpound Interest Calculator----------------------
//A = P(1+R/N)^(N*T)

//        Scanner scanner = new Scanner(System.in);
//        double principal;
//        double rate;
//        int timesCompounded;
//        int years;
//        double amount;
//        System.out.print("what is the principal amount?:");
//        principal = scanner.nextDouble();
//
//        System.out.print("what is the Annual rate of the interest  ?:");
//        rate = scanner.nextDouble() / 100;
//
//        System.out.print("how many is time is compounded ?:");
//        timesCompounded = scanner.nextInt();
//
//        System.out.print("how long the money is deposited?:");
//        years = scanner.nextInt();
//
//amount = (principal*Math.pow((1+rate/timesCompounded),(timesCompounded * years))) ;
//        System.out.printf("the amount is %.2f$:", amount);
//
//        scanner.close();
//-----------------------------------------------------

//-----------------👑 weight convertor----------------------

//
//        double pounds =  2.20462;
//        double weight;
//        double result;
//        int metric;
//
//
//                System.out.println("Welcome to our weight convertor");
//
//        Scanner scanner = new Scanner(System.in);
//
//
//
//                System.out.println("choose 1 if you want your weight as kg and 2 as lbs");
//                metric=scanner.nextInt();
//                System.out.println("whats your weight :");
//                weight = scanner.nextDouble();
//        if(metric==1){
//            result = weight/pounds;
//            System.out.printf("your weight is %.2fkg ",result);
//        }
//        else if(metric ==2){
//            result = weight*pounds;
//            System.out.printf("your weight is %.2flbs ",result);
//        }
//        else{
//            System.out.println("choose a valid option");
//        }
//        scanner.close();
//


//-------------👑 temperature convertor---------------
//°F = (°C × 9/5) + 32 (Celsius to Fahrenheit)
//°C = (°F - 32) × 5/9 (Fahrenheit to Celsius),

//  String temp;
//  double result;
//  double userT;
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("choose what metrics is your target temp : ");
//        temp = scanner.nextLine().toUpperCase();
//        System.out.println("enter your temp : ");
//        userT = scanner.nextDouble();
//
//        result = (temp.equals("C")) ?(userT-32)*5/9 : ( userT*9/5) + 32;
//        System.out.println(result +"°"+ temp);
//scanner.close();
//
//------------------------------------------------

//-----------------------👑Calculator program----------------------
//
//        Scanner scanner = new Scanner(System.in);
//        double num1;
//        double num2;
//        char operator;
//        double result = 0;
//        boolean validOperation = true;
//        String mes;
//
//        System.out.print("enter the first number :");
//        num1 = scanner.nextInt();
//
//        System.out.print("enter the second number :");
//        num2 = scanner.nextInt();
//
//        System.out.print("enter your operator + - * / ^:");
//        operator = scanner.next().charAt(0);
//
//        switch (operator){
//            case '+' -> result = num1 + num2;
//            case '-' -> result = num1 - num2;
//            case '*' -> result = num1 * num2;
//            case '/' -> {
//             if(num2 == 0){
//                 System.out.println("cant divide by 0");
//                 validOperation = false;
//             }
//             else {
//                 result =  num1 / num2;
//             }
//            }
//            case '^' -> result = Math.pow(num1,num2);
//            default -> {
//                System.out.println("enter a valid operator sir");
//                validOperation = false;
//
//            }
//        }
//        if(validOperation){
//            System.out.println(result);
//        }
//
//        scanner.close();

//----------------------------------
//--------------👑 Number guessing game--------------------------

//        Random random = new Random();
//        Scanner scanner = new Scanner(System.in);
//        int guess= 0;
//        int attemps = 0;
//        int min = 1;
//        int max = 100;
//        int randomNumber = random.nextInt(1,max +1 );
//
//
//
//       do {
//            System.out.printf("guess The number between %d and %d :", min , max);
//            guess = scanner.nextInt();
//            attemps++;
//
//            if(guess>randomNumber){
//                System.out.println("Too High, Try again!");
//            }
//            else if (guess<randomNumber){
//                System.out.println("Too Low, Try again!");
//
//            }
//
//        }
//        while (guess != randomNumber);
//
//        System.out.println("Congratulations the number was " + randomNumber + " you took "+attemps+" attempts!");
//        scanner.close();



//--------------👑 Banking Program------------------------------------

//            //WELCOMING
//            System.out.println("Welcome to Your Account");
//
//            //DECLARING VARIABLES
//            double Balance =1000;
//            boolean isOnline=true;
//            double depositNum = 0;
//            double withdrawyNum = 0;
//            int choice = 0;
//
//            // CHOICES OUTPUT
//            while(isOnline || choice > 4 || choice < 1){
//                System.out.println("Choose Option :");
//                System.out.println();
//                System.out.println("1. See your balance ");
//                System.out.println("2. Deposit");
//                System.out.println("3. Withdraw ");
//                System.out.println("4. Exit ");
//                choice = scanner.nextInt();
//
//
//
//
//
//            // SHOWBALANCE
//            if (choice == 1){
//                showbalance(Balance);
//            }
//
//            // DEPOSIT
//          else if (choice == 2){
//                System.out.println("How much money do you wanna deposit :");
//                depositNum = scanner.nextDouble();
//                Balance = deposit(depositNum, Balance);
//                System.out.printf("Your current Balance is $%.2f \n", Balance);
//
//            }
//            // WITHDRAW
//            else if (choice == 3){
//                System.out.println("How much money do you wanna withdraw :");
//                withdrawyNum = scanner.nextDouble();
//
//                        if ( withdrawyNum <= Balance ){
//                        Balance = withdraw(Balance, withdrawyNum);
//                            System.out.printf("Your current Balance is $%.2f \n", Balance);
//                            isOnline = true;
//3
//                        }
//                        else {
//                            System.out.println("your solid is less than what you want to withdraw \n");
//                        }
//            }
//
//
//            // EXIT
//            else {
//                isOnline = false;
//            }
//    }
//            scanner.close();
        //--------------------------------------------------------------------
//-----------------------------👑Roller Dice Program-------------------------------------

//        // variables
//            Scanner scanner = new Scanner(System.in);
//            Random random = new Random();
//            int rollsNum = 0;
//            int result = 0;
//            int num = 0;
//
//
//        // input number of rolls
//        do {
//            System.out.print("choose how many rolls you want ? :");
//            rollsNum = scanner.nextInt();
//        }while (rollsNum >5 || rollsNum<0);
//
//
//        // logic
//
//        for (int i = 1 ; i<=rollsNum; i++){
//            num = random.nextInt(1, 7);
//            result += num;
//            convertorDice(num);
//            System.out.println("you got : " + num +" \n");
//
//        }
//
//
//
//        // result
//        System.out.println( "the result is "+ result + "\n");

//----------------------------------------------------------------------------------
//---------------------👑Paper scissor Rock-----------

//        //Variables
//        boolean Tryagain = true;
//        String Continue = "";
//        String[] PSR = {"Paper","scissor","Rock"};
//        String Psr = "";
//        int RanPSR = 0;
//        String UserS = "";
//        int ResB = 0;
//        int ResU = 0;
//
//        //Welcoming
//        System.out.println("Welcome to the game!");
//        System.out.println("----------------------");
//        //User selection
//
//
//        while (Tryagain){
//            System.out.println("Choose paper , scissor, rock :");
//            UserS = scanner.nextLine().toLowerCase();
//            RanPSR = random.nextInt(1,4);
//
//            if (    UserS.equalsIgnoreCase("paper") ||
//                    UserS.equalsIgnoreCase("rock") ||
//                    UserS.equalsIgnoreCase("scissor")){
//                //Bot Selection
//
//                    switch (RanPSR){
//                        case 1 -> Psr = "paper";
//                        case 2 -> Psr = "rock";
//                        case 3 -> Psr = "scissor";
//                    }
//
//                System.out.println(Psr);
//
//                //Comparing
//
//                 if (UserS.equals(Psr)){
//                     System.out.println("tie");
//                     continue;
//
//                 }
//                 else if (UserS.equals("paper") && Psr.equalsIgnoreCase("rock") ||
//                         UserS.equals("rock") && Psr.equals("scissor") ||
//                         UserS.equals("scissor") && Psr.equals("paper")
//                 ){
//                     ResU++;
//                     System.out.println("oh shit you won this one!");
//
//                 }
//                 else{
//                     ResB++;
//                     System.out.println("Haha! Loser");
//                 }
//                System.out.println("Continue? (yes/no):");
//                Continue = scanner.nextLine();
//                if (Continue.equals("yes")) {
//                    continue;
//                }
//                else {
//                    break;
//
//                }
//            }
//
//            else {
//                System.out.println("Please choose valid option!");
//            }
//        }
//        //Result
//        System.out.printf("the result of this match is : %d - %d" , ResU , ResB  );
//-----------------------------------------------------------------------------------

//--------------------👑Quiz game-------------------------------



//        // VARIABLES
//        Scanner scanner = new Scanner(System.in);
//
//        int result = 0;
//        String[] questions = {"what's 2+2?",
//                              "what's 3x5?",
//                              "who is the best human in the world?"};
//
//        String[][] options = {
//                {"1. 2","2. 4","3. 3"},
//                {"1. 15","2. 10","3. 20"},
//                {"1. someone","2. your dad","3. yozopa"},
//
//
//        } ;
//        int[] answers = {1,0,2};
//        int ansU = 0;
//        int len = 0;
//        int i = 0;
//
//
//
//        // WELCOMING MSG
//        System.out.println("Welcome to quiz game! we ask you answer, to see the result finish answering the questions!");
//
//        // QUESTIONS
//        while (i < questions.length) {
//            System.out.println(questions[i]);
//        //options
//            for(String o : options[i]){
//                System.out.println(o);
//                }
//
//          // answers
//            System.out.println("choose respone king : ");
//            ansU = scanner.nextInt();
//            if (ansU-1==answers[i]){
//                System.out.println("right\n");
//                result++;
//            }
//            else {
//                System.out.println("false\n");
//            }
//            i++;
//        }
//        //result
//        System.out.println("your result is : "+ result+ " points");
//---------------------------------------------------



//------------------------👑 Slot Machine------------------------------
//        //Variables
//        String[] icons = {"7️⃣","💖","⭐","🍌", "💥"};
//        String [] row = new String[3];
//        double balance = 100;
//        double bet = 0;
//        boolean again = true;
//        int x = 0;
//        int y = 0;
//        int z = 0;
//        String choice = "";
//
//
//        //Welcoming
//        System.out.println("Welcome to slotting machine! may you get all the good luck gambler!");
//        System.out.println("-------------------------------------------------------------------");
//
//        while(again){
//
//        // check balance > 0
//        if (balance > 0){
//
//        // enter and check balance >= bet > 0
//
//            System.out.println("Enter how your bet :");
//            bet = scanner.nextDouble();
//
//            if (bet> 0 && bet <= balance){
//
//        // spin and display random icons
//                x = random.nextInt(icons.length);
//                y = random.nextInt(icons.length);
//                z = random.nextInt(icons.length);
//
//                System.out.println(" | " + icons[x] + " | " + icons[y] + " | " + icons[z]+   " | "   );
//                System.out.println();
//
//                // calculate the new balance
//                if (x == y && y == z){
//                    System.out.println("BIG WIN!!! 🎉🍾🎊");
//                    balance += bet*10;
//                    System.out.printf("your balance is %.2f$\n", balance);
//
//                    continue;
//                }
//                else if(x == y || y == z || x==z){
//                    System.out.println("Pairs!!");
//                    balance += bet*2;
//                    System.out.printf("your balance is %.2f$\n", balance);
//                }
//                else {
//                    System.out.println("Loss!");
//                    System.out.printf("-%.2f$ ",bet);
//                    balance -= bet;
//                    System.out.printf("your balance is %.2f$\n", balance);
//
//                }
//                scanner.nextLine();
//                System.out.println("exit (y/n) :");
//                choice = scanner.nextLine();
//                if (choice.equalsIgnoreCase("n")){
//                    again=false;
//
//                }
//        // replay game or leave
//
//
//        }
//            else {
//                System.out.println("invalid amount of bet! try valid one your balance is " + balance + "$");
//                continue;
//            }
//        }
//        else{
//            System.out.println("Insufficient Balance get out of here! ");
//
//            again = !again;
//            System.out.println("Bye");
//        }
//
//        }
//--------------------------------------------
//--------------👑Music Player----------------


//        String filePath = "C:\\Users\\selzi\\OneDrive\\Desktop\\afterglow-by-tokyo-music-walker.wav";
//        File file = new File(filePath);
//
//
//        try(    Scanner scanner = new Scanner(System.in);
//                AudioInputStream audioS = AudioSystem.getAudioInputStream(file)){
//            int choice =1;
//
//
//            Clip clip = AudioSystem.getClip();
//            clip.open(audioS);
//
//            System.out.println("no problem");
//
//            while (choice != 4){
//                System.out.println("Choose 1.play / 2.Stop / 3.Repeat / 4.Exit");
//                choice = scanner.nextInt();
//                scanner.nextLine();
//
//                switch (choice){
//                    case 1 -> clip.start();
//                    case 2 -> clip.stop();
//                    case 3 -> clip.setMicrosecondPosition(0);
//                    case 4 -> clip.close();
//                    default -> System.out.println("invalid choice");
//                }
//            }
//
//        }
//        catch (FileNotFoundException e){
//            System.out.println("couldn't find the file");
//        }
//        catch (UnsupportedAudioFileException e){
//            System.out.println("Audio file not supported");
//        }
//        catch (LineUnavailableException e) {
//            System.out.println("unable to open sound");
//        }
//        catch(IOException e){
//            System.out.println("something went wrong");
//        }
//        //
//        finally {
//            System.out.println("bye");
//        }


//-----------------------👑HangMan---------------------
//    //Variables
//     Scanner scanner = new Scanner(System.in);
//     Random random = new Random();
//     String filepath = "C:\\Users\\selzi\\OneDrive\\Documents\\word.txt";
//     String wordR;
//     String letterU;
//     boolean gameon = true;
//     int randomN;
//        int count = 0;
//        int count2 = 0;
//     int len = 0;
//     int result = 0;
//        ArrayList<String> words = new ArrayList<>();
//        String[] letters;
//        boolean t = false;
//        //----
//
//        try(BufferedReader reader = new BufferedReader(new FileReader(filepath))){
//
//            //Output of words array
//            String line;
//            while((line = reader.readLine()) != null){
//                words.add(line.toLowerCase().trim());
//                count++;
//
//            }
//            System.out.println(words);
//            //------
//
//
//           //dependant variables
//            randomN = random.nextInt(0,count);
//            wordR = words.get(randomN);
//            len = wordR.length();
//            String[] blanks = new String[len];
//            letters = wordR.split("");
//            //---
//
//            //---Output of bars
//            for (int i = 0; i < len ; i++) {
//                blanks[i] = " _ ";
//            }
//
//            for (String blank : blanks){
//                System.out.print(blank);
//            }
//            System.out.println();
//            //----
//
//
//        // looping the game
//            while(gameon && len >0){
//                t= false;
//
//            //input of user
//                System.out.println("choose letter : ");
//                letterU = scanner.nextLine();
//                if (letterU.length() != 1){
//                    System.out.println("choose letter please");
//                    continue;
//                }
//            //--
//
//             //checking matching letter
//                for (int i = 0; i < letters.length;i++){
//                    if (letters[i].equals(letterU) && !blanks[i].equals(letterU) ){
//                        blanks[i] = letters[i];
//                        result++;
//                        t = true;
//
//                    }
//                }
//                //checking non-matching case
//                if(!t){
//                    count2++;
//                }
//
//                System.out.println(count2);
//                System.out.println(result);
//            //---
//
//            //result condition
//                for (String blank : blanks){
//                    if (result == len) {
//                        System.out.println("you won");
//
//                        gameon = false;
//                        break;
//                    }
//                    else {
//                        System.out.print(blank + " ");
//                    }
//                }
//                System.out.println("\n"+shape(count2));
//
//                //losing result case
//                if (count2==6){
//                    System.out.println("game over!");
//                    gameon = !gameon;
//                }
//            }
//            //error handling
//        }
//        catch (FileNotFoundException e){
//            System.out.println("couldn't find the file");
//        }
//        catch (IOException E){
//            System.out.println("something went wrong");
//        }
//-------------------------------------------------------
//------------👑 CountDown timer-------------
//
//        //Variables
//        Timer timer = new Timer();
//        Scanner scanner = new Scanner(System.in);
//
//        //Input user of countdown
//        System.out.print("choose number of your countdown : " );
//        int count = scanner.nextInt();
//
//        //timertasking
//        TimerTask task = new TimerTask() {
//            int finalCount = count;
//
//            @Override
//            public void run() {
//                System.out.println(finalCount);
//                finalCount--;
//                if (finalCount <= 0){
//                    System.out.println("BOOM");
//                    timer.cancel();
//                }
//            }
//        };
//        //timering
//
//        timer.scheduleAtFixedRate(task, 3000, 1000);
//------------------------------------------------



//-----------------👑Alarm clock-------------------
////      Welcome
//        System.out.println("Welcome to alarm clock");
//        //Variables
//        Scanner scanner= new Scanner(System.in);
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
//        LocalTime alarmTime = null;
//        String filePath = "C:\\Users\\selzi\\OneDrive\\Documents\\afterglow-by-tokyo-music-walker.wav";
//       while (alarmTime == null) {
//           try {
//
//               //UserInput of time
//               System.out.println("Enter the alarm time : ");
//               String userTime = scanner.nextLine();
//
//               alarmTime = LocalTime.parse(userTime, formatter);
//               System.out.println("Set alarm for " + alarmTime);
//           } catch (DateTimeException e) {
//               System.out.println("use valid format");
//           } catch (Exception e) {
//               System.out.println("something went wrong");
//           }
//       }
//       AlarmClock alarmClock = new AlarmClock(alarmTime, filePath,scanner);
//       Thread alarmThread = new Thread(alarmClock);
//       alarmThread.start();
//
//
//
    }









    //--------------👑 Banking Program M------------------------------------
    static void showbalance(double balance){
        System.out.printf("Your current Balance is $%.2f \n", balance);

    }
    static double deposit(double Num,double Balance ){
        Balance += Num;
        return Balance;
    }
    static double withdraw(double balance, double withdrawnum){
        balance -= withdrawnum;
        return balance;
    }
//--------------------------------------------------

    //--------------👑 RollDice M-----------------
    static void convertorDice(int num){
        String d1 = "⚀";
        String d2 = "⚁";
        String d3 = "⚂";
        String d4 = "⚃";
        String d5 = "⚄";
        String d6 = "⚅";

        switch (num){
            case 1 ->  System.out.println(d1);
            case 2 -> System.out.println(d2);
            case 3 -> System.out.println(d3);
            case 4 -> System.out.println(d4);
            case 5 -> System.out.println(d5);
            case 6 -> System.out.println(d6);
        }
    }
//-----------------------------------

    //---👑 -Hangman method------
    static String shape(int numS) {
        switch (numS) {
            case 1 -> {
                return """
                        O 
                        
                        
                        """;
            }
            case 2 -> {
                return """
                        O 
                        |
                        
                        """;
            }
            case 3 -> {
                return """
                        O 
                        |
                       /
                        """;
            }
            case 4 -> {
                return """
                        O 
                        |
                       / \\
                        """;
            }
            case 5 -> {
                return """
                        O 
                       -|
                       / \\
                        """;
            }
            case 6 -> {
                return """
                        O 
                       -|-
                       / \\
                        """;
            }
            default -> {
                return "invalid shape";
            }
        }

    }
//--------
}
