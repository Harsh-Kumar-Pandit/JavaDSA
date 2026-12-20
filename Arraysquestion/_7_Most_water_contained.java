public class _7_Most_water_contained {
    public static void main(String[] args) {
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }
    public static int maxArea(int[] height) {
        int w1 = 0;
        int w2 = height.length - 1;
        int maxContainer = 0;

        while (w1 < w2) {
            int minofheight = Math.min(height[w1], height[w2]);
            int containerArea = minofheight * (w2 - w1);
            maxContainer = Math.max(maxContainer, containerArea);
            if (height[w1] > height[w2]) {
                w2--;
            } else {
                w1++;
            }
        }
        return maxContainer;
    }
}
