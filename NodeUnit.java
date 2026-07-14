public class NodeUnit
{
    public int unitNumber;
    public int teleportValue;
    public boolean isResetTrap;

    public NodeUnit next;
    public NodeUnit prev;

    public NodeUnit(int number)
    {
        this.unitNumber = number;
        this.teleportValue = 0;
        this.isResetTrap = false;
    }
}