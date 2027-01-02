class Result {

    /*
     * Complete the 'jumpingOnClouds' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts INTEGER_ARRAY c as parameter.
     */

    public static int jumpingOnClouds(List<Integer> c) {
    // Write your code here
    int i=0;
    int hoops=0;
    
    //go through each cloud
    while(i < c.size()-1){
        //make 2 jumps
        if (i+2 <=c.size()-1&& c.get(i+2)==0){
            hoops++;
            i=i+2;
        }
        //make one jump
        else if (i+1 <= c.size()-1 && c.get(i+1)==0){
                        hoops++;

            i=i+1;
        }
    }
    return hoops;

    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> c = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        int result = Result.jumpingOnClouds(c);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}


class Result {

    /*
     * Complete the 'repeatedString' function below.
     *
     * The function is expected to return a LONG_INTEGER.
     * The function accepts following parameters:
     *  1. STRING s
     *  2. LONG_INTEGER n
     */

    public static long repeatedString(String s, long n) {
    // Write your code here
    if (s.length()==0 || s== null){
        return 0;
    }
    
    if (s.length()==1){
        if (s.equals("a")){
            return n;
        }
        return 0;
    }
long a=0;

//counting base as
    for (int i =0; i < s.length();i++){
        char c = s.charAt(i);
        if (c == 'a'){
            a++;
        }
    }
    
    System.out.print(a);
   
//check for remaining a's
long remains = n % s.length();

  //if there is no remains
a =  ((n/s.length()) * a);
    System.out.print(a);

if (remains !=0){
    for (int j =0; j< remains; j++){
        char c = s.charAt(j);
            if (c == 'a'){
                a++;
                    System.out.print(a);

            }
        }
    }
    
  
    
    return a;
    
}

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String s = bufferedReader.readLine();

        long n = Long.parseLong(bufferedReader.readLine().trim());

        long result = Result.repeatedString(s, n);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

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
     * Complete the 'checkMagazine' function below.
     *
     * The function accepts following parameters:
     *  1. STRING_ARRAY magazine
     *  2. STRING_ARRAY note
     */

    public static void checkMagazine(List<String> magazine, List<String> note) {
    // Write your code here
    HashMap <String, Integer> mag = new HashMap<>();
    HashMap <String, Integer> n = new HashMap <>();
    
    //populate the hash maps
    for (String s: magazine){
        if (!mag.containsKey(s)){
            mag.put(s, 1);
        }
        else{
            int newFreq = mag.get(s) + 1;
            mag.put(s, newFreq);
        }
    }
    
    for (String str: note){
        if(!n.containsKey(str)){
            n.put(str, 1);
        }
        else{
          int newFreq = n.get(str) + 1;
            n.put(str , newFreq);   
        }
    }
    
    
    
    for(String k: n.keySet()){
        if(mag.containsKey(k)){
            int v= n.get(k);
            int x =mag.get(k);
            
            if(v>x){
                System.out.print("No");
                return;
            }
            
        }
        
       else if (!mag.containsKey(k)){
            System.out.print("No");
            return;
    }
    
    
    
    }
        System.out.print("Yes");


}
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int m = Integer.parseInt(firstMultipleInput[0]);

        int n = Integer.parseInt(firstMultipleInput[1]);

        List<String> magazine = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .collect(toList());

        List<String> note = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .collect(toList());

        Result.checkMagazine(magazine, note);

        bufferedReader.close();
    }
}

class Result {

    /*
     * Complete the 'hourglassSum' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts 2D_INTEGER_ARRAY arr as parameter.
     */

    public static int hourglassSum(List<List<Integer>> arr) {
    // Write your code here
    int highestSum=Integer.MIN_VALUE;
    int sum=0;
    
    for(int i =0; i <= 3;i++){
        for(int j =0; j <= 3;j++){
           
            sum = arr.get(i).get(j) + arr.get(i).get(j+1) + arr.get(i).get(j+2) +
            arr.get(i+2).get(j) + arr.get(i+2).get(j+1) + arr.get(i+2).get(j+2) + arr.get(i+1).get(j+1);
         
            if(sum>highestSum){
                 highestSum = sum;
                 sum=0;
            }
           
            }
            
            
        }
        return highestSum;
    }

    }


public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        List<List<Integer>> arr = new ArrayList<>();

        IntStream.range(0, 6).forEach(i -> {
            try {
                arr.add(
                    Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                        .map(Integer::parseInt)
                        .collect(toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        int result = Result.hourglassSum(arr);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();
        

        bufferedReader.close();
        bufferedWriter.close();
    }
}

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
     * Complete the 'rotLeft' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts following parameters:
     *  1. INTEGER_ARRAY a
     *  2. INTEGER d
     */

    public static List<Integer> rotLeft(List<Integer> a, int d) {
    // return the empty array
    if (a ==null || a.size()==0 ){
        return a;
    }
    //new array with same size
    List<Integer> newA = new ArrayList<Integer>(a.size()); 
    
    //initialize all the spaces to zero
    for(int n=0;n<a.size();n++){
        newA.add(0);
    }
    //wrap the shift to find the position it would be in in the array
   d = d % a.size();
   
    for (int i =a.size()-1; i>=0;i--){
        int moverInt =a.get(i);
        int newPos=0;
         newPos=i-d;
        
        //wrap it around if its neg
        if(newPos<0){
            newPos = newPos+a.size();
        }
        //set integer from selected position to shifted position in new array
        newA.set(newPos, moverInt);
    }
    return newA;
    
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int n = Integer.parseInt(firstMultipleInput[0]);

        int d = Integer.parseInt(firstMultipleInput[1]);

        List<Integer> a = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        List<Integer> result = Result.rotLeft(a, d);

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


public class Solution {

    // Complete the minimumSwaps function below.
        
    static int minimumSwaps(int[] arr) {
                int min =0;

        if(arr==null || arr.length==0){
            return 0;
        }
        int index=1;
        
        while(index<arr.length+1){
            
        if (arr[index-1] != index){
        int temp = arr[arr[index-1]-1];
        arr[arr[index-1]-1] = arr[index-1];
        arr[index-1]= temp;
        min++;
        
        continue;
        }
       index++;
        
        }

        
         return min;
     
        }
       
       
       
        

    
   
    

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        int[] arr = new int[n];

        String[] arrItems = scanner.nextLine().split(" ");
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int i = 0; i < n; i++) {
            int arrItem = Integer.parseInt(arrItems[i]);
            arr[i] = arrItem;
        }

        int res = minimumSwaps(arr);

        bufferedWriter.write(String.valueOf(res));
        bufferedWriter.newLine();

        bufferedWriter.close();

        scanner.close();
    }
}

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
     * Complete the 'twoStrings' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts following parameters:
     *  1. STRING s1
     *  2. STRING s2
     */

    public static HashMap<Character, Integer> wordFreq(String str){
        HashMap <Character, Integer> strMap = new HashMap<>();

        for(int i =0; i < str.length();i++){
        char c = str.charAt(i);
        if(!strMap.containsKey(c)){
            strMap.put(c, 1);
        }
        else{
        strMap.put(c, strMap.get(c)+1);

        }
        
    }
        
        return strMap;
        
        
    }
    
    
    public static String twoStrings(String s1, String s2) {
    // Write your code here
    if(s1== null || s1.length()==0 || s2 ==null || s2.length()==0){
        return "NO";
    }
    
    int pairs=0;
    
    for(char c :  wordFreq(s1).keySet()){
        if (wordFreq(s2).containsKey(c)){
            pairs++;
        }
        
    }

        if(pairs >0){
            return "YES";
        }
        return "NO";
    
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int q = Integer.parseInt(bufferedReader.readLine().trim());

        IntStream.range(0, q).forEach(qItr -> {
            try {
                String s1 = bufferedReader.readLine();

                String s2 = bufferedReader.readLine();

                String result = Result.twoStrings(s1, s2);

                bufferedWriter.write(result);
                bufferedWriter.newLine();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        bufferedReader.close();
        bufferedWriter.close();
    }
}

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
     * Complete the 'sherlockAndAnagrams' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts STRING s as parameter.
     */

    public static int sherlockAndAnagrams(String s) {
    // Write your code her
    //hash map for storing substrings and their frequencies
    
   HashMap<String,Integer> m = new HashMap<>();
   int pairs=0;
   
   //nested for loop for getting every possible substring
   for(int i =0; i<= s.length(); i++){
    for(int j =i +1; j<=s.length();j++){
        //char array for holding substrings and then sorting them for comparsion to anagrams
        char [] c =s.substring(i,j).toCharArray();
        Arrays.sort(c);
        
        //if hashmap DOES NOT has this char array, turned string
         if(!m.containsKey(new String(c))){
            m.put(new String(c), 1);
         }
         //otherwise, increase the number of pairings and increase value
         else{
            pairs+= m.get(new String(c));
            m.put(new String(c), m.get(new String(c))+1);
            
            
         }
         
         
    }
   }
   

   
   return pairs;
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

                int result = Result.sherlockAndAnagrams(s);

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

public class Solution {

    // Complete the countTriplets function below.
    static long countTriplets(List<Long> arr, long r) {
        long triplets=0;
        long frequency=1;

        HashMap<Long, Integer> bMap = new HashMap<>();
        
        HashMap <Long, Integer> aMap= new HashMap<>();
        
        int x=0;
        for (Long n: arr){
            if(!aMap.containsKey(n)){
                
                aMap.put(n, x);
                x++;
            }
            else{
                frequency++;
                x++;
            }
        }
        
        for (int i =0; i< arr.size();i++){
            for(int j=0; j< i+3; j++){
                //im so confused 

            }
        }
        
        
        
        return triplets;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] nr = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int n = Integer.parseInt(nr[0]);

        long r = Long.parseLong(nr[1]);

        List<Long> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Long::parseLong)
            .collect(toList());

        long ans = countTriplets(arr, r);

        bufferedWriter.write(String.valueOf(ans));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

//Sorting Algorithm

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
     * Complete the 'countSwaps' function below.
     *
     * The function accepts INTEGER_ARRAY a as parameter.
     */

    public static void countSwaps(List<Integer> a) {
    // Write your code here
    int swaps=0;
    
    for(int i =0; i<a.size();i++){
        for(int j=0; j< a.size()-1;j++){
            if(a.get(j)>a.get(j+1)){
                int m = a.get(j+1);
                a.set(j+1, a.get(j));
                a.set(j, m);
                swaps++;
        
                
            }
        }
    }
int first = a.get(0);
int last = a.get(a.size()-1);
    
    System.out.printf("Array is sorted in %d swaps.%n", swaps);
    System.out.printf("First Element: %d%n", first);
    System.out.printf("Last Element: %d", last);
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> a = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        Result.countSwaps(a);

        bufferedReader.close();
    }
}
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
     * Complete the 'maximumToys' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER_ARRAY prices
     *  2. INTEGER k
     * 
     * Greedy algorithm
     */

    public static int maximumToys(List<Integer> prices, int k) {
    // Write your code here
int max=0;
int num = prices.size();

for (int i =0; i< num;i++){
  int min= prices.get(0);    
  int minI=0;
    for(int j=0; j< prices.size()-1;j++){
       
       if( min > prices.get(j+1)){
                 min= prices.get(j+1);
               minI = j+1;
       }

    }
    if(min>k){
        break;
    }
k -=prices.get(minI);
    prices.remove(minI);
    max++;
    
    
    
}


return max;













// [1 12 5 111 200 1000 10]

// budget: 50
// grab  element
// subtract from the budget = 49
// check iof the next price fits in 49>12= 
// if it does, decrease budget= 37

// [1 2 3 4]
// 7
// grab 1
// subtract from 7-1=6
// check against next element 6>2; 6-2
// subtract 6-2=4
// check against next element 4>3
// take it in, subtrat 4-3=1


// [60 10 23 14 19]
// budget 100
// grab 60
// budget =40
// grab 10
// budget 

// Rules

// get the minimum 
// incororpate and adjust budget
// get the minimum againstadjust budget
  
//we dont care if the budget gets fulled completely



    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int n = Integer.parseInt(firstMultipleInput[0]);

        int k = Integer.parseInt(firstMultipleInput[1]);

        List<Integer> prices = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        int result = Result.maximumToys(prices, k);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
