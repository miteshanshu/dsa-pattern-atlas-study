class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int low = 0, high = letters.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (letters[middle] > target) high = middle;
            else low = middle + 1;
        }
        return letters[low == letters.length ? 0 : low];
    }
}
