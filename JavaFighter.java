package javafighter;

import java.util.Scanner;


interface moveset {
	public void attack(Player other);
//	public void defend();
	public void heal();
	public void levelUp();
}

class Player implements moveset {
	private void playerWait(double time) { // time in seconds
		try {
			Thread.sleep((int) (time*1000));
		}
		catch (InterruptedException error) { 
			System.out.println("\n\n\nsomething went wrong\n\n"); 
		}
	} 
	private int checker=0;
	private int playerLevel=1;
	private int baseDamage=10;
	private int baseHealing=25;
	private int xpCurrent=0;
	private int xpCap=10;
	private int maxSP=10;
	private int currentSP=maxSP;
	private int maxHP=100;
	private int currentHP=maxHP;
	private String Name;
	
	public Player(String Name) {
		this.Name=Name;
	}
	public String getName() {
		return Name;
	}
	
	public int getHP() {
		return currentHP;
	}
	public int getmaxHP() {
		return maxHP;
	}
	public void showHP() {
		System.out.println();
		System.out.println("HP: "+currentHP+"/"+maxHP);
		System.out.println();
	}
	public void loseHP(int lostHP) {
		currentHP-=lostHP;
		if(currentHP<=0) {
			System.out.println();
			System.out.println(Name+"'s HP: "+currentHP+"/"+maxHP);
			System.out.println(Name+" died.");
			for(int i=0;i<12;i++) {
				System.out.println();
				playerWait(0.4);
			}
			System.out.println("\t\t\t\t\t\t\t\t\t\t\tGame over.");
			for(int i=0;i<10;i++) {
				System.out.println();
				playerWait(0.2);
			}
			System.exit(0);
		}
	}
	
	public int getSP() {
		return currentSP;
	}
	public int getmaxSP() {
		return maxSP;
	}
	public void showSP() {
		System.out.println();
		System.out.println("SP: "+currentSP+"/"+maxSP);
		System.out.println();
	}
	
	public void showXP() {
		System.out.println();
		System.out.println("XP: "+xpCurrent+"/"+xpCap);
		if(xpCurrent>=xpCap) {
			System.out.println();
			System.out.println("You can level up!");
		}
		System.out.println();
	}
	
	public void showBase() {
		System.out.println("Current level: "+playerLevel);
		System.out.println("Base damage: "+baseDamage);
		System.out.println("Base healing: "+baseHealing);
	}
	
	
	public void newTurn() {
		System.out.println();
		System.out.println(Name+"'s turn. +10HP, +5SP");
		if((currentHP+10)>maxHP) {
			currentHP=maxHP;
		}
		else {
			currentHP+=10;	
		}
		if((currentSP+5)>maxSP) {
			currentSP=maxSP;
		}
		else {
			currentSP+=5;	
		}
	}
	
	
	public void levelUp() {
		xpCurrent=0;
		System.out.println();
		playerWait(0.25);
		System.out.println("levelling up..");
//		playerWait(0.5);
		maxHP+=25;
		currentHP=maxHP;
		showHP();
//		playerWait(0.5);
		maxSP+=5;
		currentSP=maxSP;
		showSP();
//		playerWait(1.5);
		playerLevel++;
		baseDamage+=(playerLevel-1)*5;
		baseHealing+=(playerLevel-1)*10;
		System.out.println("Level up complete! You are now level "+playerLevel+"!");
		System.out.println("Base damage is now: "+baseDamage);
		System.out.println("Base healing is now: "+baseHealing);
	}
	
	public void attack(Player other) {
		xpCurrent+=1;
		System.out.println();
		if(currentSP<10) {
			playerWait(1);
			System.out.println("You do not have enough SP to attack.");
			showSP();
		}
		else {
			playerWait(1);
			System.out.println("-10SP.");
//			currentSP-=10;
			showSP();
			playerWait(3);
			int totalDamage=baseDamage-10+((int) (Math.random()*(40+1+10)));
			System.out.println("Dealt "+totalDamage+" damage to "+other.getName());
			if(totalDamage>(baseDamage+30)) {
				System.out.println("Critical Hit!");
			}
			else if(totalDamage>(baseDamage+5)) {
				System.out.println("Normal Hit.");
			}
			else {
				System.out.println("Missed.");
			}
			playerWait(1.5);
			other.loseHP(totalDamage);
			System.out.println(other.getName()+"'s HP: "+other.currentHP+"/"+other.maxHP);
		}
	}
	public void heal() {
		if(baseHealing>(maxHP-currentHP) && checker!=0) { // mistake? condition: &&checker==0
			System.out.println();
			System.out.println("Base healing is "+baseHealing+", HP is "+currentHP+"/"+maxHP);
			System.out.println("Are you sure you want to proceed?");
			System.out.println("Run heal again to confirm.");
			checker++;
			System.out.println();
		}
		else {
			System.out.println();
			showHP();
			System.out.println("Healing..");
			playerWait(1);
			currentHP+=baseHealing;
			if(currentHP>maxHP) currentHP=maxHP;
			System.out.println("Healed!");
			showHP();
			checker=0;
		}
	}
}


public class JavaFighter {

	public static void main(String[] args) {
		System.out.println("Welcome to Java Fighter.\n\n");
		int check=0;
		Player p1 = null;
		Player p2 = null;
		Scanner player1=new Scanner(System.in);
		Scanner player2=new Scanner(System.in);
		do {
			System.out.println("For game rules, type \"rules\".");
			System.out.println("To start the game, type \"start\".");
			String startingInput=player1.nextLine();
			if(startingInput.matches("rules")) {
				System.out.println();
				System.out.println("Each of 2 players has their own HP and SP.");
				System.out.println("You begin with base stats: 100HP, 10SP.");
				System.out.println("Players alternate between turns. Player 1 begins by default.");
				System.out.println("In each turn, by default, HP increases by 10, and SP by 5.");
				System.out.println("In each turn you may use any of 3 moves: ");
				System.out.println("Attack (costs 10SP, +1XP): attack your opponent for some damage, based on your baseDamage stat");
				System.out.println("Defend (costs 5SP, +1XP): ignore for now");
				System.out.println("Heal (costs no SP, +3XP): increase your health based on your baseHealing stat");
				System.out.println("Upon reaching 10XP, your XP resets and you level up, increasing base stats.");
				System.out.println("Player who reaches <=0HP first loses.");
				System.out.println();
			}
			else if (startingInput.matches("start")) {
				System.out.println("\nGame start.");
				System.out.print("Player 1's name: ");
				p1=new Player(player1.nextLine());
				System.out.print("Player 2's name: ");
				p2=new Player(player2.nextLine());
				check++;
			}
			else {
				System.out.println("Invalid input. Game cancelled.");
				player1.close();
				player2.close();
				System.exit(0);
			}
		} while(check==0);
		System.out.println("\nInitializing round: "+p1.getName()+" vs "+p2.getName());
		System.out.println("\n\n\t\t\t\t\t\t\t\tGood Luck.\n\n");
		while(true) {
			p1.newTurn();
			check=0;
			do {
				System.out.println("Moves: Attack, Defend, Heal");
				System.out.println("Stat Checks: HP, SP, XP, stats");
				System.out.println("To end your turn: end");
				String command=player1.nextLine();
				if(command.matches("attack|defend|heal|hp|sp|xp|stats|end")) {
					// valid command
					switch(command.toLowerCase()) {
					case "end" -> check=1;
					case "attack" -> p1.attack(p2);
					case "defend" -> System.out.println("not available yet. try again.");
					case "heal" -> p1.heal();
					case "hp" -> p1.showHP();
					case "sp" -> p1.showSP();
					case "xp" -> p1.showXP();
					case"stats" -> p1.showBase();
					}
				}
				else {
					System.out.println("invalid input. try again.");
				}
			} while(check==0);
			
			p2.newTurn();
			check=0;
			do {
				System.out.println("Moves: Attack, Defend, Heal");
				System.out.println("Stat Checks: HP, SP, XP, stats");
				System.out.println("To end your turn: end");
				String command=player2.nextLine();
				if(command.matches("attack|defend|heal|hp|sp|xp|stats|end")) {
					// valid command
					switch(command.toLowerCase()) {
					case "end" -> check=1;
					case "attack" -> p2.attack(p1);
					case "defend" -> System.out.println("not available yet. try again.");
					case "heal" -> p2.heal();
					case "hp" -> p2.showHP();
					case "sp" -> p2.showSP();
					case "xp" -> p2.showXP();
					case"stats" -> p2.showBase();
					}
				}
				else {
					System.out.println("invalid input. try again.");
				}
			} while(check==0);
		
		}
	}

}
