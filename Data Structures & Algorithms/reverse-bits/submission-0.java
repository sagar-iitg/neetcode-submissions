class Solution {
    public int reverseBits(int n) {
        int result = 0;
 for (int position = 31; position >= 0; position--) { // Loop 32 times
    int bit = n & 1;               // Extract the least significant bit
    result += (bit << position);   // Place the bit at the correct position
    n = n >>> 1;                   // Shift right to process the next bit
}
return result;
    }

}
