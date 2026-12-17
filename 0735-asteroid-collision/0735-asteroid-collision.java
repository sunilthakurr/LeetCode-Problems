class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        return solve(asteroids);
    }

    // + +
    // + -
    // - -
    // - +

    private int[] solve(int[] asteroids) {
        
        Stack<Integer> st = new Stack<>();

        for (int asteroid: asteroids) {
            if (st.isEmpty()) {
                st.add(asteroid);
            }
            else {
                // + +
                if (st.peek() > 0 && asteroid > 0) {
                    st.add(asteroid);
                }
                // + -
                else if (st.peek() > 0 && asteroid < 0) {
                    int temp = -1 * asteroid;
                    while (!st.isEmpty() && temp > st.peek() && st.peek() > 0) {
                        st.pop();
                    }
                    if (!st.isEmpty() && st.peek() == temp) {
                        st.pop();
                    } else if(st.isEmpty() || st.peek() < 0) {
                        st.add(asteroid);
                    }
                }
                // - -
                else if (st.peek() < 0 && asteroid < 0) {
                    st.add(asteroid);
                }
                // - +
                else {
                    st.add(asteroid);
                }
            }
        }
        int size = st.size();
        int[] res = new int[size];

        for (int i = size - 1; i >= 0; i--) {
            res[i] = st.pop();
        }
        return res;
    }
}