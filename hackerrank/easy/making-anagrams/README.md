# Making Anagrams

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

We consider two strings to be anagrams of each other if the first string's letters can be rearranged to form the second string. In other words, both strings must contain the same exact letters in the same exact frequency. For example, `bacdc` and `dcbac` are anagrams, but `bacdc` and `dcbad` are not.

Alice is taking a cryptography class and finding *anagrams* to be very useful. She decides on an encryption scheme involving two large strings where encryption is dependent on the minimum number of character deletions required to make the two strings anagrams. Can you help her find this number? 
  
Given two strings, $s1$ and $s2$, that may not be of the same length, determine the minimum number of character deletions required to make $s1$ and $s2$ anagrams. Any characters can be deleted from either of the strings. 

**Example**.  
$s1 = \texttt{abc}$    
$s2 = \texttt{amnop}$     

The only characters that match are the $\texttt{a}$'s so we have to remove $\texttt{bc}$ from $s1$ and $\texttt{mnop}$ from $s2$ for a total of $6$ deletions.  

**Function Description**  

Complete the *makingAnagrams* function in the editor below.    

makingAnagrams has the following parameter(s):  

- *string s1:* a string  
- *string s2:* a string   

**Returns**   

- *int:* the minimum number of deletions needed   


**Input Format**

The first line contains a single string, $s1$. 	
The second line contains a single string, $s2$.

**Constraints**

- $1 \le |s1|, |s2| \le 10^4$  
- It is guaranteed that $s1$ and $s2$ consist of lowercase English letters, ascii[a-z].

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-20T18:18:04.055Z  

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
     * Complete the 'makingAnagrams' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. STRING s1
     *  2. STRING s2
     */

    public static int makingAnagrams(String s1, String s2) {
    // Write your code here
HashMap<Character,Integer> map= new HashMap<>();
for(int i=0;i<s1.length();i++){
    char ch= s1.charAt(i);
    if(map.containsKey(ch)){
        map.put(ch,map.get(ch)+1);
    }
    else{
        map.put(ch,1);
    }
}
for(int i=0;i<s2.length();i++){
    char ch= s2.charAt(i);
    if(map.containsKey(ch)){
        map.put(ch,map.get(ch)-1);
        
    }
    else{
        map.put(ch,-1);
    }
}
int sum=0;
for(char ch:map.keySet()){
    sum+=Math.abs(map.get(ch));
}
return sum;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String s1 = bufferedReader.readLine();

        String s2 = bufferedReader.readLine();

        int result = Result.makingAnagrams(s1, s2);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/making-anagrams/problem)