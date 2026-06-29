public class FootballTeamHeightStatistics {
    private static int[] generateHeights() {
        int[] heights = new int[11];
        for (int i = 0; i < heights.length; i++) {
            heights[i] = 150 + (int) (Math.random() * 101);
        }
        return heights;
    }

    private static int sumOfHeights(int[] heights) {
        int sum = 0;
        for (int height : heights) {
            sum += height;
        }
        return sum;
    }

    private static double meanHeight(int[] heights) {
        return (double) sumOfHeights(heights) / heights.length;
    }

    private static int shortestHeight(int[] heights) {
        int shortest = heights[0];
        for (int height : heights) {
            if (height < shortest) {
                shortest = height;
            }
        }
        return shortest;
    }

    private static int tallestHeight(int[] heights) {
        int tallest = heights[0];
        for (int height : heights) {
            if (height > tallest) {
                tallest = height;
            }
        }
        return tallest;
    }

    public static void main(String[] args) {
        int[] heights = generateHeights();

        System.out.print("Player heights: ");
        for (int i = 0; i < heights.length; i++) {
            System.out.print(heights[i]);
            if (i < heights.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println("Shortest height: " + shortestHeight(heights));
        System.out.println("Tallest height: " + tallestHeight(heights));
        System.out.println("Mean height: " + meanHeight(heights));
    }
}
