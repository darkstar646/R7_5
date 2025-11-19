
public class BallGame extends MyFrame2 {
    public static void main(String[] args) {
    	MyFrame2 frame1=new BallGame();
		frame1.setSize(500,500);
    }

    /*中心座標 (cx, cy) および半径 r の円を描画(色を整数 c = 0, 1, 他で指定)
    public void fillCircleWithCC(int cx, int cy, int r, int c) {
        // TODO
    	if(c%3==0) {
    		setColor(255, 0, 0);
    	}else if(c%3==1) {
    		setColor(0, 255, 0);
    	}else{
    		setColor(0, 0, 255);
    	}
    	fillOval(cx-r,cy-r,2*r,2*r);
    }
    */

    public void run() {

        int r = 5;     // 移動する円の半径
        int c = 1;     // 移動する円の色(0 → 赤, 1 → 黄緑, 他 → 青)
        int n = 2;

        int bx = 50;   // 四角形の左端の x 座標
        int by = 100;  // 四角形の上端の y 座標
        int w = 300;   // 四角形の幅
        int h = 230;   // 四角形の高さ

        int x0 = bx + r;      // 移動する円の中心 x 座標の最小値
        int x1 = bx + w - r;  // 移動する円の中心 x 座標の最大値
        int y0 = by + r;		//移動する円の中心 y 座標の最小値
        int y1 = by + h - r;	//移動する円の中心 y 座標の最大値
        int xA = 55 + 5*n + r;      // 移動する円Aの中心 x 座標
        int yA = 105 + 5*n + r;      // 移動する円Aの中心 y 座標
        //int xB = 105 + 5*n + r;      // 移動する円Bの中心 x 座標
        //int yB = 155 + 5*n + r;      // 移動する円Bの中心 y 座標
        
        /*
        int dx = 5;    // 単位時間あたりの x 座標の変化量
        int dy = 0;    // 単位時間あたりの y 座標の変化量
        */

        int animeT = 300;   // アニメーションの総コマ数
        double wtime = 0.1; // sleep に与える待機時間(コマの切り替えの間隔)
        
        Ball ballA=new Ball(xA,yA,5,5,5,c);
        
        //Ball ballB=new Ball(xB,yB,-5, 5,5, c);

        for (int t = 0; t <= animeT; t++) {
            clear();   

            setColor(225, 225, 225);
            fillRect(bx, by, w, h);  // 円が移動する範囲を示す四角形を描画

            ballA.draw(this);
            ballA.move();
            //ballB.draw(this);
            //ballB.move();
            
            /*
            xA += ballA.dx;  // x 座標の変化
            yA += ballA.dy;  // y 座標の変化
            */
            /*
            xB += ballB.dx;  // x 座標の変化
            yB += ballB.dy;  // y 座標の変化
            */


            if (ballA.x >= x1) {       // 右の壁に到達
            	ballA.dx = -5;
            	ballA.c++;
            } 
            else if (ballA.y>=y1){ // 下の壁に到達
            	ballA.dy = -5;
            	ballA.c++;
            }
            else if (ballA.x <= x0){ // 左の壁に到達
            	ballA.dx = 5;
            	ballA.c++;
            }
            else if (ballA.y<=y0){ // 上の壁に到達
            	ballA.dy = 5;
            	ballA.c++;
            }
            /*
            if (ballB.x >= x1) {   //右の壁に到達
            	ballB.dx = -5;
                ballB.c++;
            } 
            else if (ballB.y>=y1){ // 下の壁に到達
            	ballB.dy = -5;
                ballB.c++;
            }
            else if (ballB.x <= x0){ // 左の壁に到達
            	ballB.dx = 5;
                ballB.c++;
            }
            else if (ballB.y<=y0){ // 上の壁に到達
            	ballB.dy = 5;
                ballB.c++;
            }
            */
 
            sleep(wtime);
        }
    }
}

