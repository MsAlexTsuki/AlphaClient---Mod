package com.alpharip.staffmod.detectioncenter.graph;
/** Feature-specific domain algorithms for DetectionGraph: breadth-first graph reachability. */
public final class GraphEngine {
 public boolean isReachable(java.util.Map<String,java.util.Set<String>> graph,String start,String target){
 if(start==null||target==null||graph==null)return false;java.util.Set<String> seen=new java.util.HashSet<String>();java.util.ArrayDeque<String> queue=new java.util.ArrayDeque<String>();queue.add(start);
 while(!queue.isEmpty()){String node=queue.removeFirst();if(target.equals(node))return true;if(!seen.add(node))continue;java.util.Set<String> next=graph.get(node);if(next!=null)for(String n:next)if(n!=null&&!seen.contains(n))queue.addLast(n);}return false;
}
}