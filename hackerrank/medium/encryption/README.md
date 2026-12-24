# Encryption

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

An English text needs to be encrypted using the following encryption scheme.  
First, the spaces are removed from the text. Let $L$ be the length of this text.  
Then, characters are written into a grid, whose rows and columns have the following constraints:

$$\lfloor\sqrt{L}\rfloor \le row \le column \le \lceil\sqrt{L}\rceil\text{, where }\lfloor x \rfloor \text{ is floor function and }\lceil x \rceil\text{ is ceil function}$$ 
 
**Example**  

$s = \texttt{if man was meant to stay on the ground god would have given us roots}$  

After removing spaces, the string is $54$ characters long.  $\sqrt{54}$ is between $7$ and $8$, so it is written in the form of a grid with 7 rows and 8 columns. 

    ifmanwas  
    meanttos          
    tayonthe  
    groundgo  
    dwouldha  
    vegivenu  
    sroots

+ Ensure that $rows \times columns \ge L$   
+ If multiple grids satisfy the above conditions, choose the one with the minimum area, i.e. $rows \times columns$.  

The encoded message is obtained by displaying the characters of each column, with a space between column texts. The encoded message for the grid above is:  
    
`imtgdvs fearwer mayoogo anouuio ntnnlvt wttddes aohghn sseoau`  
    
Create a function to encode a message.

**Function Description**  

Complete the *encryption* function in the editor below.  

encryption has the following parameter(s):  

- *string s:* a string to encrypt  

**Returns**  

- *string:* the encrypted string  

**Input Format**

One line of text, the string $s$

**Constraints**

$1 \le \text{ length of }s \le 81$   
$s$ contains characters in the range ascii[a-z] and space, ascii(32).

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-24T07:32:03.170Z  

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
     * Complete the 'encryption' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts STRING s as parameter.
     */

    public static String encryption(String s) {
    // Write your code here
s=s.replace(" ","");
int a=(int)Math.sqrt(s.length());
if(a*a==s.length()){
    a=a+0;
    
}
else{
    a=a+1;
}
StringBuilder sb= new StringBuilder();
int x=0;
for(int i=0;i<a;i++){
    for(int j=0+x;j<s.length();j=j+a){
        sb.append(s.charAt(j));
    }
    sb.append(" ");
    x++;
}
return sb.toString();
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String s = bufferedReader.readLine();

        String result = Result.encryption(s);

        bufferedWriter.write(result);
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/encryption/problem)