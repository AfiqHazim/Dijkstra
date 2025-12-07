import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;

public class Graph {//probably get all nodes, and then ask distance from each node to all other nodes, so it doesnt duplicate fake nodes seperately. if there is no connection from the node to this other node, then input -1
	
	//have list of all nodes
	ArrayList<Node> Nodes= new ArrayList<Node>();
	HashMap<Node,HashMap<Node,Integer>> neighbouringNodes = new HashMap<Node,HashMap<Node,Integer>>();
	//initialize every node through this interface
	public Graph() throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    
	    String nodeName;
		//loop get all node until the input is -1
		System.out.println("---Create The Graph---\n(The first Node entered will be the starting point. The last Node entered will be the target point.)");
		do {
			System.out.println("Enter a new Node (Quit:-1) ---");
			nodeName= br.readLine();
			Node thisNode = new Node(nodeName);
			Nodes.add(thisNode);
		}while(!nodeName.equals("-1"));
		//remove the -1 node in the list
		Nodes.remove(Nodes.size()-1);
		
		HashMap<LinkedHashSet<Node>,Integer> edgesHash= new HashMap<LinkedHashSet<Node>,Integer>();
	    
	    for(Node i : Nodes) {//try to get the edges using set in a hashmap as key so that if the pair has already existed, then there is no need to ask
			for(Node j: Nodes) {
				if(i==j) {
					continue;
				}
				LinkedHashSet<Node> dummyset = new LinkedHashSet<>();
				dummyset.add(i);
				dummyset.add(j);
				Integer weight;
				if(edgesHash.keySet().contains(dummyset)) {
					continue;
				}else {
					System.out.println("Distance from "+i.name+" Node to "+j.name+" Node-->\n(If Doesn't Connect Then Input -1)");
					weight = Integer.parseInt(br.readLine());
					edgesHash.put(dummyset,weight);
				}
			}
		}
	    
	    //now for every edges that exist, loop twice(once to give value to first element's neighbour node and once for the next element)
	    for(Node node : Nodes) {
	    	neighbouringNodes.put(node, null);
	    }
	    for(LinkedHashSet<Node> set:edgesHash.keySet()) {
	    	if (edgesHash.get(set)==-1) {
	    		continue;
	    	}else{
	    		HashMap<Node,Integer> dummy = new HashMap<Node,Integer>();
		    	dummy.put(set.getLast(), edgesHash.get(set));
		    	if(neighbouringNodes.get(set.getFirst())!=null) {
		    		neighbouringNodes.get(set.getFirst()).putAll(dummy);
		    	}else {
		    		neighbouringNodes.put(set.getFirst(), dummy);
		    	}
		    	
		    	HashMap<Node,Integer> dummy1 = new HashMap<Node,Integer>();
		    	dummy1.put(set.getFirst(), edgesHash.get(set));
		    	if(neighbouringNodes.get(set.getLast())!=null) {
		    		neighbouringNodes.get(set.getLast()).putAll(dummy1);
		    	}else {
		    		neighbouringNodes.put(set.getLast(), dummy1);
		    	}
	    	}
	    }
	    
	    /* ---debugging---
	     * for(Node i : neighbouringNodes.keySet()) {
	    	System.out.print(i.name+"("+i.hashCode()+")-->");
	    	for(Node j: neighbouringNodes.get(i).keySet()) {
	    		System.out.print(j.name+":");
	    		System.out.print(neighbouringNodes.get(i).get(j)+",");
	    	}
	    	System.out.print("\n");	
	    }*/
	}
	//create method to find shortest path using dijkstra class
	public void shortestPath(Graph graph,Node source,Node target) throws IOException{
		Dijkstra dijk = new Dijkstra();
		//print the shortest Path Estimation Value
		System.out.println("Shortest Path Estimation-->"+dijk.shortestPath(graph, source, target));
		//print the path
		Node currentNodeForPath = target;
		System.out.print(target.name);
		while(currentNodeForPath!=source) {
			System.out.print("<--");
			currentNodeForPath = currentNodeForPath.previousNode;
			System.out.print(currentNodeForPath.name);
		}
		
	}

}
