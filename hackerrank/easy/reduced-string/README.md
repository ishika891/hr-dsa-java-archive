# Super Reduced String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Reduce a string of lowercase characters in range `ascii[‘a’..’z’]`by doing a series of operations.  In each operation, select a pair of adjacent letters that match, and delete them.  

Delete as many characters as possible using this method and return the resulting string.  If the final string is empty, return `Empty String`

**Example**. 

$s = \text{'aab'}$  

`aab` shortens to `b` in one operation: remove the adjacent `a` characters. 

$s =\text{'abba'}$  

Remove the two 'b' characters leaving 'aa'.  Remove the two 'a' characters to leave ''.  Return 'Empty String'.


**Function Description**

Complete the *superReducedString* function in the editor below.   

superReducedString has the following parameter(s):  

- *string s:* a string to reduce  

**Returns**  

- *string:* the reduced string or `Empty String`  

**Input Format**

A single string, $s$.

**Constraints**

- $1 \le \text{ length of }s \le 100$

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-28T12:07:33.383Z  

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
     * Complete the 'superReducedString' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts STRING s as parameter.
     */

    public static String superReducedString(String s) {
    // Write your code here
    int flag=1;
    while(flag==1){
        flag=0;
    for(char ch='a';ch<='z';ch++){
        String st=""+ch+ch;
        while(s.contains(st)){
        s=s.replace(st,"");
        flag=1;
    }}}
    if(s.isEmpty()){return "Empty String";}
return s;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String s = bufferedReader.readLine();

        String result = Result.superReducedString(s);

        bufferedWriter.write(result);
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/reduced-string/problem)