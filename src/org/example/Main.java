package org.example;

import java.util.*;

public class Main {
    Scanner sc = new Scanner(System.in);

    public void isPrime() {
        System.out.println("Enter the number to check prime: ");
        int num = sc.nextInt();
        int flag=0;
        if (num <= 1) {
            System.out.println(num+" not prime number");
        }
        for (int i = 2; i< num; i++) {
            if (num % i == 0) {
                flag=-1;
            }
        }
        if (flag == -1) {
            System.out.println(num + " is not a prime number");
        } else {
            System.out.println(num + " is a prime number");
        }
    }

    public void isAnagram(){
        System.out.println("Enter Words to check anagram");
        String str1=sc.next();
        String str2=sc.next();

        char[] arr1=str1.toCharArray();
        char[] arr2=str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if(Arrays.equals(arr1,arr2)){
            System.out.println("Anagram");
        }
        else{
            System.out.println("Not a Anagram");
        }
    }
    public void fact(){
        System.out.println("Enter the number to find factorial : ");
        int num=sc.nextInt();
        int fact = 1;
        for(int i=1;i<=num;i++){
            fact=fact*i;
        }
        System.out.println(fact);
    }

    public void Fibonacci(){
        System.out.println("Enter the number of terms :");
        int num=sc.nextInt();
        int first=0;
        int second=1;

        for(int i=0;i<num;i++){
            System.out.print(first+" ");
            int next=first+second;
            first=second;
            second=next;
        }
    }
    public void GCD(){
        System.out.println("Enter the number 1 : ");
        int n1=sc.nextInt();
        System.out.println("Enter the number 2 : ");
        int n2=sc.nextInt();
        int min=(n1<n2)?n1:n2;
        int gcd=0;
        for(int i=1;i<min;i++){
            if(n1%i==0 && n2%i==0){
                int div=i;
                if(div>gcd){
                    gcd=div;
                }
            }
        }
        System.out.println("GCD is : "+gcd);

    }
    public void swap(){
        System.out.println("Before Swap : ");
        int a= sc.nextInt();
        System.out.println("After Swap : ");
        int b=sc.nextInt();
//        a=a+b; //15
//        b=a-b;  //5
//        a=a-b;//10
        a=a*b;
        b=a/b;
        a=a/b;
        System.out.println("After Swap : "+a);
        System.out.println("After Swap : "+b);
    }

    public void LCD(){
        System.out.println("Enter the number 1 : ");
        int n1=sc.nextInt();
        System.out.println("Enter the number 2 : ");
        int n2=sc.nextInt();
        int min=(n1<n2)?n1:n2;
        int gcd=0;
        for(int i=1;i<min;i++){
            if(n1%i==0 && n2%i==0){
                int div=i;
                if(div>gcd){
                    gcd=div;
                }
            }
        }
        int lcd=(n1*n2)/gcd;
        System.out.println("LCD is : "+lcd);
    }

    public void isPanagram(){
        String str="The quick brown fox jumps over the lazy dog";
        if(str.length()<26){
            System.out.println("Not panagram");
        }
        else{
            Map<Character,Integer> map = new HashMap<>();
            str=str.toLowerCase();
            char[] arr=str.toCharArray();
            //int i=0;
            for(char c:arr) {
                if (c >= 'a' && c <= 'z') {
                    map.put(c, map.getOrDefault(c, 0) + 1);
                    //map.put(c, i);
                    //i++;
                }
            }
            if(map.size()==26){
                System.out.println("Panagram");
            }
            else {
                System.out.println("Not a panagram");
            }
//            for(Map.Entry<Character,Integer> entry : map.entrySet()){
//                if(entry.getValue()!=1) {
//                    System.out.println(entry.getKey() + " " + entry.getValue());
//                }
//            }
//
//            for(Character c : map.keySet()){
//                System.out.println(c +" "+map.get(c));
//            }

        }
    }
    public void alphaPresent(){
        System.out.println("Enter the String : ");
        String str=sc.next();
        str=str.toLowerCase();
        int count=0;
        for(char i='a';i<='z';i++){
            if(str.indexOf(i)==-1){
                System.out.print(i+" ");
                count++;
            }

        }
        System.out.println();
        System.out.println("No.of alphabets not present is "+str+ " is "+count);
    }
    public void isPalindrome(){
        System.out.println("Enter the String : ");
        String str=sc.nextLine();
        str=str.toLowerCase();
        String str1 = "";
//        StringBuilder s = new StringBuilder(str);
//        String str1 = s.reverse().toString();
        for(int i=str.length()-1;i>=0;i--){
            str1+=str.charAt(i);
        }
        if(str.equals(str1)){
            System.out.println(str +" is Palindrome.");
        }
        else{
            System.out.println(str+" is not Palindrome");
        }
    }
    public void isArmstrong(){
        System.out.println("Enter the number : ");
        int n,og,sum = 0,div;
        n=sc.nextInt();
        og = n;
        while(n>0) {
            div = n % 10;
            sum = sum+(div * div * div);
            n = n / 10;
        }
        if(sum==og){
            System.out.println(og +" is Armstrong");
        }
        else{
            System.out.println(og +" is not Armstrong");
        }
    }

    public void sumOfDigits(){
        System.out.println("Enter the digit : ");
        int num = sc.nextInt();
        int sum=0,og=num,div;
        while(num>0){
            div=num%10;
            sum+=div;
            num=num/10;
        }
        System.out.println("The sum of "+og+" is : "+sum);
    }

    public void secondLargestNumberInArray(){
        System.out.println("Enter the size of array : ");
        int n =sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        System.out.println();
        System.out.println("The second largest number in "+Arrays.toString(arr)+" is : "+arr[arr.length-2]);
    }

    public void ArraySort(){
        System.out.println("Enter the size of array : ");
        int n =sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public void ArraySearch(){
        System.out.println("Enter the size of array : ");
        int n =sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the element to be search : ");
        int key=sc.nextInt();
        for(int i=0;i<n;i++){
            if(arr[i]==key){
                System.out.println("The Element "+key+" is in index : "+i);
                break;
            }
        }
    }

    public void ArrayMinMax(){
        System.out.println("Enter the size of array : ");
        int n =sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int min=arr[0],max=arr[0];

        for(int i=1;i<n;i++){
           if(arr[i]>max){
               max=arr[i];
           }
        }
        for(int i=1;i<n;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("Max : "+max);
        System.out.println("Min : "+min);
    }
    public void vowelCount() {

        System.out.println("Enter the String : ");

        String str = sc.nextLine();

        int vCount = 0;
        int cCount = 0;

        str = str.toLowerCase();

        for(int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u') {

                vCount++;
            }
            else if(ch >= 'a' && ch <= 'z') {

                cCount++;
            }
        }

        System.out.println("Length : " + str.length());
        System.out.println("Vowel count : " + vCount);
        System.out.println("Consonants count : " + cCount);
    }
    public void stringFrequency(){
        String str = "Eswaramoorthy";
        str=str.toLowerCase();
        Map<Character,Integer> map = new LinkedHashMap<>();
        char[] arr=str.toCharArray();
        for(Character c : arr){
            if(c>='a' && c<='z'){
               map.put(c,map.getOrDefault(c,0)+1);
            }
        }
        for(Map.Entry<Character,Integer> entry : map.entrySet()){
            System.out.println(entry.getKey()+" - "+entry.getValue());
        }

    }
    public void printPrime(){
        System.out.println("Enter : ");
        int num=sc.nextInt();
        for(int i=2;i<=num;i++){
            int flag=0;
            for(int j=2;j<i;j++){
                if(i%j==0){
                    flag=-1;
                    break;
                }
            }
            if(flag==0){
                System.out.print(i+" ");
            }
        }
    }
    public void charSwift(){
        String str="abcxyz";
        str=str.toLowerCase();
        char[] arr = str.toCharArray();
        String res="";
        for(char ch : arr){
            ch=(char) (ch+4);              //a-b = 97 - 119
            if(ch>'z'){                    //A-B = 119 - 122
                ch= (char) (ch-26);
            }
            res=res+ch;
        }
        System.out.println(res);
    }
    public void printStr(){
        System.out.println("Hello String");
    }


    public static void main(String[] args) {
        Main m = new Main();
//          m.isPrime();
//          m.isAnagram();
//          m.fact();
//          m.Fibonacci();
//          m.GCD();
//          m.LCD();
//          m.swap();
//          m.isPanagram();
//          m.alphaPresent();
//          m.isPalindrome();
//          m.isArmstrong();
//          m.sumOfDigits();
//          m.secondLargestNumberInArray();
//          m.ArraySort();
//          m.ArraySearch();
//          m.ArrayMinMax();
//          m.vowelCount();
//          m.stringFrequency();
//          m.printPrime();
        m.charSwift();
    }
}