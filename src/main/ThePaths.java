package main;

import java.util.ArrayList;

public class ThePaths {
	public int[][] Maze;
	public int[] nolikey;// every tile that enemies should avoid cuz its a wall or whatever.
	public ArrayList<int[]> moves;
	
	boolean[][][] found;  
	//a list of 2 bools for each tile. 
	//tiles explored already -> 1st bool=true
	//tiles are current explorers -> 2nd bool=true
	
	int[][][] mymotha;
	
	
	public int[][] getMaze() {
		return Maze;
	}

	public void setMaze(int[][] maz) {
		Maze = maz;
	}
	public ThePaths(Player p) {
		Maze  = GamePanel.getMapR();
			
			found = new boolean[Maze.length][Maze[0].length][2];   
			mymotha=new int[Maze.length][Maze[0].length][2]; 
			nolikey = new int[] {};
	}
	
	public void beginsrch(int i, int j, int[] target) {     //start ccord
		found = new boolean[Maze.length][Maze[0].length][2];   
		mymotha=new int[Maze.length][Maze[0].length][2]; 
		ArrayList<int[]> a=new ArrayList<int[]>();
		a.add(new int[]{i,j});
		boolean b=false;
		do {
		b=explore(a, target);
		a.clear();
		for(int n=0;n<Maze.length;n++)
			for(int m=0;m<Maze[0].length;m++) {
				if(found[n][m][1])
					a.add(new int[] {n,m});
				}
		}while(!b);
		ArrayList<int[]> res=new ArrayList<int[]>();
		moves=finalpath(target, new int[] {i,j}, res, 50);     
		//change 11 and 4 to wherev player is at
		//change 5, 20 to wherev enemy starts from
	}
	
	public boolean isfree(int x) {
		for(int i=0;i<nolikey.length;i++)
			if(x==nolikey[i])
				return false;
		return true;
	}
		public boolean explore(ArrayList<int[]> lookers, int[] targ) {   //
			for(int i=0;i<lookers.size();i++)   {
				int[] curtile=lookers.get(i);
				int r = curtile[0];
				int c = curtile[1];
				if(Math.abs(r-targ[0])==targ[0] && c==targ[1])
					return true;				
				if(r+1<Maze.length && !found[r+1][c][0] && isfree(Maze[r+1][c])) {
					found[r+1][c][0]=true;
					found[r+1][c][1]=true;
					mymotha[r+1][c]=new int[] {r,c};
				}
				if(r-1>=0 && !found[r-1][c][0] && isfree(Maze[r-1][c])) {
					found[r-1][c][0]=true;
					found[r-1][c][1]=true;
					mymotha[r-1][c]=new int[] {r,c};
				}
				if(c+1<Maze[0].length && !found[r][c+1][0] && isfree(Maze[r][c+1])) {
					found[r][c+1][0]=true;
					found[r][c+1][1]=true;
					mymotha[r][c+1]=new int[] {r,c};
				}
				if(c-1>=0 && !found[r][c-1][0] && isfree(Maze[r][c-1])) {
					found[r][c-1][0]=true;
					found[r][c-1][1]=true;
					mymotha[r][c-1]=new int[] {r,c};
				}
			}
			for(int i=0;i<lookers.size();i++)   {
				int[] curtile=lookers.get(i);
				int r = curtile[0];
				int c = curtile[1];
				//found[r][c][0]=true;
				found[r][c][1]=false;
			}
			return false;
		}
//check
		public ArrayList<int[]> finalpath(int[] currtile, int[] start, ArrayList<int[]> res, int fail) {
			if(!(currtile[0]==start[0] && currtile[1]==start[1])&& fail>0) {              //.equals doesnt work for sm reason
				res.add(0, new int[] {currtile[0]-mymotha[currtile[0]][currtile[1]][0], 
						              currtile[1]-mymotha[currtile[0]][currtile[1]][1]});
				
				return finalpath(mymotha[currtile[0]][currtile[1]], start, res, fail-1);
			}
			return res;
		}
}