package com.tcs.training.coll.sets;

import java.util.HashMap;

public class CalculateFrqOfEachString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str= "The Sun is the star at the center of the solar system in the Sun system";
		String words[] =str.split(" ");//splits that sentence into words seperated by space
		
		System.out.println(words);
		HashMap<String,Integer> wordFreq=new HashMap<>();//creates new HashMap called wordFreq
		for(String word:words) {
			wordFreq.put(word,wordFreq.getOrDefault(wordFreq,0)+1);
		 /* if(wordFreq.containsKey(word)) {
				wordFreq.put(word, wordFreq.get(word)+1);
			}else {
				wordFreq.put(word,1);
			}*/
		}

		System.out.println(wordFreq);

	}

}
