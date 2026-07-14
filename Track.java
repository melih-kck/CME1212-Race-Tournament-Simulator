public class Track
{
    public int id;
    public String name;
    public String type;
    public int difficulty;
    public int boost;

    public Track(int id, String name, String type, int boost)
    {
        this.id = id;
        this.name = name;
        this.type = type;
        this.difficulty = 0;
        this.boost = boost;
    }

    public Track(int id, String name, String type, int difficulty, int boost)
    {
        this.id = id;
        this.name = name;
        this.type = type;
        this.difficulty = difficulty;
        this.boost = boost;
    }
}
