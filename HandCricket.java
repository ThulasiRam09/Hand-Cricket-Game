import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class HandCricket {
    public static void main(String[] args) {
        //HandCricket game

        Random ran = new Random();
        int code = ran.nextInt(10000, 99999);
        System.out.println("CODE : " + code);
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Enter the Given Code : ");
            int code1 = scanner.nextInt();
            scanner.nextLine();
            if (code != code1) {
                System.out.print("Enter The Correct Code!!");
                return;
            }
            String playAgain;
                do {
                    int number = 0;
                    int cNo = 0;
                    int score = 0;
                    System.out.println("⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐");
                    System.out.println("WELCOME TO HAND CRICKET GAME");
                    System.out.println("⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐");
                    while (true) {
                        try {
                            System.out.print("Enter Your Number (1-10) : ");
                            number = scanner.nextInt();
                            scanner.nextLine();
                            System.out.println("Your number: " + number);

                            Random random = new Random();
                            if (number <= 0 || number >= 11) {
                                System.out.println("Enter number only between 1 to 10");
                                continue;
                            } else {
                                cNo = random.nextInt(1, 11);
                                System.out.println("Computer's Number from bowling is : " + cNo);
                            }

                            if (number == cNo) {
                                System.out.println("You are Out" + "\n");
                                break;
                            }else{
                                //score += number;
                                System.out.println("Your score is: " + (score += number));
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Enter only Numbers!!");
                            scanner.next();
                        }
                    }
                    System.out.println("Your total score is: "+score);
                    if (score >= 0 && score <= 50) {
                        System.out.println("Well played but UnReachable..👌😓" );
                    } else if (score >= 50 && score <= 75) {
                        System.out.println("Woww it's a half century..👋👌👌" );
                    } else if (score >= 75 && score < 100) {
                        System.out.println("Brillaintly played..😍😃 ");
                    } else {
                        System.out.println("\"HURRAY!\" That a Century..💯❤️😎" );
                    }

                    System.out.println("Do you want to Play Again?(yes/no): ");
                    playAgain = scanner.nextLine().toLowerCase();
                }while (playAgain.equals("yes"));

                System.out.println("Thanks for Playing..🏏😇👌");

        }catch (InputMismatchException ex){
            System.out.println("Exception arises!\nEnter only Numbers."+ ex);
        }
    }
}

