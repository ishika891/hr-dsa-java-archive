# String Construction

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Amanda has a string of lowercase letters that she wants to copy to a new string.  She can perform the following operations with the given costs. She can perform them any number of times to construct a new string $p$:

* Append a character to the end of string $p$ at a cost of $1$ dollar. 
* Choose any [substring](https://en.wikipedia.org/wiki/Substring) of $p$ and append it to the end of $p$ at no charge.

Given $n$ strings $s[i]$, find and print the *minimum* cost of copying each $s[i]$ to $p[i]$ on a new line.

For example, given a string $s = abcabc$, it can be copied for $3$ dollars.  Start by copying $a$, $b$ and $c$ individually at a cost of $1$ dollar per character.  String $p = abc$ at this time.  Copy $p[0:2]$ to the end of $p$ at no cost to complete the copy.  

**Function Description**  

Complete the *stringConstruction* function in the editor below.  It should return the minimum cost of copying a string.  

stringConstruction has the following parameter(s):  

- *s*: a string  


**Input Format**

The first line contains a single integer $n$, the number of strings. 	
Each of the next $n$ lines contains a single string, $s[i]$.

**Constraints**

- $1 \le n \le 5$  
- $1 \le |s[i]| \le 10^5$  

**Subtasks**

- $1 \le |s[i]| \le 10^3$ for $\text{45%}$ of the maximum score.


**Output Format**

For each string $s[i]$ print the minimum cost of constructing a new string $p[i]$ on a new line.

## Solution

**Language:** Java  
**Runtime:** . s  
**Memory:** N/A  
**Submitted:** 2026-12-26T08:21:32.888Z  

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
     * Complete the 'stringConstruction' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts STRING s as parameter.
     */

    public static int stringConstruction(String s) {
    // Write your code here
    HashMap<Character,Integer> map = new HashMap<>();
    for(int i=0;i<s.length();i++){
        if(!map.containsKey(s.charAt(i))){
            map.put(s.charAt(i),1);
        }
    }
return map.size();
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

                int result = Result.stringConstruction(s);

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

[View on HackerRank](https://www.hackerrank.com/challenges/string-construction/problem)