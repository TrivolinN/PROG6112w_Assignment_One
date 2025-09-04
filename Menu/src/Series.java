import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    // i decided to use arraylist instead of arrays so that theres no limit on the amount of
// series added to which i learnt using arraylists from (Bro code,2024)
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // 1 Capture feature prompt to let user input details which is stored in the arraylist
    public void CaptureSeries() {
        System.out.print("Enter Series ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Series Name: ");
        String name = scanner.nextLine();

        // Validate Age Restriction
        String age;
        while (true) {
            // Here i used a while loop so that the user uses only a number between 2- 18 to continue
            // From Question 1.3
            System.out.print("Enter Age Restriction (2 - 18): ");
            age = scanner.nextLine();

            try {
                int ageNum = Integer.parseInt(age);
                if (ageNum >= 2 && ageNum <= 18) {
                    break;
                } else {
                    System.out.println("Age must be between 2 and 18. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number for the age restriction.");
            }
        }

        System.out.print("Enter Number of Episodes: ");
        String episodes = scanner.nextLine();

        SeriesModel s = new SeriesModel(id, name, age, episodes);
        seriesList.add(s);
        System.out.println("Series captured successfully!\n");
    }

    // 2 Search feature ( only allows user to search existing series in the arraylist by
    // matching seriesid with an existing one created from option 1
    public void SearchSeries() {
        System.out.print("Enter Series ID to search: ");
        String id = scanner.nextLine();

// Here i used an enhanced for loop for neatness which i learnt from (Mintype,2023)
        for (SeriesModel s : seriesList) {
            if (s.getSeriesid().equalsIgnoreCase(id)) {
                System.out.println("Series found:\n" + s);
                return;
            }
        }
        System.out.println("No series found with ID " + id);
    }

    // 3 Update feature for age restriction
    public void UpdateSeries() {
        System.out.print("Enter Series ID to update: ");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.getSeriesid().equalsIgnoreCase(id)) {
                //Validate new age restiction
                String newAge;
                while (true) {
                    System.out.print("Enter New Age Restriction (2 - 18): ");
                    newAge = scanner.nextLine();

                    try {
                        int ageNum = Integer.parseInt(newAge);
                        if (ageNum >= 2 && ageNum <= 18) {
                            break;
                        } else {
                            System.out.println("Age must be between 2 and 18. Please try again.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number for the age restriction.");
                    }
                }

                s.setSeriesAge(newAge);
                System.out.println("Series age restriction updated successfully!");
                return;
            }
        }
        System.out.println("No series found with ID " + id);
    }

    // 4 Delete feature to delete series from the arraylist
    public void DeleteSeries() {
        System.out.print("Enter Series ID to delete: ");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.getSeriesid().equalsIgnoreCase(id)) {
                System.out.println("Series found:\n" + s);
                System.out.print("Are you sure you want to delete this series? (Y/N): ");
                String confirm = scanner.nextLine();

                if (confirm.equalsIgnoreCase("Y")) {
                    seriesList.remove(s);
                    System.out.println("Series deleted successfully.");
                } else {
                    System.out.println("Delete cancelled. Series was not removed.");
                }
                return;
            }
        }
        System.out.println("No series found with ID " + id);
    }

    // 5 Report feature to display series in the array list
    public void SeriesReport() {
        System.out.println("\n=== Series Report ===");
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            for (SeriesModel s : seriesList) {
                System.out.println(s + "\n----------------");
            }
        }
    }

    // 6. Exist program
    public void ExitSeriesApplication() {
        System.out.println("Exiting application bye bye");
        System.exit(0);
    }

    // Helper methods for Unit Testing

    // helper to add a series directly (used in unit tests)
    public void addSeriesForTest(String id, String name, String age, String episodes) {
        SeriesModel s = new SeriesModel(id, name, age, episodes);
        seriesList.add(s);
    }

    // helper to get series by id (used in unit tests)
    public SeriesModel getSeriesById(String id) {
        for (SeriesModel s : seriesList) {
            if (s.getSeriesid().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    // helper to update series age restriction by id (used in unit tests)
    public boolean updateSeriesAgeForTest(String id, String newAge) {
        for (SeriesModel s : seriesList) {
            if (s.getSeriesid().equalsIgnoreCase(id)) {
                s.setSeriesAge(newAge);
                return true;
            }
        }
        return false;
    }

    // helper to delete a series by id (used in unit tests)
    public boolean deleteSeriesForTest(String id) {
        for (SeriesModel s : seriesList) {
            if (s.getSeriesid().equalsIgnoreCase(id)) {
                seriesList.remove(s);
                return true;
            }
        }
        return false;
    }

    // helper to check valid age restriction (used in unit tests)
    public boolean isValidAge(String age) {
        try {
            int ageNum = Integer.parseInt(age);
            return ageNum >= 2 && ageNum <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
