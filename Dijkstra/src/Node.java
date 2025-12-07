public class Node {
	public Node previousNode= null;
	public String name;
	public Integer shortestEstimation;
	
	public Node (Integer num) {
		//initalize
		this.shortestEstimation=num;
	}
	public Node (String name) {
		//initalize
		this.name=name;
	}

}