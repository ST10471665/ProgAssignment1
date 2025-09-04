
package programmingassignment1;


public class ProgrammingAssignment1 {

 public String seriesId;
    public String seriesName;
    public int seriesAge;
    public int seriesNumberOfEpisodes;

    public ProgrammingAssignment1 (String seriesId, String seriesName, int seriesAge, int seriesNumberOfEpisodes) {
        this.seriesId = seriesId;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

    @Override
    public String toString() {
        return "Series ID: " + seriesId +
               "\nName: " + seriesName +
               "\nAge Restriction: " + seriesAge +
               "\nEpisodes: " + seriesNumberOfEpisodes;
    }
}
