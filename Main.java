public class Main
{
    public static void main(String[] args)
    {
        GameEngine engine = new GameEngine();
        System.out.println(engine.repeat("=", 72));
        System.out.println("                    RACE TOURNAMENT SIMULATOR");
        System.out.println(engine.repeat("=", 72));
        engine.startTournament();
    }
}
