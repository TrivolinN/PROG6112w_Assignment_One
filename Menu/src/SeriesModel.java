// Declaring variables from the practical 1.2
public class SeriesModel {
    private String Seriesid;
    private String SeriesName;
    private String SeriesAge;
    private String SeriesNumberOfEpisodes;

    // Using constructors to hold the declared variables and stores details inside the seriesmodel object
    public SeriesModel(String seriesid, String seriesName, String seriesAge, String seriesNumberOfEpisodes) {
        this.Seriesid = seriesid;
        this.SeriesName = seriesName;
        this.SeriesAge = seriesAge;
        this.SeriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

//Here i used getters and setters which i learnt from ( Bro code,2024)
    public String getSeriesid() {
        return Seriesid;
    }

    public void setSeriesid(String seriesid) {
        this.Seriesid = seriesid;
    }

    public String getSeriesName() {
        return SeriesName;
    }

    public void setSeriesName(String seriesName) {
        this.SeriesName = seriesName;
    }

    public String getSeriesAge() {
        return SeriesAge;
    }

    public void setSeriesAge(String seriesAge) {
        this.SeriesAge = seriesAge;
    }

    public String getSeriesNumberOfEpisodes() {
        return SeriesNumberOfEpisodes;
    }

    public void setSeriesNumberOfEpisodes(String seriesNumberOfEpisodes) {
        this.SeriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

    // Method to display the captured series
    @Override
    public String toString() {
        return "Series ID: " + Seriesid +
                "\nName: " + SeriesName +
                "\nAge Restriction: " + SeriesAge +
                "\nNumber of Episodes: " + SeriesNumberOfEpisodes;
    }
}
