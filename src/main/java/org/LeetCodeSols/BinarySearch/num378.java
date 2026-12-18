package org.LeetCodeSols.BinarySearch;

/***
 * the binary search here runs over the range of possible values in the matrix rather than over indices, starting at the smallest value in the top left corner and the largest value in the bottom right corner
 * for a candidate mid value, countLessEqual tells us how many entries in the matrix are less than or equal to it, which is exactly the rank mid would have if it were dropped into the sorted order of all the entries
 * that count is found by walking a staircase through the matrix starting at the bottom left corner, since each row and column is already sorted in ascending order
 * if the current cell is within target, every cell above it in that column must also be within target, because columns only get smaller going up, so all of row + 1 of them get counted at once and the walk steps right to check the next column
 * if the current cell is bigger than target, stepping up to a smaller value in the same column is the only way to possibly still be within target
 * whenever countLessEqual comes back under k, mid is too small to have reached the kth smallest value yet, so left moves up to mid + 1
 * otherwise mid is large enough that at least k entries fall at or below it, so right can shrink down to mid without losing the answer
 * left and right converge on the smallest value whose count is at least k, which has to be a real entry in the matrix and therefore the kth smallest one
 */

public class num378 {
    public static int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int left = matrix[0][0];
        int right = matrix[n - 1][n - 1];

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (countLessEqual(matrix, mid) < k) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

    private static int countLessEqual(int[][] matrix, int target) {
        int n = matrix.length;
        int count = 0;
        int row = n - 1;
        int col = 0;

        while (row >= 0 && col < n) {
            if (matrix[row][col] <= target) {
                count += row + 1;
                col++;
            } else {
                row--;
            }
        }

        return count;
    }
}
