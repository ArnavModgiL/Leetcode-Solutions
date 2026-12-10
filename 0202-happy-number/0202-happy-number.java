class Solution {
    public boolean isHappy(int n) {

        HashSet<Integer> set = new HashSet<>();

        while(n != 1 && !set.contains(n)){
            set.add(n);

            int sum  = 0;

            while(n != 0) {
                int digit = n % 10;

                sum = sum + digit * digit;

                n = n / 10; // Jab tak n 0 nahi hota, tab tak uska last digit nikalo (% 10), uska square sum mein add karo, aur / 10 se last digit remove karke next digit process karo.
            }

            n = sum;
        }

        return n == 1;
        
    }
}