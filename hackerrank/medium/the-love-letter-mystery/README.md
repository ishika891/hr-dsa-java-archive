# The Love-Letter Mystery

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

James found a love letter that his friend Harry has written to his girlfriend. James is a prankster, so he decides to meddle with the letter. He changes all the words in the letter into [palindromes](https://en.wikipedia.org/wiki/Palindrome).   

To do this, he follows two rules:  

1. He can only reduce the value of a letter by $1$, i.e. he can change _d_ to _c_, but he cannot change _c_ to _d_ or _d_ to _b_.  
2. The letter $a$ may not be reduced any further.  

Each reduction in the value of any letter is counted as a single operation. Find the minimum number of operations required to convert a given string into a palindrome.

**Example**   
$s = \texttt{cde}$   

The following two operations are performed:  _cd<strong>e</strong>_ &rarr; _cd<strong>d</strong>_ &rarr; _cdc_.  Return $2$.

**Function Description**  

Complete the *theLoveLetterMystery* function in the editor below.  

theLoveLetterMystery has the following parameter(s):  

- *string s*: the text of the letter   

**Returns**   

- *int:* the minimum number of operations  

**Input Format**

The first line contains an integer $q$, the number of queries.  
The next $q$ lines will each contain a string $s$.


**Constraints**

$1 \le q \le 10$  
$1 \le$ | s | $\le 10^4$  
All strings are composed of lower case English letters, *ascii[a-z]*, with no spaces.

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T12:39:03.003Z  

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
     * Complete the 'theLoveLetterMystery' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts STRING s as parameter.
     */

    public static int theLoveLetterMystery(String s) {
    // Write your code here
int count=0;
for(int i=0;i<s.length()/2;i++){
   count+=Math.abs(s.charAt(i)-s.charAt(s.length()-1-i));
}
return count;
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

                int result = Result.theLoveLetterMystery(s);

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

[View on HackerRank](https://www.hackerrank.com/challenges/the-love-letter-mystery/problem)