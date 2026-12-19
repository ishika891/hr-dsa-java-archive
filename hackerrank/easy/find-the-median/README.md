# Find the Median

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

The median of a list of numbers is essentially its middle element after sorting.  The same number of elements occur after it as before.  Given a list of numbers with an odd number of elements, find the [median](https://en.wikipedia.org/wiki/Median)?

**Example**   
$arr = [5, 3, 1, 2, 4]$   

The sorted array $arr' = [1, 2, 3, 4, 5]$.  The middle element and the median is $3$.  

**Function Description**

Complete the *findMedian* function in the editor below.  

findMedian has the following parameter(s):  

- *int arr[n]:* an unsorted array of integers  

**Returns**  

- *int:* the median of the array

**Input Format**

The first line contains the integer $n$, the size of $arr$.  
The second line contains $n$ space-separated integers $arr[i]$



**Constraints**

- $1 \le n \le 1000001$   
- $n$ is odd
- $-10000 \le arr[i] \le 10000$   



**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-19T00:41:41.833Z  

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
     * Complete the 'findMedian' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts INTEGER_ARRAY arr as parameter.
     */

    public static int findMedian(List<Integer> arr) {
    // Write your code here
    //find the median
    arr.sort(Comparator.naturalOrder());
    int n=arr.size();
    int ans=0;
    if(n%2!=0){
        int d=(n-1)/2;
        ans=arr.get(d);
    }
   else{
    int d=n/2;
    ans=(arr.get(d)+arr.get(d+1))/2;
   }
return ans;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        int result = Result.findMedian(arr);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/find-the-median/problem)