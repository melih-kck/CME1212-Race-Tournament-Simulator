public class Car
{
    public int id;
    public String name;
    public int performanceScore;
    public String type;

    public Car(int id, String name, int score, String type)
    {
        this.id = id;
        this.name = name;
        this.performanceScore = score;
        this.type = type;
    }

    public Car(int id, String name, int power, int control, int speed, String type)
    {
        this.id = id;
        this.name = name;
        this.performanceScore = power + control + speed;
        this.type = type;
    }
}
