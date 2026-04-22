package sanmoku;

public class Coin {

		public static boolean toss() throws Exception{
			 // コインの回転パターン（アスキーアート）
	        String[] frames = {"( 先行 )", " | ", "( 後攻 )"," | "};
	        boolean menn = false;
	        
	        int result = (Math.random() > 0.5) ? 2 : 0;
	        System.out.println("コイントス開始！");
	        
	        int tosscnt = 5 + result;
	        
	        // 回転させるアニメーション
	        for (int i = 0; i < tosscnt; i++) {
	            // \r で行頭に戻して上書き
	            System.out.print("\r" + frames[i % frames.length]);
	            
	            // 100ミリ秒待機
	            Thread.sleep(100);
	        }
	        
	        // 最終結果の判定
	        String resultLabel = (result == 0) ? "先行":"後攻";
	        System.out.println("\r結果は... " + resultLabel + " です！");
	        
	        if(resultLabel.equals("先行")) {
	        	
	        	menn = true;
	        	
	        }else {
	        	
	        	menn = false;
	        	
	        }
	        
	        return menn;
		}
}
