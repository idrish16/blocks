package com.java_blocks;

public class BlocksPractice {
	    // Static block
	    static {
	        System.out.println("1. Static Block");
	    }
	    // Instance initialization block
	    {
	        System.out.println("2. Instance Block");
	    }
	    // Constructor
	    BlocksPractice() {
	        System.out.println("3. Constructor");
	    }

	    public static void main(String[] args) {

	        System.out.println("4. Main Method");
	        BlocksPractice obj1 = new BlocksPractice();
	        
	        System.out.println("----- Second Object -----");
	        BlocksPractice obj2 = new BlocksPractice();
	    }
}
	


