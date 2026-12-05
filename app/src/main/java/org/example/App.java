package org.example;

public class App {
    public static void main(String[] args)
    {
        Squirrel cheeks = new Squirrel("Cheeks");
        Node nodeOne = new Node(cheeks);

        Squirrel bob = new Squirrel("Bob");
        Node nodeTwo = new Node(bob);

        Squirrel fluffyButt = new Squirrel("Fluffybutt");
        Node nodeThree = new Node(fluffyButt);

        nodeOne.setLeft(nodeTwo);
        nodeOne.setRight(nodeThree);

        Node retrievedLeft = nodeOne.left();
        Node retrievedRight = nodeOne.right();

        System.out.println("Left Child of " + nodeOne.getData().getName() + ": " + retrievedLeft.getData().getName());
        System.out.println("Right Child of " + nodeOne.getData().getName() + ": " + retrievedRight.getData().getName());
    }
}
