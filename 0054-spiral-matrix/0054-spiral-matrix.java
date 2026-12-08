class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int n = matrix.length;      // how many rows are there
        int m = matrix[0].length;   // how many cols are there
        int row1 = 0, row2 = n - 1;
        int col1 = 0, col2 = m - 1;
        List<Integer> ls = new ArrayList<>();

        while (row1 <= row2 && col1 <= col2) {
            // Traverse right across top row
            for (int i = col1; i <= col2; i++) {
                ls.add(matrix[row1][i]);
            }
            row1++;

            // Traverse down along right column
            for (int i = row1; i <= row2; i++) {
                ls.add(matrix[i][col2]);
            }
            col2--;

            // Traverse left across bottom row (only if a row remains)
            if (row1 <= row2) {
                for (int i = col2; i >= col1; i--) {
                    ls.add(matrix[row2][i]);
                }
                row2--;
            }

            // Traverse up along left column (only if a column remains)
            if (col1 <= col2) {
                for (int i = row2; i >= row1; i--) {
                    ls.add(matrix[i][col1]);
                }
                col1++;
            }
        }
        return ls;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna