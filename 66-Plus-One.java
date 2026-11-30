class Solution {
    public int[] plusOne(int[] digits) {
         for (int i = digits.length - 1; i >= 0; i--) {

        if (digits[i] < 9) {
            digits[i]++;
            return digits;  // No carry needed
        }

        digits[i] = 0;  // Set 9 to 0 and continue (carry)
    }

    // If all digits were 9
    int[] newArray = new int[digits.length + 1];
    newArray[0] = 1;
    return newArray;
    }
}