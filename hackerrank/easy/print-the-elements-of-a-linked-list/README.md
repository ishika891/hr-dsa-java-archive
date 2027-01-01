# Print the Elements of a Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

This challenge is part of a [MyCodeSchool](http://www.youtube.com/mycodeschool) tutorial track and is accompanied by a [video lesson](http://www.youtube.com/embed/vcQIFT79_50?theme=light).

----

This exercise focuses on traversing a linked list. You are given a pointer to the $head$ node of a linked list. The task is to print the $data$ of each node, one per line. If the head pointer is $null$, indicating the list is empty, nothing should be printed.  
  

**Function Description**  

Complete the $printLinkedList$ function with the following parameter(s):  

-	$SinglyLinkedListNode\ head$: a reference to the head of the list  

**Print**  

-	For each node, print its $data$ value on a new line (console.log in Javascript).

**Input Format**

The first line of input contains $n$, the number of elements in the linked list.  
The next $n$ lines contain one element each, the $data$ values for each node.


**Note:** Do not read any input from stdin/console. Complete the printLinkedList function in the editor below.

**Constraints**

- $1 \le n \le 1000$  
- $1 \le list[i] \le 1000$, where $list[i]$ is the $i^{th}$ element of the linked list.

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2027-01-01T12:20:17.737Z  

```java
     * }
     *
     */
    static void printLinkedList(SinglyLinkedListNode head) {

SinglyLinkedListNode curr = head;
while(curr!=null){
    System.out.println(curr.data);
    curr=curr.next;
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/print-the-elements-of-a-linked-list/problem)