package jeu.Tests;


public class RunTests{
    public static void main(String[] args){
        GridTest.runTests();
        BatailleNavaleTest.runTests();
        PlayerTest.runTests();
        ShipTest.runTests();
        IteratorTest.runTests();
        System.out.println("All tests passed");
    }
}
