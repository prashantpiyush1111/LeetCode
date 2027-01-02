class Solution {
    public String kthDistinct(String[] arr, int k) {
        java.util.Map<String, Integer> freq = new java.util.HashMap<>();
        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }
        for (String s : arr) {
            if (freq.get(s) == 1) {
                k--;
                if (k == 0) return s;
            }
        }
        return "";
    }
}