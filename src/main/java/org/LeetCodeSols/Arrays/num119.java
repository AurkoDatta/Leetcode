package org.LeetCodeSols.Arrays;

import java.util.ArrayList;
import java.util.List;

/***
 * row starts out holding just a single 1, which is exactly what the very first row looks like before any building happens
 * each pass of the outer loop with i grows row into the next row, building on top of whatever the previous pass already produced
 * the inner loop walks j backward from i - 1 down to 1, updating row[j] to be the sum of its current value and row[j - 1]
 * going backward is what makes this safe, since row[j] still needs the old value of row[j - 1] before that slot gets overwritten later in the same pass, and working from the right end guarantees every lower index is untouched when it's needed
 * row[0] never gets touched by that inner loop, since the leftmost entry of every row is always 1
 * once the inner loop finishes shifting everything over, a 1 gets appended onto the end, becoming the new rightmost entry and leaving row one element longer than before
 * after rowIndex passes through the outer loop, row has grown from its starting length of 1 up to rowIndex + 1 entries, holding the full row at that depth
 */

public class num119 {
    public static List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);

        for (int i = 1; i <= rowIndex; i++) {
            for (int j = i - 1; j > 0; j--) {
                row.set(j, row.get(j) + row.get(j - 1));
            }
            row.add(1);
        }

        return row;
    }
}
