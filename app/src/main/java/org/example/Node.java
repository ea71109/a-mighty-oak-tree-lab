package org.example;

public class Node
{
    Squirrel data;
    public Node left;
    public Node right;

    public Node(Squirrel data)
    {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public Squirrel getData()
    {
        return this.data;
    }

    public void setLeft(Node leftChild)
    {
        this.left = leftChild;
    }

    public void setRight(Node rightChild)
    {
        this.right = rightChild;
    }
    public Node left()
    {
        return this.left;
    }

    public Node right()
    {
        return this.right;
    }
}

