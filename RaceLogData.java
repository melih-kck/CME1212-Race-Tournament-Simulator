public class RaceLogData
{
    public String title;
    public String trackName;
    public String matchup;

    public String c1Name;
    public int c1FinalScore;
    public int c1Iterations;

    public String c2Name;
    public int c2FinalScore;
    public int c2Iterations;

    public String winner;

    public SingleLinkedListStep historyList;

    public RaceLogData()
    {
        historyList = new SingleLinkedListStep();
    }
}