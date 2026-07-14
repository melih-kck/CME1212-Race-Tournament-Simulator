public final class DoubleLinkedListTrack
{
    public NodeUnit head;
    public NodeUnit tail;

    public DoubleLinkedListTrack()
    {
        buildTrack();
    }

    public void buildTrack()
    {
        head = null;
        tail = null;

        for (int i = 1; i <= 50; i++)
        {
            NodeUnit newNode = new NodeUnit(i);
            if (head == null)
            {
                head = newNode;
                tail = newNode;
            } else
            {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int trapsSet = 0;
        while (trapsSet < 1)
        {
            int target = (int)(Math.random() * 48) + 2;
            NodeUnit n = getUnit(target);
            if (!n.isResetTrap && n.teleportValue == 0)
            {
                n.isResetTrap = true;
                trapsSet++;
            }
        }

        int teleportsSet = 0;
        while (teleportsSet < 10)
        {
            int target = (int)(Math.random() * 48) + 2;
            NodeUnit n = getUnit(target);
            if (!n.isResetTrap && n.teleportValue == 0)
            {
                int val = (int)(Math.random() * 5) + 1;
                if (Math.random() < 0.5) val = -val;
                n.teleportValue = val;
                teleportsSet++;
            }
        }
    }

    public NodeUnit getUnit(int number)
    {
        NodeUnit curr = head;
        while (curr != null)
        {
            if (curr.unitNumber == number) return curr;
            curr = curr.next;
        }
        return null;
    }
}
