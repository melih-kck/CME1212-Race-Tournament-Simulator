public class SingleLinkedListLog
{
    public NodeLog head;

    public void insert(RaceLogData log)
    {
        NodeLog newNode = new NodeLog(log);
        if (head == null)
        {
            head = newNode;
        } else
        {
            NodeLog currNode = head;
            while (currNode.next != null) currNode = currNode.next;
            currNode.next = newNode;
        }
    }
}