package com.mycompany.outlaw;

public class Outlaw {

    public static void main(String[] args) {
        displayGreetings();
        displayInfo();
    }
    static void displayGreetings(){
        System.out.println("Welcome to Baldur's Gate");
    }
    static void displayInfo(){
        System.out.println("Alucard once a demon kid, he was found floating on river. A family of four villagers took him and raised him. But the village was destroyed, amde him mad and it evolved him into a ghoul. as he grew up he kept evolving until his body was indestrutable and strenght unmatchable. But without someone to talk to he could'nt get his charisma up");
        displayCharacter();
        displayClass();
     
    }
    static void displayCharacter(){
        System.out.println("Alucard");
    }
    static void displayClass(){
        System.out.println("Necromancer");
    }
    static void displaySkills(){
        raiseDead();
        soulDrain();
        darkPrison();
        armyofThedamned();   
    }
    static void raiseDead(){
        System.out.println("Summon the dead when killed");
    }
    static void soulDrain(){
        System.out.println("steals life when grabbed");
    }
    static void darkPrison(){
        System.out.println("Summon an invisible wall around the enemy");
    }
    static void armyofThedamned(){
        System.out.println("Summons all of your collection of the dead");
    }

    
}
