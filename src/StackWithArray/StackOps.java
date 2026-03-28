package StackWithArray;

import java.awt.im.InputMethodHighlight;

public class StackOps {
	private int n;
	private int[] stack;
	private int top;

	public StackOps(int n) {

		this.n = n;
		stack = new int[n];
		top = -1;
	}

	public void push(int n) {
		if (isFull()) {
			System.out.println("Stack is Overflow");
		}
		else {
			stack[++top]=n;
		}
		
	}

	public boolean isEmpty() {
		return top ==-1;
	}

	public boolean isFull() {
		return top == n;
	}
	
	public int peek() {
		return stack[top];
		
	}
	public int pop() {
		
		if(isEmpty()) {
			System.out.println("UnderFlow Of Stack");
		}
		else {
			return stack[top--];
		}
		return -1;
	}
	public void display() {
		if(isEmpty()) {
			System.out.println("Stack is empty");
		}
		else {
			System.out.println("Stack Element is display");
			for(int i = top ;i>=0;i--) {
				System.out.println(stack[i]);
			} 
		}
		
		
	}

}
