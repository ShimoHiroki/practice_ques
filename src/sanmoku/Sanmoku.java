package sanmoku;

import java.util.Scanner;

class Point{
	int x;
	int y;
	
	Point(int x,int y){
		this.x = x;
		this.y = y;
	}
	
}

public class Sanmoku {
	
	public static boolean wincheck(String[][] bann, int r, int c, int dr, int dc,int size,String mark) {
	    int winCount = size; // size分並んだら勝ち
	    for (int n = 0; n < winCount; n++) {
	        int nr = r + (dr * n);
	        int nc = c + (dc * n);
	        
	        if (nr < 0 || nr >= bann.length || nc < 0 || nc >= bann[0].length || !bann[nr][nc].equals(mark)) {
	            return false;
	        }
	    }
	    return true;
	}
	
	public static Point getReach(String[][] bann, int r, int c, int dr, int dc,int size,String turnmark,String emark) {
		int winCount = size;
		int markcount = 0;
		Point emptypoint = null;
		for(int n = 0; n < winCount; n++) {
			int nr = r + (dr * n);
			int nc = c + (dc * n);
			
	        if (nr < 0 || nr >= bann.length || nc < 0 || nc >= bann[0].length) {
	        	
	            return null;
	            
	        }
			
	        if(bann[nr][nc].equals(turnmark)) {
	        	
	        	markcount++;
	        	
	        }else if(!bann[nr][nc].equals(turnmark) && !bann[nr][nc].equals(emark)) {
	        	
	        	emptypoint = new Point(nr, nc);
	        	
	        }
	        
		}
        
        if(markcount == (winCount - 1) && emptypoint != null) {
        	
        	return emptypoint;
        	
        }
		
		
		return null;
	}
	
	public static void main(String[] args) throws Exception{
		Scanner sc = new Scanner(System.in);
		int count = 1;
		int turncnt = 0;
		int battle;
		int choice;
		int size = 0;
		boolean jun = true;
		boolean result = false;
		boolean cpu = false;
		boolean sente = true;
		boolean hennkou = false;
		String umark;
		String emark;
		String sizetmp;
		
		System.out.println("五目並べをやろう！");
		System.out.println("マークを決められるよ！");
		System.out.println("自分のマークを入力してね！何も入力しないと〇になるよ！");
		
		umark = sc.nextLine();
		
		if(umark == "") {
			umark = "〇";
		}
		
		System.out.println("相手のマークを入力してね！何も入力しないと×になるよ！");
		
		do {
			emark = sc.nextLine();
			
			if(emark == "") {
				emark = "×";
			}
			
			if(emark.equals(umark)) {
				
				System.out.println("同じマークの入力はやめてね！");
				continue;
			}
			
		}while(emark.equals(umark));
		

		
		System.out.println("次は碁盤のサイズ！数字を入力してね！何も入力しないと3×3のマスだよ！");
		
		do {
			
		sizetmp = sc.nextLine();
			
		if(sizetmp != "") {
			
			try {
				
				size = Integer.parseInt(sizetmp);
				hennkou = true;
				
			}catch(Exception e) {
				
				System.out.println("数字を入力してね！");
				
			}
		}else {
			
			size = 3;
			hennkou = true;
			
		}
		}while(!hennkou);
			
		
		String bordermark = "+-";
		String border = bordermark.repeat((size * 2));
		String[][] bann = new String[size][size];
		
		//碁盤の初期化
		for (int i = 0; i < bann.length; i++) {
			
			for (int j = 0; j < bann.length; j++) {
				
				bann[i][j] = String.valueOf(count);
				count++;
				
			}
			
		}
		System.out.println("CPU対戦かプレイヤー対戦か選んでね！");	
		System.out.println("CPU対戦:1プレイヤー対戦:2");
		battle = sc.nextInt();
		sc.nextLine();
		
		if(battle == 1)cpu = true;
		
		System.out.println("先手後手を決めます！");
		sente = Coin.toss();
		
		if(!sente) {
			jun = false;
		}
		
		do {
			//碁盤の表示処理
			for (String[] strings : bann) {
				
				System.out.println(border);
				
				for (String strings2 : strings) {
					
					System.out.print("|"+strings2+"|");
					
				}
				
				System.out.println();
				
			}	
				System.out.println(border);
				
				if(jun) {
					
					System.out.println(umark +"の番！置きたい番号は？");
					choice = sc.nextInt();
					sc.nextLine();
					
				}else {
					
					if(cpu) {
						
						
						if(!bann[bann.length / 2][bann.length / 2].equals(umark) && !bann[bann.length / 2][bann.length / 2].equals(emark)) {
							
							choice = Integer.parseInt(bann[bann.length / 2][bann.length / 2]);
							
						}else {
							Point AIpoint = null;
							
							tmserch:
							for (int i = 0; i < bann.length; i++) {
								
								for (int j = 0; j < bann.length; j++) {
									//自分が勝利できる箇所の捜索
									AIpoint = getReach(bann, i, j, 1, 0, size, emark, umark);
									if(AIpoint == null)AIpoint = getReach(bann, i, j, 1, 1, size, emark,umark);
									if(AIpoint == null)AIpoint = getReach(bann, i, j, 0, 1, size, emark,umark);
									if(AIpoint == null)AIpoint = getReach(bann, i, j, 1, -1, size, emark,umark);
									
									
									if (AIpoint != null) break tmserch; 
								}
							}
							
							
							emserch:
							for (int i = 0; i < bann.length; i++) {
								
								for (int j = 0; j < bann.length; j++) {
									//相手が勝利しそうな箇所の捜索
									AIpoint = getReach(bann, i, j, 1, 0, size, umark, emark);
									if(AIpoint == null)AIpoint = getReach(bann, i, j, 1, 1, size, umark,emark);
									if(AIpoint == null)AIpoint = getReach(bann, i, j, 0, 1, size, umark,emark);
									if(AIpoint == null)AIpoint = getReach(bann, i, j, 1, -1, size, umark,emark);
									
									
									if (AIpoint != null) break emserch; 
								}
							}
							
							if(AIpoint != null) {
								
								choice = Integer.parseInt(bann[AIpoint.x][AIpoint.y]);
								
							}else {
								
								choice = (int)(Math.random() * (count - 1)) + 1;
								
							}
							
						}
						
						
						
					}else {
						
						System.out.println(emark + "の番！置きたい番号は？");
						choice = sc.nextInt();
						sc.nextLine();
						
					}
					
				}
				
			
			//指定位置の判定
			int col = (choice - 1) / bann.length;
			int row = (choice - 1) % bann.length;
			
			
			//置けるかの判定
				
			if(choice < 1 || choice > (bann.length * bann.length) || bann[col][row].equals(umark) || bann[col][row].equals(emark)) {
				
				if(jun || !cpu) {
					
					System.out.println("選べません！もう一度！");
					
				}
				
				continue;	
			}
			
			bann[col][row] = jun ? umark:emark;
			jun = !jun;
			
			
			//勝利判定
			for (int i = 0; i < bann.length; i++) {
				String mark;
				
				for (int j = 0; j < bann.length; j++) {
					
					mark = bann[i][j];
					
					if(mark.equals(umark) || mark.equals(emark)) {
						
						if(wincheck(bann, i, j, 1, 0, size, mark) ||
							wincheck(bann, i, j, 0, 1, size, mark) ||
							wincheck(bann, i, j, 1, 1, size, mark) ||
							wincheck(bann, i, j, 1, -1, size, mark)) {
							
							result = true;
						}
						
						
					}else {
						
						continue;
						
					}
				}
			}
			
			turncnt++;
			
			}while(!result && turncnt < (bann.length * bann.length));
			sc.close();
			
			for (String[] strings : bann) {
				System.out.println(border);
				for (String strings2 : strings) {
					System.out.print("|"+strings2+"|");
				}
				System.out.println();
			}	
			System.out.println(border);
			
			if (result) {
			    String winner = !jun ? umark : emark;
			    System.out.println(winner + "の勝利です！");
			} else {
			    System.out.println("引き分けです！");
			}	
		}
}
