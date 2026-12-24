import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        if(args.length<1){
            System.out.println("plz provide value of N for cammond line ");

            return ;
        }
        int N = Integer.parseInt(args[0]);
        int matrix1[][] = new int[N][N];
        int matrix2[][] = new int[N][N];
        int SumMatrix[][] = new int[N][N];

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value for matrix1 (size"+N+"x"+N+"):");
        for (int i=0;i<N;i++){
            for (int j=0;j<N;j++){
                matrix1[i][j]=sc.nextInt();
            }

        }
        System.out.println("enter the value for matrix2 (size"+N+"x"+N+"):");
        for (int i=0;i<N;i++){
            for (int j=0;j<N;j++){
                matrix2[i][j]=sc.nextInt();
            }

        }
        for (int i=0;i<N;i++) {
            for (int j = 0; j < N; j++) {
                SumMatrix[i][j] = matrix1[i][j] + matrix2[i][j];
                System.out.println(SumMatrix[i][j]);
            }
        }



    }
}