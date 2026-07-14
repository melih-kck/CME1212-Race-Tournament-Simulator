public class SingleLinkedListCar
{
    public NodeCar head;

    public void insertSorted(Car car)
    {
        NodeCar newNode = new NodeCar(car);
        if (head == null || head.data.performanceScore > car.performanceScore ||
                (head.data.performanceScore == car.performanceScore && head.data.id > car.id))
        {
            newNode.next = head;
            head = newNode;
            return;
        }

        NodeCar currNode = head;
        while (currNode.next != null &&
                (currNode.next.data.performanceScore < car.performanceScore ||
                        (currNode.next.data.performanceScore == car.performanceScore
                                && currNode.next.data.id < car.id)))
        {
            currNode = currNode.next;
        }
        newNode.next = currNode.next;
        currNode.next = newNode;
    }

    public int getSize()
    {
        int count = 0;
        NodeCar curr = head;
        while (curr != null)
        {
            count++;
            curr = curr.next;
        }
        return count;
    }

    public Car getAt(int index)
    {
        NodeCar curr = head;
        for (int i = 0; i < index; i++)
        {
            if (curr != null) curr = curr.next;
        }
        if (curr != null)
        {
            return curr.data;
        } else
        {
            return null;
        }
    }

    public Car getById(int id)
    {
        NodeCar curr = head;
        while (curr != null)
        {
            if (curr.data.id == id) return curr.data;
            curr = curr.next;
        }
        return null;
    }

    public void removeById(int id)
    {
        if (head == null) return;
        if (head.data.id == id)
        {
            head = head.next;
            return;
        }
        NodeCar currNode = head;
        while (currNode.next != null && currNode.next.data.id != id)
        {
            currNode = currNode.next;
        }
        if (currNode.next != null) currNode.next = currNode.next.next;
    }
}