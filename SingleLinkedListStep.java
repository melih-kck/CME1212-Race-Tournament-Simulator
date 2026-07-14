public class SingleLinkedListStep
{
    public NodeStep head;
    public NodeStep tail;

    public void insert(StepData stepLog)
    {
        NodeStep newNode = new NodeStep(stepLog);
        if (head == null)
        {
            head = newNode;
            tail = newNode;
        } else
        {
            tail.next = newNode;
            tail = newNode;
        }
    }
}