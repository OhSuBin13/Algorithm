
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Solution {
    private static final int[] DR = { -1, 1, 0, 0 };
    private static final int[] DC = { 0, 0, -1, 1 };

    public int solution(String[] storage, String[] requests) {
        int n = storage.length;
        int m = storage[0].length();

        // 상하좌우에 1칸씩 외부 빈 공간 추가
        char[][] grid = new char[n + 2][m + 2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i + 1][j + 1] = storage[i].charAt(j);
            }
        }

        int remaining = n * m;

        for (String req : requests) {
            if (remaining == 0)
                break;

            char target = req.charAt(0);
            if (req.length() == 2) {
                remaining -= removeByCrane(grid, n, m, target);
            } else {
                remaining -= removeByForklift(grid, n, m, target);
            }
        }
        return remaining;
    }

    private int removeByForklift(char[][] grid, int n, int m, char target) {
        boolean[][] visited = new boolean[n + 2][m + 2];
        Queue<int[]> queue = new ArrayDeque<>();
        List<int[]> toRemove = new ArrayList<>();

        queue.offer(new int[] { 0, 0 });
        visited[0][0] = true;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int r = cur[0];
            int c = cur[1];

            for (int d = 0; d < 4; d++) {
                int nr = r + DR[d];
                int nc = c + DC[d];

                if (nr < 0 || nr >= n + 2 || nc < 0 || nc >= m + 2 || visited[nr][nc])
                    continue;

                visited[nr][nc] = true;

                if (grid[nr][nc] == 0) {
                    queue.offer(new int[] { nr, nc });
                } else if (grid[nr][nc] == target) {
                    toRemove.add(new int[] { nr, nc });
                }
            }
        }

        for (int[] pos : toRemove) {
            grid[pos[0]][pos[1]] = 0;
        }

        return toRemove.size();
    }

    private int removeByCrane(char[][] grid, int n, int m, char target) {
        int removed = 0;
        for (int r = 1; r <= n; r++) {
            for (int c = 1; c <= m; c++) {
                if (grid[r][c] == target) {
                    grid[r][c] = 0;
                    removed++;
                }
            }
        }
        return removed;
    }
}
