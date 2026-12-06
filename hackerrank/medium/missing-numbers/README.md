# Missing Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two arrays of integers, find which elements in the second array are missing from the first array.

**Example**  
$arr = [7, 2, 5, 3, 5, 3]$  
$brr = [7, 2, 5, 4, 6, 3, 5, 3]$

The $brr$ array is the orginal list.  The numbers missing are $[4, 6]$.  

**Notes**  

* If a number occurs multiple times in the lists, you must ensure that the frequency of that number in both lists is the same. If that is not the case, then it is also a missing number. 
* Return the missing numbers sorted ascending. 
* Only include a missing number once, even if it is missing multiple times. 
* The difference between the maximum and minimum numbers in the original list is less than or equal to $100$.  

**Function Description**  

Complete the *missingNumbers* function in the editor below.  It should return a sorted array of missing numbers.  

missingNumbers has the following parameter(s):

- *int arr[n]:* the array with missing numbers   
- *int brr[m]:* the original array of numbers   

**Returns**   

- *int[]:* an array of integers   

**Input Format**

There will be four lines of input:  

 $n$ - the size of the first list, $arr$  
 The next line contains $n$ space-separated integers $arr[i]$  
 $m$ - the size of the second list, $brr$  
 The next line contains $m$ space-separated integers $brr[i]$  


**Constraints**

* $1 \le n, m \le 2 \times 10^{5}$  
* $ n \le m $
* $1 \le brr[i] \le 10^{4}$  
* $max(brr) - min(brr) \le 100$


**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T01:46:07.736Z  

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
     * Complete the 'missingNumbers' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts following parameters:
     *  1. INTEGER_ARRAY arr
     *  2. INTEGER_ARRAY brr
     */

    public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {
    // Write your code here
List<Integer> lst= new ArrayList<>();


HashMap<Integer,Integer> map=new HashMap<>();
for(int i=0;i<brr.size();i++){
    if(map.containsKey(brr.get(i))){
        map.put(brr.get(i),map.get(brr.get(i))+1);
    }
else{
    map.put(brr.get(i),1);
}
    }
    for(int i=0;i<arr.size();i++){
        if(map.containsKey(arr.get(i))){
             map.put(arr.get(i),map.get(arr.get(i))-1);
        }
        
    }
    for(int x:map.keySet()){
        if(map.get(x)>0){
            lst.add(x);
        }
    }
    return lst;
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

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> brr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        List<Integer> result = Result.missingNumbers(arr, brr);

        bufferedWriter.write(
            result.stream()
                .map(Object::toString)
                .collect(joining(" "))
            + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/missing-numbers/problem)