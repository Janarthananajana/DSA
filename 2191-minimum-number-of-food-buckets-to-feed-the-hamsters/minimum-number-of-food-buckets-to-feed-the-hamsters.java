class Solution {
    public int minimumBuckets(String hamsters) {
        int count = 0;
        char[] arr = hamsters.toCharArray();

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 'H') {

                // Check whether left side already has a bucket
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Try placing a bucket on the right side
                if (i + 1 < arr.length && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                }

                // Otherwise, try placing a bucket on the left side
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                }

                // No empty position available
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}