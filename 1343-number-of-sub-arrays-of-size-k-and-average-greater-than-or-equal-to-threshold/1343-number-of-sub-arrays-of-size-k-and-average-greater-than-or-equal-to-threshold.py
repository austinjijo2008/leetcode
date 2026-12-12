class Solution(object):
    def numOfSubarrays(self, arr, k, threshold):
        target_sum = threshold * k
        window_sum = sum(arr[:k])
        count = 1 if window_sum >= target_sum else 0

        for i in range(k, len(arr)):
            window_sum += arr[i] - arr[i - k]
            if window_sum >= target_sum:
                count += 1

        return count
        