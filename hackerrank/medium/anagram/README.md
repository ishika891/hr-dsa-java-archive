# Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Two words are [*anagrams*](https://en.wikipedia.org/wiki/Anagram) of one another if their letters can be rearranged to form the other word.  

Given a string, split it into two contiguous substrings of equal length.  Determine the minimum number of characters to change to make the two substrings into anagrams of one another.

**Example**   
$s = \text{abccde}$  

Break $s$ into two parts: 'abc' and 'cde'.  Note that all letters have been used, the substrings are contiguous and their lengths are equal.  Now you can change 'a' and 'b' in the first substring to 'd' and 'e' to have 'dec' and 'cde' which are anagrams.  Two changes were necessary.


**Function Description**

Complete the *anagram* function in the editor below.    

anagram has the following parameter(s):  

- *string s:* a string  

**Returns**  

- *int:* the minimum number of characters to change or -1. 

**Input Format**

The first line will contain an integer, $q$, the number of test cases.  
Each test case will contain a string $s$.

**Constraints**

- $1 \le q \le 100$ <br>
- $1 \le |s| \le 10^4$  
- $s$ consists only of characters in the range ascii[a-z].  

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T06:41:56.981Z  

```java
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'anagram' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts STRING s as parameter.
     */

    public static int anagram(String s) {
    // Write your code here
    if(s.length()%2!=0){
        return -1;
    }
    else{
        HashMap<Character,Integer> map= new HashMap<>();
        for(int i=0;i<s.length()/2;i++){
            char ch= s.charAt(i);
           
                map.put(ch,map.getOrDefault(ch,0)+1);
            
           
        }
         for(int i=s.length()/2;i<s.length();i++){
            char ch= s.charAt(i);
           
                map.put(ch,map.getOrDefault(ch,0)-1);
          
        }
        int sum=0;
        for(char ch:map.keySet()){
            sum+=Math.abs(map.get(ch));
        }
        return sum/2;
    }

    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int q = Integer.parseInt(bufferedReader.readLine().trim());

        IntStream.range(0, q).forEach(qItr -> {
            try {
                String s = bufferedReader.readLine();

                int result = Result.anagram(s);

                bufferedWriter.write(String.valueOf(result));
                bufferedWriter.newLine();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        bufferedReader.close();
        bufferedWriter.close();
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/anagram/problem)