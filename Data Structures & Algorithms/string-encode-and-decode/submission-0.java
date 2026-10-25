class Solution {

    public String encode(List<String> strs) {
                  StringBuilder encoded = new StringBuilder();
        for (String s : strs) {
            // Append the length of the string followed by a delimiter ":" and then the string itself
            encoded.append(s.length()).append(":").append(s);
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
 List<String> decoded = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            // Find the index of the delimiter ":"
            int delimiterIndex = str.indexOf(":", i);
            // Get the length of the next string
            int length = Integer.parseInt(str.substring(i, delimiterIndex));
            // Extract the actual string using the length
            String word = str.substring(delimiterIndex + 1, delimiterIndex + 1 + length);
            // Add the string to the decoded list
            decoded.add(word);
            // Move the pointer to the next string's length
            i = delimiterIndex + 1 + length;
        }

        return decoded;
    }
}
