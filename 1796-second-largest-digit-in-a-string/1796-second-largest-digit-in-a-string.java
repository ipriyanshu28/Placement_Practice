class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int seclargest=-1;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                int d=c-'0';
                if(d>largest){
                    seclargest=largest;
                    largest=d;
                }
                else if(d<largest && d>seclargest){
                    seclargest=d;

                }
            }
        }
        return seclargest;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna