import java.util.Scanner;



public class Menu {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);//i Created a scanner for user input for options 1 to 6
        System.out.println("LATEST SERIES - 2025");// Title from example screenshot
        System.out.println("************************");
        Series seriesManager = new Series();//Created series class to manage menu operations

        System.out.println("Enter 1 to launch menu or any other key to exit :");
        String input = scanner.nextLine();
//For this section i decided to use enhanced switches for neater code which i learnt from  (Bro Code,2024)
        switch (input){
            case "1" ->{// Menu options from example screenshot

                String choice = "";
                // loop so that menu shows again after each action
                while (!choice.equals("6")) {
                    System.out.println("Please select  one of the following menu items ");
                    System.out.println("(1) Capture a new series ");
                    System.out.println("(2) Search for a new series ");
                    System.out.println("(3) Update series age restriction ");
                    System.out.println("(4) Delete a series ");
                    System.out.println("(5) Print report series - 2025");
                    System.out.println("(6) Exit application");

                    choice = scanner.nextLine();

                    switch (choice){// reused enhanced switches for menu management
                        case "1" -> seriesManager.CaptureSeries();
                        case "2" -> seriesManager.SearchSeries();
                        case "3" -> seriesManager.UpdateSeries();
                        case "4" -> seriesManager.DeleteSeries();
                        case "5" -> seriesManager.SeriesReport();
                        case "6" -> seriesManager.ExitSeriesApplication();
                        default -> System.out.println("Invalid option, try again!");
                    }
                }
            }
            default -> {// Default case if user does not press 1 at the beginning
                System.out.println("Exiting");
                break;// break if user doesnt press 0
            }
        }
        scanner.close();
    }// REFERENCE LIST
//Bro Code ,2024. Java ENHANCED SWITCHES are easy.[video online] Available at <https://www.youtube.com/watch?v=6q2JKiynteM&t=4s> [Accessed 1 September 2025].
// Bro Code, 2024. Learn Java ARRAYLISTS in 9 minutes! 📃. [video online] Available at <https://www.youtube.com/watch?v=wsTSREgCE5E> [ Accessed 1 September 2025].
// Bro Code, 2024. Learn GETTERS and SETTERS in 10 mintues. [video online] Available at <https://www.youtube.com/watch?v=OjrR_C_UPjc&t=198> [ Accessed 1 September 2025].
// Mintype, 2023. Enhanced For Loops in JAVA. [video online] Available at <https://www.youtube.com/watch?v=UWPvgPdBCQE> [ Accessed 1 September 2025 ].
}
