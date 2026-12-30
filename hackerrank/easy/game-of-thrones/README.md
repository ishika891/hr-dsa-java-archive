# Game of Thrones - I

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Dothraki are planning an attack to usurp King Robert's throne. King Robert learns of this conspiracy from Raven and plans to lock the single door through which the enemy can enter his kingdom.

![door](https://s3.amazonaws.com/hr-assets/0/1526565753-0c557c119f-game-of-thrones.png "block")

But, to lock the door he needs a key that is an [anagram](https://en.wikipedia.org/wiki/Anagram) of a [palindrome](http://en.wikipedia.org/wiki/Palindrome).  He starts to go through his box of strings, checking to see if they can be rearranged into a palindrome.  Given a string, determine if it can be rearranged into a palindrome.  Return the string `YES` or `NO`.  

**Example**   
$s = \text{'aabbccdd'}$  

One way this can be arranged into a palindrome is $abcddcba$.  Return `YES`.

**Function Description**  
Complete the *gameOfThrones* function below. 

gameOfThrones has the following parameter(s):  

- *string s*: a string to analyze   

**Returns**  

- *string:*  either `YES` or `NO`   


**Input Format**

A single line which contains $s$.



**Constraints**

+ $1 \le$ |s| $\le 10^5$  
+ $s$ contains only lowercase letters in the range $ascii[a\ldots z]$

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-30T05:16:50.975Z  

```java
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class Result {

    /*
     * Complete the 'gameOfThrones' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts STRING s as parameter.
     */

    public static String gameOfThrones(String s) {
    // Write your code here
HashMap<Character,Integer> map= new HashMap<>();
for(int i=0;i<s.length();i++){
    if(map.containsKey(s.charAt(i))){
        map.put(s.charAt(i),map.get(s.charAt(i))+1);
    }
    else{
        map.put(s.charAt(i),1);
    }
}
int count=0;
for(Character ch:map.keySet() ){
    if(map.get(ch)%2!=0){
        count++;
    }
}
if(count<=1){return "YES";}
return "NO";
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String s = bufferedReader.readLine();

        String result = Result.gameOfThrones(s);

        bufferedWriter.write(result);
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/game-of-thrones/problem)