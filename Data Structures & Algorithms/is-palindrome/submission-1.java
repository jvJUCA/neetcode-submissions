class Solution {
    public boolean isPalindrome(String s) {
        String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String inverted = new StringBuilder(cleaned).reverse().toString();

        for (int i = 0; i < cleaned.length(); i++){
            if(cleaned.charAt(i) != inverted.charAt(i)){
                return false;
            }
        }

        return true;
    }
}
