package startPrograms;

public class Star4 {
    public static void main(String[] args) {
        //Print Square of Stars (n x n Stars)
        int n=4;
        for(int i=0;i<=n;i++){ //rows
            for(int j=0;j<=n;j++){  //column
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
