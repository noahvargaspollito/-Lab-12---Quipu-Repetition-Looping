/********************************************
*	AUTHOR:	Noy Noita(h) {Noah Vargas Polo}
* COLLABORATORS: NONE BOIIIIIIIII NO COLLABORATORS BOYYYIIIIIYYYUH
*	LAST MODIFIED:	TODAY BOI
********************************************/

/********************************************
*	Quipu
*********************************************
*	PROGRAM DESCRIPTION:
*	A user will enter a number between 0 and 999 and this program will display the number as a quipu.
*********************************************
*	ALGORITHM:
*	
*********************************************/

import java.util.Scanner;
public class Main
{
  public static Scanner user = new Scanner(System.in);
  public static Scanner key = new Scanner(System.in);

  public static int hundreds;
  public static int tens;
  public static int ones;

  public static boolean keepAsking;

  public static void main(String[] args)
  {
    /***** DECLARATION SECTION *****/
    String yesNo;
    int number;
    /***** INITIALIZATION SECTION *****/
    number = 0;
    yesNo = "Yes";


    /***** INTRO SECTION *****/
    

    /***** INPUT SECTION *****/
    

    /***** PROCESSING SECTION *****/




    /***** Code Sequence *****/
    System.out.println("Hello! This program turns any whole number between 0 and 999 into a digital Quipu.\n");
    keepAsking = true;
    while (keepAsking) {
      System.out.println("Please enter a number between 0 and 999:");
      number = user.nextInt();

      while (number > 999 || number < 0) {
        System.out.println("Please enter a number between 0 and 999:");
        number = user.nextInt();
      }


      user.nextLine();

     // gets values and numbers
      getValues(number);
      System.out.println("Hundreds: " + hundreds);
      System.out.println("Tens: " + tens);
      System.out.println("Ones: " + ones);

      //====================Quipu Making============================
      int lineWidth = 30;
      UtilityBelt.printCentered(lineWidth, "--- MY DIGITAL QUIPU ---");
      UtilityBelt.printCentered(lineWidth, "_");
      printQiupu(lineWidth, hundreds, tens, ones);


      while (true) {
        System.out.println("Do you want to make another? Y/Yes/N/No");
        yesNo = user.nextLine().trim();

        if (yesNo.equalsIgnoreCase("N") || yesNo.equalsIgnoreCase("No")) {
          System.out.println("Okay, Goodbye ;D");
          keepAsking = false;
          break;
        }

        if (yesNo.equalsIgnoreCase("Y") || yesNo.equalsIgnoreCase("Yes")) {

          break; // Breaks this inner loop, sending user straight back to the top of the main loop
        }

        // If it isn't Yes or No, this executes and the validation loop repeats
        System.out.println("ERROR: Please type a valid input.");
      }
    }

  }

  /***** STATIC METHODS *****/
  public static void getValues(int num){
    hundreds = num / 100;
    tens = (num / 10) % 10;
    ones = num % 10;
  }
  public static void printQiupu(int lineWidth, int hundreds, int tens, int ones){

    for (int i=0; i<hundreds; i++){
      UtilityBelt.printCentered(lineWidth, "*");
    }
    UtilityBelt.printCentered(lineWidth,"-" );
    for (int i =0; i<tens; i++){
      UtilityBelt.printCentered(lineWidth, "*");
    }
    UtilityBelt.printCentered(lineWidth,"-" );
    for (int i =0; i<ones; i++){
      UtilityBelt.printCentered(lineWidth, "*");
    }
    UtilityBelt.printCentered(lineWidth,"-" );
  }







}