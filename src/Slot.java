import java.util.Random;
public class Slot {

public String[] spinRow(){
    String[] symbols = {  "+",  "*",  "/",  "º"};
    String[] row = new String[3];
    Random rd = new Random();

    //System.out.println(symbols[rd.nextInt(symbols.length)]);
    
    for (int i = 0; i < 3; i++) {
        row[i] = symbols[rd.nextInt(symbols.length)];
    }
    

    return row;
 }
// for every string in my string array I'm gonna join them with a bar
 static void printRow(String[] row){
    System.out.println("*************************************");
    System.out.println(" " + String.join(" | " , row));
    System.out.println("*************************************");
 }


       //Get Payout
 static int getPayout(String[] ro, int bet){

    if (ro[0].equals(ro[1]) && ro[1].equals(ro[2]) ) {
        return switch(ro[0]){
            case "+" -> bet * 3;
            case "*" -> bet * 4;
            case "/" -> bet * 5;
            case "º" -> bet * 10;
            default -> 0;
        };
        
    }

    else if (ro[0].equals(ro[1])) {
          return switch(ro[0]){
            case "+" -> bet * 2;
            case "*" -> bet * 3;
            case "/" -> bet * 4;
            case "º" -> bet * 7;
            default -> 0;
        };
    }

       else if (ro[1].equals(ro[2])) {
          return switch(ro[1]){ //we need to check one of them so we don't put 0
            case "+" -> bet * 2;
            case "*" -> bet * 3;
            case "/" -> bet * 4;
            case "º" -> bet * 7;
            default -> 0;
        };
    }
    return 0;
 }
}
