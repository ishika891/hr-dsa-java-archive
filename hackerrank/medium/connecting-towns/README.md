# Connecting Towns

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Cities on a map are connected by a number of roads.  The number of roads between each city is in an array and city $0$ is the starting location.  The number of roads from city $0$ to city $1$ is the first value in the array, from city $1$ to city $2$ is the second, and so on.  

How many paths are there from city $0$ to the last city in the list, modulo $1234567$?

**Example**  
$n = 4$  
$routes = [3, 4, 5]$  

There are $3$ roads to city $1$, $4$ roads to city $2$ and $5$ roads to city $3$.  The total number of roads is $3 \times 4 \times 5 \mod 1234567 = 60$. 

**Note**  
Pass all the towns T<sub>i</sub> for i=1 to n-1 in numerical order to reach T<sub>n</sub>.  

**Function Description**  

Complete the *connectingTowns* function in the editor below.  

*connectingTowns* has the following parameters:  

- *int n:* the number of towns  
- *int routes[n-1]:* the number of routes between towns  

**Returns**  

- *int:* the total number of routes, modulo 1234567. 

**Input Format**  
The first line contains an integer T, T test-cases follow.   

Each test-case has 2 lines.  
  The first line contains an integer N (the number of towns).   
  The second line contains N - 1 space separated integers where the i<sup>th</sup> integer denotes the number of routes, N<sub>i</sub>, from the town T<sub>i</sub> to T<sub>i+1</sub>  

**Constraints**  
1 <= T<=1000<br>
2< N <=100<br>
1 <= routes[i] <=1000

**Sample Input**  

    2
    3
    1 3
    4
    2 2 2

**Sample Output**  

    3
    8

**Explanation**  
Case 1: 1 route from T<sub>1</sub> to T<sub>2</sub>, 3 routes from T<sub>2</sub> to T<sub>3</sub>, hence only 3 routes.  
Case 2: There are 2 routes from each city to the next, hence 2 * 2 * 2 = 8. 


**Input Format**

 

**Constraints**

 

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T20:00:24.066Z  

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
     * Complete the 'connectingTowns' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. INTEGER_ARRAY routes
     */

    public static int connectingTowns(int n, List<Integer> routes) {
    // Write your code here
    int ans=1;
for(int i=0;i<routes.size();i++){
    ans*=routes.get(i);
    ans%=1234567;
    
}
return ans;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int t = Integer.parseInt(bufferedReader.readLine().trim());

        IntStream.range(0, t).forEach(tItr -> {
            try {
                int n = Integer.parseInt(bufferedReader.readLine().trim());

                List<Integer> routes = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                    .map(Integer::parseInt)
                    .collect(toList());

                int result = Result.connectingTowns(n, routes);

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

[View on HackerRank](https://www.hackerrank.com/challenges/connecting-towns/problem)