package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NodeTest
{
    @Test
    public void creatingNodeTest()
    {
        Squirrel cheeks = new Squirrel("Cheeks");
        Node cheeksNode = new Node(cheeks);
        assertEquals("Cheeks", cheeksNode.data.getName());
    }

    @Test
    public void checkingLeftChild()
    {
        Squirrel cheeks = new Squirrel("Cheeks");
        Node cheeksNode = new Node(cheeks);

        Squirrel bob = new Squirrel("Bob");
        Node bobNode = new Node(bob);

        cheeksNode.setLeft(bobNode);

        assertEquals("Bob", cheeksNode.left.data.getName());
    }

    @Test
    public void checkingRightChild()
    {
        Squirrel cheeks = new Squirrel("Cheeks");
        Node cheeksNode = new Node(cheeks);

        Squirrel kevin = new Squirrel("Kevin");
        Node kevinNode = new Node(kevin);

        cheeksNode.setRight(kevinNode);

        assertEquals("Kevin", cheeksNode.right.data.getName());
    }

    @Test
    public void traversingThroughNodesTest()
    {
        Squirrel cheeks = new Squirrel("Cheeks");
        Node cheeksNode = new Node(cheeks);

        Squirrel kevin = new Squirrel("Kevin");
        Node kevinNode = new Node(kevin);

        Squirrel bob = new Squirrel("Bob");
        Node bobNode = new Node(bob);

        cheeksNode.setLeft(kevinNode);
        kevinNode.setRight(bobNode);

        assertEquals("Bob", cheeksNode.left.right.data.getName());
    }

}
