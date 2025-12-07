import java.util.ArrayList;
import java.util.HashMap;

public class Dijkstra {//fix to use the graph's property instead of the node object property
    //inspired by https://www.youtube.com/watch?v=EFg3u_E6eHU
    //create node class, each node has
	//- <neighbouring nodes, with weighted edge value> and previous node
	//- create method to get the neighbouring nodes
	
	//create graph
	//consists of nodes that connects
	
	public Integer shortestPath(Graph graph1,Node source,Node target){
		//the list of unexplorednode
		Node sourceNode = source;// get source node from graph all node list, because in input, we might only get a new node that has no relation to the node
		Node targetNode = target;// get target node from graph all node list
		ArrayList<Node> unexploredNodes = graph1.Nodes;
		
		HashMap<Node,Integer> shortestEstimation = new HashMap<Node,Integer>();
		for (Node i : unexploredNodes) {
			 shortestEstimation.put(i, Integer.MAX_VALUE);
		}
		
		//hashmap with node and the value of shortes value found so far and previous node(null at first)
		//initialize every node's shortes value with infinity
		//but the source node's is 0
		shortestEstimation.remove(sourceNode);
		shortestEstimation.put(sourceNode,0);
		sourceNode.shortestEstimation=0;
		
		//create list of explored node
		ArrayList<Node> exploredNodes = new ArrayList<Node>();
		//create the unexplored node
		
		//dijkstra updates estimates and choose the next vertex
		
		Node currentNode = source;
		//do
		do {
			//loop for adjacent node to the current node
			for (Node j : graph1.neighbouringNodes.get(currentNode).keySet()) {
				//if the adjacent node is in unexplored,
				if(unexploredNodes.contains(j)) {
					//if currentnode.shortest estimate + current.node.adjacentnode.value < the adjacentnode.shortest value
					if(shortestEstimation.get(currentNode)+graph1.neighbouringNodes.get(currentNode).get(j)<shortestEstimation.get(j)) {
						//update the hashmap for the said adjacent node's shortest value and update its, previous node
						shortestEstimation.remove(j);
						shortestEstimation.put(j,shortestEstimation.get(currentNode)+graph1.neighbouringNodes.get(currentNode).get(j));
						j.previousNode= currentNode;
					}
				}
			}	    
			//endloop
			//put the current node in explored
			exploredNodes.add(currentNode);
			unexploredNodes.remove(currentNode);
			//change current node to the (unexplored with smallest so far value)

			Node smallestNode = null;//dijkstra gets the lowest from all the unexplored, not just adjacent
			int smallestValue = Integer.MAX_VALUE;

			for (Node n : unexploredNodes) {
		        int est = shortestEstimation.get(n);
		        if (est < smallestValue) {
		            smallestValue = est;
		            smallestNode = n;
			    }
			}

			currentNode = smallestNode;
			//---debugging---
			//System.out.println("Current node: " + currentNode.name + " hash=" + currentNode.hashCode());
			
		}while((!exploredNodes.contains(targetNode)));
		//while the target node is not in explored node
		return shortestEstimation.get(targetNode);
		//return the target's node's shortest value and its, previous node(use it to trace back to source)
	}
}