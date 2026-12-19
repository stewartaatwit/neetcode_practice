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

