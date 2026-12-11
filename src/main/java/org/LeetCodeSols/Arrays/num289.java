package org.LeetCodeSols.Arrays;

/***
 * each cell's state during the scan has to encode both what it currently is and what it's about to become, since neighbors still need to read off the original board while cells around them are already getting updated in place
 * 0 and 1 keep their normal meaning of dead and alive, while 2 and 3 are introduced as transitional states, 2 for a live cell that's dying and 3 for a dead cell that's coming alive, so a neighbor check can still tell whether a cell started the round alive just by checking if its value is 1 or 2
 * liveNeighbors is recounted from scratch for every cell by walking all eight surrounding offsets and skipping the cell's own position, counting a neighbor whenever its value is 1 or 2 since both of those started the round alive
 * a live cell with fewer than two or more than three live neighbors gets marked 2 to die, and a dead cell with exactly three live neighbors gets marked 3 to come alive, anything else about the current cell is left untouched until the next pass
 * once every cell has been visited and assigned its transitional value based only on the original board, a second full pass collapses those markers down into the real 0s and 1s the board is supposed to end up holding
 */

public class num289 {
    public static void gameOfLife(int[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int liveNeighbors = 0;

                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) {
                            continue;
                        }

                        int nr = r + dr;
                        int nc = c + dc;

                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && (board[nr][nc] == 1 || board[nr][nc] == 2)) {
                            liveNeighbors++;
                        }
                    }
                }

                if (board[r][c] == 1 && (liveNeighbors < 2 || liveNeighbors > 3)) {
                    board[r][c] = 2;
                } else if (board[r][c] == 0 && liveNeighbors == 3) {
                    board[r][c] = 3;
                }
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 2) {
                    board[r][c] = 0;
                } else if (board[r][c] == 3) {
                    board[r][c] = 1;
                }
            }
        }
    }
}
