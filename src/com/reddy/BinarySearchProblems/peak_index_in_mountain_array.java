package com.reddy.BinarySearchProblems;

public class mountain_array {
    static int search(int []a){
        int start=0;
        int end=a.length-1;
        while(start<end){
            int mid=(start+end)/2;
            if(a[mid]<a[mid+1]){
                start=mid+1;
            }
            else if(a[mid]>a[mid+1]){
                end =mid;
            }
        }
        return end;
    }

    static void main(String[] args) {
        int[]a={1,2,4,5,6,4,2,1};
        System.out.println(search(a));
    }
}
