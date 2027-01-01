class Solution {
    public List<Integer> partitionLabels(String s) {
        HashMap<Character, int[]> map = new HashMap<>();
        int n = s.length();
        for(int i = 0; i < n; i++) {
            if(map.get(s.charAt(i)) != null) {
                int[] arr = map.get(s.charAt(i));
                arr[1] = i;
                map.put(s.charAt(i), arr);
            } else {
                int[] arr = new int[]{i, i};
                map.put(s.charAt(i), arr);
            }
        }

        int start = 0, end = map.get(s.charAt(start))[1];
        int i = 0;
        List<Integer> list = new ArrayList<>();

        while(i < n) {
            end = Math.max(map.get(s.charAt(i))[1], end);
            if(i == end) {
                list.add(end - start + 1);
                start = end + 1;
            }
            i++;
        }

        return list;
    }
}
