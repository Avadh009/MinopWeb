package minoptest;

import java.util.Arrays;

public class test {

	public static void main(String[] args) {

		System.out.println("Try programiz.pro");
		int[] arr = { 1, 2, 3, 1, 2, 4, 1, 3, 6, 4, 2, 13, 4, 1, 4 };
		Arrays.sort(arr);

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < i; j++) {

				  if (arr[i] == arr[j]) {
	                    // Print the duplicate only once
	                    if (i == arr.length - 1 || arr[i] != arr[i + 1]) {
	                        System.out.println(arr[i]);
	                    }
	                    break; // Exit inner loop once a duplicate is found
	                }
				}
			}
		}
	}


