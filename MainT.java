package programing;

public class MainT {
public static void main(String[] args) {
	BTree bt = new BTree();
	bt.add(18);
	bt.add(25);
	bt.add(38);
	bt.add(25);
	bt.add(22);
	bt.add(30);
	bt.add(15);
	bt.add(42);
	bt.printInOrder();
	bt.printPreOrder();
	bt.printPostOrder();
	System.out.println("height of tree is "+ bt.height());
	System.out.println("number of leaf nodes "+bt.noOfLeafNodes());
	System.out.println("min value is "+bt.minValue());
	System.out.println("max value is "+bt.maxValue());
	System.out.println("sum of nodes are "+bt.sum());
	System.out.println(bt.search(38));
	System.out.println(bt.search(35));
	bt.delete(22);
	bt.printInOrder();
	bt.printPreOrder();
	bt.printPostOrder();
	bt.levelOrder();
}
}
