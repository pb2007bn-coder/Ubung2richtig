package h2;

public class H2_main {
    
    public static void main(String[] args) {
		    int i = 50;
        int j = 5;
        int k = 60;
		    int max = 100;
        int min = 0;

        max = i;
        if (j > i) {
          max = j; 
          if (k>j) {
            max = k;
          } 
        } else if (k>i) {
            max = k;
        }

         min = i;
        if (j < i) {
          min = j; 
          if (k<j) {
            min = k;
          } 
        } else if (k<i) {
            min = k;
        }

        System.out.println(min);
        System.out.println(max);
	}

}
