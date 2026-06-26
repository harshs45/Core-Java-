package in.java;

import java.util.PriorityQueue;

public class PriorityQueuedemo {
	public static void main(String[] args) {
		PriorityQueue<Integer>  q = new PriorityQueue<Integer>();
		q.add(20);
		q.add(30);
		q.add(80);
		q.add(60);
		q.add(10);
		
		
		System.out.println(q);
	}

}
