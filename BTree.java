package programing;

import java.util.LinkedList;
import java.util.Queue;

public class BTree {

	class Node{
		int data;
		Node left;
		Node right;
		Node(int data){
			this.data = data; 
		}
	}
	Node root;
	boolean add(int data)
	{
		Node n = new Node(data);
		if(root == null) {
			root = n;
			return true;
		}
		Node t = root;
		while(true) {
			if(data < t.data) {
				if(t.left == null) {
					t.left=n;
					return true;
				}
				t=t.left;
			}else if(data>t.data){
					if(t.right == null) {
						t.right=n;
						return true;
					}
					t=t.right;
				}
			else return false;
		}
	}
	void printInOrder() {
		System.out.println("InOrder");
		inOrder(root);
		System.out.println();
	}
	void inOrder(Node rt)
	{
		if(rt==null)
			return;
		inOrder(rt.left);
		System.out.print(rt.data+" ");
		inOrder(rt.right);
	}
	void printPreOrder() {
		System.out.println("PreOrder");
		preOrder(root);
		System.out.println();
	}
	void preOrder(Node rt)
	{
		if(rt==null)
			return;
		System.out.print(rt.data+" ");
		preOrder(rt.left);
		preOrder(rt.right);
	}
	void printPostOrder() {
		System.out.println("PostOrder");
		postOrder(root);
		System.out.println();
	}
	void postOrder(Node rt)
	{
		if(rt==null)
			return;
		postOrder(rt.left);
		postOrder(rt.right);
		System.out.print(rt.data+ " ");
	}
	public int height()
	{
		return getHeight(root);
	}
	private int getHeight(Node rt)
	{
		if(rt==null)
			return -1;
		int lefth=getHeight(rt.left);
		int righth=getHeight(rt.right);
		return Math.max(lefth,righth)+1;
	}
	public int noOfLeafNodes() {
		return noOfLeafNodes(root);
	}
	private int noOfLeafNodes(Node rt) {
		if(rt == null)
			return 0;
		if(rt.left == null&&rt.right == null)
			return 1;
		return noOfLeafNodes(rt.left)+ noOfLeafNodes(rt.right);
	}
	int minValue() {
		Node rt = root;
		while(rt.left != null) {
			rt = rt.left;
		}
		return rt.data;
	}
	int maxValue() {
		Node rt = root;
		while(rt.right != null) {
			rt = rt.right;
		}
		return rt.data;
	}
	int sum() {
		return sumOfNodes(root);
	}
	int sumOfNodes(Node rt) {
		if(rt == null) {
			return 0;
		}
		return sumOfNodes(rt.left)+sumOfNodes(rt.right)+rt.data;
	}
	public boolean search(int key) {
		return search(root,key);
	}
	public boolean search(Node rt,int key) {
		if(rt == null)
			return false;
		if(rt.data == key)
			return true;
		if(key<rt.data)
			return search(rt.left,key);
		else
			return search(rt.right,key);
	}
	public  void delete(int key)
	{
		root = delete(root,key);
	}
	private Node delete(Node rt,int key) {
		if(rt == null)
			return null;
		if(key<rt.data)
			rt.left=delete(rt.left,key);
		else if(key>rt.data)
			rt.right=delete(rt.right,key);
		else {
			if(rt.right == null)
				return rt.left;
			if(rt.left == null)
				return rt.right;
			
			int min = minValue(rt.right);
			rt.data = min;
			rt.right = delete(rt.right,min);
		}
		return rt;
	}
	private int minValue(Node rt) {
		while(rt.left != null) {
			rt = rt.left;
		}
		return rt.data;
	}
	public void levelOrder() //BFS
	{
		if(root == null)
			return;
		Queue<BTree.Node> q = new LinkedList<BTree.Node>();
		q.add(root);
		while(!q.isEmpty())
		{
			Node n = q.poll();
			System.out.println(n.data+ " ");
			if(n.left!=null);
			q.add(n.left);
			if(n.right!=null)
				q.add(n.right);
			
		}
	}
}


