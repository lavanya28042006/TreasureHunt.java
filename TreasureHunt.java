import java.util.Scanner;
public class TreasureHunt {
    public static void main(String[] args) {
        int health=100;
        int coin=0;
        boolean gameOver=false;
        Scanner sc=new Scanner(System.in);
        System.out.println("=======Treasure Hunt=======");
        System.out.println("You Start with"+ health +"Health and" + coin +"Coin\n.");
        while(!gameOver){
            System.out.println("Choose an action:");
            System.out.println("1.Fight a Monster(-20health,+10coins)");
            System.out.println("2.search for treasure (-10health,+20coins)");
            System.out.println("3.Rest (+15health,-5coins)");
            System.out.println("4.Check Status");
            System.out.println("5.Quit");
            System.out.println("Enter your choice(1-5):");
            int choice=sc.nextInt();
            if(choice==1) {
                health = health - 20;
                coin = coin + 10;
                System.out.println("You fight a monster! Health:" + health + " Coin:" + coin);
            }
            else if(choice==2) {
                health = health - 10;
                coin = coin + 20;
                System.out.println("You Searching for Treasure! Health:" + health + " Coin:" + coin);
            }
            else if(choice==3) {
                health = health + 15;
                coin = coin + 5;
                System.out.println("You Resting for Treasure! Health:" + health + " Coin:" + coin);
            }
            else if(choice==4) {
                System.out.println("Status Health:" + health + " Coin:" + coin);
            }
            else if(choice==5) {
                System.out.println("You End with your Adventure " + coin + "coins!");
                System.out.println("You Quit the Treasure Hunt");
                gameOver = true;
            }
            else{
                System.out.println("Invalid choice");
            }
            if(!gameOver){
                if(coin>=100){
                    System.out.println("You Won!");
                    gameOver = true;
                }
                else if(health<=0){
                    System.out.println("You lost!");
                    gameOver = true;
                }
            }
            System.out.println();
        }
        sc.close();
    }
}