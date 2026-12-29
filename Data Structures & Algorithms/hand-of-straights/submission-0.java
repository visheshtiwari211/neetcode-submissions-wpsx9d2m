class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        if (n % groupSize != 0) {
            return false;
        }

        // Count the frequency of each card
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int card : hand) {
            map.put(card, map.getOrDefault(card, 0) + 1);
        }

        // Sort so we always process the smallest available card first
        Arrays.sort(hand);

        for (int card : hand) {
            // If this card has already been used up in previous groups, skip it
            if (map.get(card) == 0) {
                continue;
            }

            // Try to form a group starting from 'card'
            for (int i = 0; i < groupSize; i++) {
                int currentCard = card + i;
                int count = map.getOrDefault(currentCard, 0);
                
                if (count == 0) {
                    return false; // Missing a required consecutive card
                }
                
                map.put(currentCard, count - 1);
            }
        }

        return true;
    }
}
