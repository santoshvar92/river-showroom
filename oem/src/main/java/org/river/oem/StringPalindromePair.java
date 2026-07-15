package org.river.oem;

import java.util.HashMap;
import java.util.Map;

public class StringPalindromePair {


    public static void main(String[] args){
        String[] in= {"aac","c","fgsg","sffaf"};
        StringPalindromePair spp = new StringPalindromePair();
        System.out.println( spp.countPairPalindromes(in));
    }

    private int countPairPalindromes( String[] input ){
        Map<Integer,int[]> charFreMap=new HashMap<>();
        for(int i=0;i<input.length;i++){
            charFreMap.put(i,getCharFreqArray(input[i]));
        }
        int response=0;
        for(int i=0;i<input.length;i++){

            for(int j=i+1;j<input.length;j++){
                if(checkPalindrome(i,j,charFreMap)){
                    System.out.println(input[i]+","+input[j]);
                    response++;
                }
            }
        }
        return response;
    }

    private boolean checkPalindrome(int i, int j, Map<Integer,int[]> charFreMap) {
        int[] finalFreq=new int[128];
        int[] freqA=charFreMap.get(i);
        int[] freqB=charFreMap.get(j);
        int oddCount=0;
        for(int a=0;a<128;a++){
            finalFreq[a]=freqA[a]+freqB[a];
            if(finalFreq[a]%2==1) oddCount++;
            if(oddCount>1) return false;
        }
        return true;
    }

    private int[] getCharFreqArray(String s) {
        int[] freq=new int[128];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i) +0]++;
        }
        return freq;
    }


}
