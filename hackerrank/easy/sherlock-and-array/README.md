# Sherlock and Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Watson gives Sherlock an array of integers.  His challenge is to find an element of the array such that the sum of all elements to the left is equal to the sum of all elements to the right.  

**Example**  

$arr = [5, 6, 8, 11]$  

$8$ is between two subarrays that sum to $11$.  

$arr = [1]$  

The answer is $[1]$ since left and right sum to $0$.

You will be given arrays of integers and must determine whether there is an element that meets the criterion.  If there is, return `YES`.  Otherwise, return `NO`.

**Function Description**  

Complete the *balancedSums* function in the editor below.  

balancedSums has the following parameter(s):  

- *int arr[n]:* an array of integers  

**Returns**  

- *string:*  either `YES` or `NO`  

**Input Format**

The first line contains $T$, the number of test cases.  

The next $T$ pairs of lines each represent a test case.  
- The first line contains $n$, the number of elements in the array $arr$.  
- The second line contains $n$ space-separated integers $arr[i]$ where $0 \le i < n$.  


**Constraints**

$1 \le T \le 10$    
$1 \le n \le 10^5$   
$1 \le arr[i] \le 2 \times 10^4$  
$0 \le i < n$


**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-31T09:34:42.218Z  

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
     * Complete the 'balancedSums' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts INTEGER_ARRAY arr as parameter.
     */

    public static String balancedSums(List<Integer> arr) {
    // Write your code here
    int l[]=new int[arr.size()];
    int r[]=new int[arr.size()];
    int sum=0;
    for(int i=0;i<arr.size();i++){
        l[i]=sum;
        sum+=arr.get(i);
    }
    sum=0;
       for(int i=arr.size()-1;i>=0;i--){
        r[i]=sum;
        sum+=arr.get(i);
    }for(int i=0;i<arr.size();i++){
        if(l[i]==r[i]){return "YES";}
    }
return "NO";
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int T = Integer.parseInt(bufferedReader.readLine().trim());

        for (int TItr = 0; TItr < T; TItr++) {
            int n = Integer.parseInt(bufferedReader.readLine().trim());

            String[] arrTemp = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

            List<Integer> arr = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                int arrItem = Integer.parseInt(arrTemp[i]);
                arr.add(arrItem);
            }

            String result = Result.balancedSums(arr);

            bufferedWriter.write(result);
            bufferedWriter.newLine();
        }

        bufferedReader.close();
        bufferedWriter.close();
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/sherlock-and-array/problem)