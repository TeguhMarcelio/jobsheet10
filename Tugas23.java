import java.util.Scanner;
public class Tugas23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int survei [][] = new int[10][6], total, i, j;
        double rata;

        for(i=0; i<10; i++){
            System.out.println("Input survei responden ke-" + (i + 1));
            for (j=0; j<6; j++) {
                System.out.print("Pertanyaan ke-" + (j + 1) + " (1-5): ");
                survei[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nRata-rata nilai setiap responden:");
        for(i=0; i<10; i++){
            total = 0;
            for (j = 0; j < 6; j++) {
                total += survei[i][j];
            }
            rata = (double) total/6;
            System.out.println("Responden ke-" + (i + 1) + ": " + rata);
        }

        System.out.println("\nRata-rata nilai setiap pertanyaan:");
        for(j=0; j<6; j++){
            total = 0;
            for (i=0; i<10; i++) {
                total += survei[i][j];
            }
            rata = (double) total/10;
            System.out.println("Pertanyaan ke-" + (j + 1) + ": " + rata);
        }


        total = 0;
        for(i=0; i<10; i++){
            for (j = 0; j < 6; j++) {
                total += survei[i][j];
            }
        }
        rata = (double) total/60;
        System.out.println("\nRata-rata keseluruhan: " + rata);
        
        sc.close();
    }
}
