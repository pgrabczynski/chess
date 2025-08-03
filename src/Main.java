import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    enum figure {PAWN, BISHOP, ROOK, KNIGHT, KING, QUEEN,}

    static figure[][] chessboard = new figure[8][8];

    /*
    { R KN B Q K B KN R }
      P P  P P P P P  P




      P P  P P P P P  P
      R KN B Q K B KN R
     }
    */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        chessboard[0][0] = figure.ROOK;
        chessboard[0][1] = figure.KNIGHT;
        chessboard[0][2] = figure.BISHOP;
        chessboard[0][3] = figure.QUEEN;
        chessboard[0][4] = figure.KING;
        chessboard[0][5] = figure.BISHOP;
        chessboard[0][6] = figure.KNIGHT;
        chessboard[0][7] = figure.ROOK;
        chessboard[1][0] = figure.PAWN;
        chessboard[1][1] = figure.PAWN;
        chessboard[1][2] = figure.PAWN;
        chessboard[1][3] = figure.PAWN;
        chessboard[1][4] = figure.PAWN;
        chessboard[1][5] = figure.PAWN;
        chessboard[1][6] = figure.PAWN;
        chessboard[1][7] = figure.PAWN;


        chessboard[6][0] = figure.PAWN;
        chessboard[6][1] = figure.PAWN;
        chessboard[6][2] = figure.PAWN;
        chessboard[6][3] = figure.PAWN;
        chessboard[6][4] = figure.PAWN;
        chessboard[6][5] = figure.PAWN;
        chessboard[6][6] = figure.PAWN;
        chessboard[6][7] = figure.PAWN;
        chessboard[7][0] = figure.ROOK;
        chessboard[7][1] = figure.KNIGHT;
        chessboard[7][2] = figure.BISHOP;
        chessboard[7][3] = figure.QUEEN;
        chessboard[7][4] = figure.KING;
        chessboard[7][5] = figure.BISHOP;
        chessboard[7][6] = figure.KNIGHT;
        chessboard[7][7] = figure.ROOK;


        System.out.print("  A  "+ "B  "+ "C  "+ "D  "+ "E  "+ "F  "+ "G  "+ "H ");
        System.out.println();
         for(int i=0;i<chessboard[7].length;i++){
             System.out.print(i+1+" ");

             for(int j=0; j<chessboard.length;j++){
                 if (chessboard[i][j] == null){
                     System.out.print("   ");
                 }
                 else {
                     System.out.print(chessboard[i][j].toString().substring(0, 2) + " ");
                 }

             }
                System.out.println();
         }
        System.out.print("  A  "+ "B  "+ "C  "+ "D  "+ "E  "+ "F  "+ "G  "+ "H ");


         String piece = sc.nextLine();
        int numberBoard=(int) piece.charAt(0)-'0';
        int letterBoard=(int) piece.toUpperCase().charAt(1)-'A';
        int indexBoard1 = numberBoard-1;
        int indexBoard2 = letterBoard;
        System.out.println(numberBoard);

        System.out.println(indexBoard1 + " " + indexBoard2);



    }
}

