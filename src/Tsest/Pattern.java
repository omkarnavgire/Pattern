package Tsest;

public class Pattern {
    static void pattern1_15() {
        int num = 1;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(num+" ");
                num++;
            }
            System.out.println();
        }
    }

   public void patternexample(){
	   int n = 4;

   for (int i = 1; i <= 2 * n - 1; i++) {
       for (int j = 1; j <= 2 * n - 1; j++) {
           int top = i - 1;
           int left = j - 1;
           int bottom = (2 * n - 1) - i;
           int right = (2 * n - 1) - j;

           int min = Math.min(Math.min(top, bottom), Math.min(left, right));

           System.out.print((n - min) + " ");
       }
       System.out.println();
   }
}
   
	public static void main(String[] args) {
		Pattern p = new Pattern();
		p.pattern1_15();
		p.patternexample();
	}

}
