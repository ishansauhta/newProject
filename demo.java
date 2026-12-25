import java.util.*;

public class demo {
    public static void main(String[] args) {
        int[] n = {9,3,4,5,4,6,8,1,0};
        int target = 11;
        
         System.out.println("#1: "+maxProfit(n));
         System.out.println("#2: "+missingNumber(n));
         System.out.println("#3: "+containsDuplicate(n));
         System.out.println("#4: "+Arrays.toString(twoSum(n,target)));
         System.out.println("#6: "+isAnagram("anagram","nagaram"));
         System.out.println("#7: "+firstUniqChar("leetcode likes"));
         System.out.println("#8: "+majorityElement(n));

         System.out.println("#9: "+longestCommonPrefix(new String[]{"flower","flow","flight"}));
         System.out.println("#10: "+reverseWords("the sky is blue"));
         System.out.println("#11: "+isPalindrome("ishan"));
         System.out.println("#13: "+groupAnagrams(new String[] {"eat","tea","tan","ate","nat","bat"}));
         System.out.println("#14: "+binarySearch(new int[] {-1,0,3,5,9,12},9));
         LinkedList<Integer> list1 = new LinkedList<>(List.of(1, 2, 4));
         LinkedList<Integer> list2 = new LinkedList<>(List.of(1, 3, 4));
         System.out.println("#15: "+mergeTwoLists(list1, list2)); // [1, 1, 2, 3, 4, 4]
         System.out.println("#16: "+maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4})); // [1, 1, 2, 3, 4, 4]



        // String s = "hello \s \n world ";
        //  System.out.println(s);
        //  System.out.println(s.replaceAll("\\s+", ""));
        //  System.out.println( 'z' - 'a' );
        //  System.out.println( s.charAt(2) );

         // is palindrome
         

    //      // *************** ROUGH WORK  ********************
    //         System.out.println("999999999999999999999");
    //     //  String haystack = "sadistic";
    //     //  String needle = "sad" ;
    //     //  int needleLength = needle.length(); 
    //     // int hayLength = haystack.length();
    //     // if( needleLength > hayLength){
    //     //     System.out.println(-1);
    //     // }
    //     // for(int i=0;i<hayLength-needleLength + 1 ;i++){
    //     //     System.out.println(haystack.substring(i,i + needleLength));
    //     //     System.out.println(needle);
    //     //     // if(haystack.substring(i, i + needleLength) == needle){ // == compairs memory reference
    //     //     if(haystack.substring(i, i + needleLength) == needle){
    //     //         System.out.println("hjhjhjh");
                
    //     //     }
    //     // }

    //     // ********************
    //     String[] strs =  {"c","acc","cc"};
    //     // String[] strs ={"flower","flow","flight"};
    //     String prefix = strs[0];
        
    //     for(int i=1;i<strs.length;i++){
    //         System.out.println(strs[i].indexOf(prefix));
    //         while(strs[i].indexOf(prefix) == -1){
    //             if(prefix == ""){
    //                 System.out.println("empty"); ;
    //             }
    //             prefix = prefix.substring(0,prefix.length() -1);
    //         }    
    //     }
    //         System.out.println("prefix "+prefix);

    }

    // [7,1,3,4,6,2,1] [6,3,2] [3,4,6,1,5]
    // #1 Best time to buy and sell stock
    public static int maxProfit(int[] prices){
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int price : prices){
            if(price < minPrice){
                minPrice = price;
            }

            if(price - minPrice > maxProfit){
                maxProfit = price - minPrice;
            }
        }
        return maxProfit;
    }
 
    // #2 missing number 
    public static int missingNumber(int[] numList){
        int n = numList.length;
        
        // // 1(brute force)
        // for(int i = 0; i < n ; i++){
        //     boolean found = false;

        //     for(int num : numList){
        //         if(num == i){
        //             found = true;
        //             break;
        //         }
        //     }
            
        //     if(!found){
        //         return i;
        //     }
        // }
        // return -1;

        // using formula 
        int sum = n*(n+1)/2;
        int missing = sum; 
        for(int num : numList ){
            missing = missing - num;
        }
        return missing;
    }

    // #3 contains duplicate 
    public static boolean containsDuplicate(int[] nums) {

        // // (brute force)
        // int n = nums.length;
        // for(int i=0; i<n ; i++){
        //     for(int j=i+1;j<n;j++ ){
        //         if(nums[i] == nums[j]){
        //             return true;
        //         }
        //     }
        // }
        // return false;


        //using hashset
        Set<Integer> numSet = new HashSet<>();
        
        for(int num : nums){
            if (numSet.contains(num)) {
                return true;
            }
            
            numSet.add(num);
        }

        return false;
    }
    

    //#4  two sum 
    // hashmap
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        
        for(int i=0;i<nums.length; i++){

            int complement  =  target - nums[i];
            
            // check if complement is present in the hashmap or not
            if(map.containsKey(complement)){
                return new int[]{map.get(complement),i};
                
            }

            map.put(nums[i], i);
            
        }

        return new int[]{-1};
    }
     
    // #6 Valid anagram
    public static boolean isAnagram(String s, String t) {
        
        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();

        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> counts = new HashMap<>();

        // Count every character in s
        for (char c : sArray) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        for (char c : tArray) {
            int remaining = counts.getOrDefault(c, 0) - 1;
            if (remaining < 0) {
                return false; // Character missing from s or appears more times in t
            }
            counts.put(c, remaining);
        }

        return true;
    }

    // #7 First Unique Character
    public static int firstUniqChar(String s) {
        Map<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            if (freq.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;
    }

    // #8. majority element
    public static  int majorityElement(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        int threshold = nums.length / 2;

        for (int num : nums) {
            int updatedCount = counts.getOrDefault(num, 0) + 1;
            if (updatedCount > threshold) {
                return num;
            }
            counts.put(num, updatedCount);
        }

        return -1; 
    }

    // #9 longest Common Prefix
    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        // Loop through each character position of the first string
        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);

            // Compare against the same position in every other string
            for (int j = 1; j < strs.length; j++) {
                if (i == strs[j].length() || strs[j].charAt(i) != c) {
                    return strs[0].substring(0, i);
                }
            }
        }

        // The entire first string matched every other string
        return strs[0];
    }

    // #10 reverse words in a string 
    public static String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");

        // Append words from last to first using StringBuilder
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i > 0) {
                sb.append(' ');
            }
        }

        return sb.toString();
    }

    // #11 is Palindrome
     public static boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        String rev = "";
        for(int i=s.length()-1;i>=0;i--){
            rev += s.charAt(i);
        }
        if(s.equals(rev)){
            return true;
        }
        return false;
    }

    // #12 min stack (min element in stack)
    class MinStack {

        Stack<Integer> stack;
            Stack<Integer> minStack;

            public MinStack() {
            stack = new Stack<>();
            minStack = new Stack<>();
        }
        
        public void push(int value) {
            stack.push(value);
            
            if(minStack.empty() || minStack.peek() >=  value){
                minStack.push(value);
            }

        }
        
        public void pop() {
            int poppedVal = stack.pop();
            if(minStack.peek() == poppedVal){
                minStack.pop();
            }
        }
        
        public int top() {
            return stack.peek();
        }
        
        public int getMin() {
            return minStack.peek();
        }
    }

    // #13 Group anagram
    public static List<List<String>> groupAnagrams(String[] strs) {
        if(strs == null || strs.length == 0){
            return new ArrayList<>();
        }

        Map<String, List<String>> map  = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String freqString = getFreuencyStr(strs[i]);  
            if(map.containsKey(freqString)){
                map.get(freqString).add(strs[i]);   
            }
            else{
                List<String> freqList = new ArrayList<>();
                freqList.add(strs[i]);
                map.put(freqString,freqList);
            }

        }
        System.out.print(map);
        return new ArrayList<>(map.values());
        
    }

    public static String getFreuencyStr(String str){
        int[] alphabets = new int[26];
        StringBuilder freqStr = new StringBuilder();
        for(char c : str.toCharArray()){
            int k = c - 'a';
            alphabets[k]++;
        }

        char c = 'a';
        for(int i : alphabets){
            if(i!= 0){
                freqStr.append(c);
                freqStr.append(i);
            }
            c++;
        }  
        return freqStr.toString();
    }  

    // #14 Binary search
    public static int binarySearch(int[] nums, int target) {
        int l = 0;
        int m = nums.length/2;
        int h = nums.length-1;
        if(nums[l] == target){
            return l;
        }
        if(nums[h] == target){
            return h;
        }
        
        for(int i=0;i<nums.length/2;i++){
            if(nums[m] == target){
                return m;
            }

            if(target < nums[m]){
                h = m;
                m = (l+h)/2;
            }
            else{
                l = m;
            }
        }
        return -1;
    }

    // #15 merge 2 linked list
    public static LinkedList<Integer> mergeTwoLists(
            LinkedList<Integer> list1, LinkedList<Integer> list2) {

        LinkedList<Integer> merged = new LinkedList<>();
        merged.addAll(list1);
        merged.addAll(list2);

        Collections.sort(merged); // Sorts in ascending order
        return merged;
    }

    // #16 Maximum Subarray
    public static int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
    
}