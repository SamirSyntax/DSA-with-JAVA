/*

 Comparators
 A Comparator in Java is used to define custom sorting rules.

| Sorting            | Comparator                       |
| ------------------ | -------------------------------- |
| Ascending numbers  |  (a,b) -> a - b                  |
| Descending numbers |  (a,b) -> b - a                  |
| Ascending string   |  (a,b) -> a.compareTo(b)         |
| Descending string  |  (a,b) -> b.compareTo(a)         |
| Custom object      |  (o1,o2) -> o1.field - o2.field  |


✅ What is map.entrySet()?

When you have a HashMap<Character, Integer> map, it stores key–value pairs (like 'a' -> 2, 'b' -> 5 etc.)

map.entrySet() returns a set of all key-value pairs in the map.

Each key–value pair is represented by an Entry object (Map.Entry<Character, Integer>).

✅ What does this line mean?
PriorityQueue<Map.Entry<Character, Integer>> pq =
        new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

You're creating a Max Heap
The heap stores Map.Entry objects
(a, b) -> b.getValue() - a.getValue() is a comparator that sorts entries by frequency (value) in descending order
So pq will sort characters by highest frequency first.

🎁 Bonus — Comparator Interview Trick
When comparing integers, avoid:

return b - a; // might overflow
Use: return Integer.compare(b, a);

-> pairs in java , Map.Entry
✅ What is Map.Entry?

Map.Entry<K, V> represents one key–value pair inside a Map.

So if you have:

HashMap<Character, Integer> map = new HashMap<>();


then one entry is like:

('a', 2)


This is similar to a pair in C++ (pair<char, int>).

✅ What Map.Entry contains?

It stores:

Method	Meaning
getKey()	returns the key (character)
getValue()	returns the value (frequency)

Example:

Map.Entry<Character, Integer> entry = ...
char ch = entry.getKey();      // character
int freq = entry.getValue();   // frequency

✅ Why use Map.Entry?

Because a HashMap doesn't store separate arrays — it stores entry objects internally.

So map.entrySet() gives a set of all key-value pairs.

Then we can do:

for (Map.Entry<Character, Integer> e : map.entrySet()) {
    System.out.println(e.getKey() + " -> " + e.getValue());
}

✅ Summary
Concept	Equivalent
Map.Entry	acts like a pair
C++ pair example	pair<char, int>
Use in Java	entry.getKey(), entry.getValue()
🎯 Final Answer

Yes, Map.Entry works like a pair (key, value).


->
// copy array to temp
int temp[] = arr.clone();





sb.append("Hello");
sb.append(123);

Inserts text at a given index.

sb.insert(2, "ABC");

delete(int start, int end)

Deletes characters from start (inclusive) to end (exclusive).

sb.delete(2, 5);

deleteCharAt(int index)

Deletes a single character.

sb.deleteCharAt(3);

replace(int start, int end, String str)

Replaces part of sequence.

sb.replace(1, 3, "XYZ");

reverse()

Reverses the entire content.

sb.reverse();

📍 3. Capacity & Length
length()

Returns number of characters.

int len = sb.length();

capacity()

Returns internal buffer size.

int cap = sb.capacity();

ensureCapacity(int minimumCapacity)

Expands capacity if needed.

sb.ensureCapacity(100);

setLength(int newLength)

Changes length:

If shorter → truncates

If longer → adds \u0000 null chars

sb.setLength(5);

📘 4. Character Access
charAt(int index)

Returns character.

char c = sb.charAt(2);

setCharAt(int index, char ch)

Updates character at position.

sb.setCharAt(0, 'H');

🔁 5. Substrings
substring(int start)

Returns substring from index to end.

String s = sb.substring(3);

substring(int start, int end)
String s = sb.substring(2, 6);

🔧 6. Conversion
toString()

Converts to immutable String.

String str = sb.toString();

🔄 7. Other Useful Functions
// repeat a string n times
String repeated =  "9".repeat(3) // returns "999"

indexOf(String str)

Searches first occurrence.

int pos = sb.indexOf("hello");

lastIndexOf(String str)

Searches last occurrence.

int pos = sb.lastIndexOf("abc");

indexOf(String str, int fromIndex)
int pos = sb.indexOf("abc", 5);

🧪 8. Common Snippets
Efficient concatenation in loops
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    sb.append(i).append(" ");
}
String result = sb.toString();

Clearing a StringBuilder
sb.setLength(0);

Checking if empty
if (sb.length() == 0) { ... }


// sum of n natural no. is. n*(n+1)/2

Sort 2D array by a specific column (MOST COMMON)
Example: sort by column 0 (x-coordinate)
Arrays.sort(arr, (a, b) -> a[0] - b[0]);

by column 1(y coardinate) 2D
Arrays.sort(arr, (a,b) -> a[1] - b[1]);

// trim a string
String s = "   Hello World   ";
s = s.trim(); // s is now "Hello World"

// Split a string into words
String[] words = s.split("\\s+"); // splits on one or more whitespace characters




1️⃣ What is TreeMap?

TreeMap is a class in Java that: Implements Map, Stores key–value pairs
* Maintains keys in sorted order *
Is based on a Red–Black Tree

//rotate an array by k approach with no space,
by reversing the array, step 1: reverse(0,k]
                        step 2 : reverse[k+1,n)
                        step 3 : reverse(0,n)

// Find gcd of two no.
    public static int gcd(int a, int b) {
        if(b== 0){
            return a;
        }
        return gcd(b, a % b);
    }

    Arrays.sort(intervals,(a,b)-> a[0]-b[0]);
    // sorts 2d array on the basis of first column in ascending order
    Arrays.sort(intervals,(a,b)-> b[0]-a[0]);
    // sorts 2d array on the basis of first column in descending order  

    Arrays.sort(intervals,(a,b)-> a[1]-b[1]);
    // sorts 2d array on the basis of second column in ascending order
    Arrays.sort(intervals,(a,b)-> b[1]-a[1]);
    // sorts 2d array on the basis of second column in descending order

    Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[0]));

    Collections.sort(merge,(a,b)-> a[0]-b[0]);
    // sorts list of arrays on the basis of first column in ascending order


    // sorts list of arrays first by first column, then by second column if first columns are equal
    Collections.sort(merge,(a,b)-> {
        if(a[0] != b[0]){
            return a[0] - b[0];
        } else {
            return a[1] - b[1];
         }
    });

    // how to access hashset value
    HashSet<Integer> set = new HashSet<>();
    set.add(1);
    set.add(2);
    for(int num : set){ 
        System.out.println(num); 
    }

    //remove extra space from string
    String s = "  Hello World  ";
    s = s.trim(); // s is now "Hello World" 

    // split string into words
    String[] words = s.split("\\s+"); // splits on one or more whitespace characters
    // remove space from end of string only
    String s = "Hello World   ";
    s = s.replaceAll("\\s+$", ""); // s is now "Hello World"
    // remove space from start of string only
    String s = "   Hello World";
    s = s.replaceAll("^\\s+", ""); // s is now "Hello World"
    
    // to compare string for lexicographical order
    String s1 = "apple";
    String s2 = "banana";
    int result = s1.compareTo(s2);
    
    // sort array in reverse order
    Integer[] arr = {1, 2, 3, 4, 5};
    Arrays.sort(arr, Collections.reverseOrder());   
    

    // sort a string on the basis of their freq using map
    String s = "hello world";
    HashMap<Character, Integer> freqMap = new HashMap<>();
    for (char ch : s.toCharArray()) {
        freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
    }
    List<Map.Entry<Character, Integer>> entries = new ArrayList<>(freqMap.entrySet());
    Collections.sort(entries, (a, b) -> b.getValue() - a.getValue());
    for (Map.Entry<Character, Integer> entry : entries) {
        System.out.println(entry.getKey() + ": " + entry.getValue());
    }   

    // BufferReader and BufferedWriter for fast I/O
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    String line = br.readLine(); // read a line of input
    bw.write(line); // write output
    bw.newLine(); // add a new line
    bw.flush(); // flush the output buffer  

    //StringTokenizer for fast input parsing
    String input = "10 20 30";
    StringTokenizer st = new StringTokenizer(input);
    while (st.hasMoreTokens()) {
        String token = st.nextToken();
        System.out.println(token);
    }   

    // Convert integer or ch to binary string 
    String bin = Integer.toBinaryString(c)
    eg. f to binary string
    int n = 15;
    String binaryString = Integer.toBinaryString(n); // "1111"
    char ch = 'A';
    String binaryString = Integer.toBinaryString(ch); // "1000001" (ASCII value of 'A' is 65)  
    
    //find no. of set bits in a number
    int count = Integer.bitCount(n);

    //sentinel in java
    int sentinel = Integer.MAX_VALUE; // or any value that indicates the end of data
    d[0] = d[n] = Double.NaN;  // sentinels

    // To find max in array
    Arrays.stream(array).max().getAsInt(); 

*/  


import java.util.*;
public class Notes{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println((char)(0+'a'));

    }
}

