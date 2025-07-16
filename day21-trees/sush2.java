public class sush2 {
   
  
  
        public static void main(String args[]) {
            int r = 4, c = 5;  // Number of rows and columns
            int count_j = 0;   // Counter for numbers
    
            // Loop through rows
            for (int i = 1; i <= r; i++) {
                // For odd rows (1st, 3rd, ...) print left to right
                if (i % 2 != 0) {
                    for (int j = 1; j <= c; j++) {
                        count_j++;  // Increment the number
                        System.out.print(count_j + " ");  // Print number
                    }
                } 
                // For even rows (2nd, 4th, ...) print right to left
                else {
                    for (int j = c; j >= 1; j--) {
                        count_j++;  // Increment the number
                        System.out.print(count_j + " ");  // Print number
                    }
                }
                System.out.println();  // Move to the next row after each row is completed
            }
        
    }
    
    }
    
    
    
