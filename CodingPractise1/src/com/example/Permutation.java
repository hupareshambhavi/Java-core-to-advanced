package com.example;

public class Permutation {
	
	public static void main(String[] args) {
		int arr[]= {1,2,3};
		for(int x=0;x<arr.length;x++) {
			for(int y=0;y<arr.length;y++) {
				for(int z=0;z<arr.length;z++) {
					if(x!=y && y!=z && z!=x) {
						System.out.println(arr[x]+" "+arr[y]+" "+arr[z]);
					}
				}
			}
		}
		
	}

}
