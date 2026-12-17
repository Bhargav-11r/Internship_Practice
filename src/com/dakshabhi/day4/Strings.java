package com.dakshabhi.day4;

class IsPallindrome {
	public boolean isPallindrome(String name) {

		name.toLowerCase();
		int i = 0;
		int j = name.length() - 1;
		boolean isPalindrome = true;

		while (i < j) {

			if (name.charAt(i) != name.charAt(j)) {
				isPalindrome = false;
				break;
			}
			i++;
			j--;

		}

		return isPalindrome;

	}

	public String reverseStr(String name) {

		int j = name.length() - 1;
		String revName = "";
		while (j >= 0) {

			revName = revName + (name.charAt(j));
			j--;
		}

		return revName;
	}

	public int duplicate(String namee) {

		String name = namee;
		int count = 0;

		for (int i = 0; i < name.length(); i++) {

			for (int j = i + 1; j < name.length(); j++) {

				if (name.charAt(i) == name.charAt(j)) {
					count++;
					break;
				}
			}
		}

		return count;
	}
	
	public void eualsAndRef() {
		String name1 = "Tanmay";
		name1.concat("Shinde");
		System.out.println(name1);
		String name2 = new String("Tanmay");
		
		if(name1 == name2) {
			System.out.println("Equal");
		}
		else {
			System.out.println("Not equal");
		}
		if(name1.equals("Tanmay")){
			System.out.println("Equalss");
		}
		else {
			System.out.println("Falsee");
		}
	}

}


public class Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IsPallindrome isp = new IsPallindrome();

		System.out.println(isp.isPallindrome("sureaj"));
		String name = "AKASH";
		System.out.println(isp.reverseStr(name));
		System.out.println(isp.duplicate("TANMMAAYY"));
		isp.eualsAndRef();
	}

}
