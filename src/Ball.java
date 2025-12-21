

public class Ball {
	int x,y,dx,dy,r,c;
	public Ball(int x, int y,int dx, int dy,int r, int c) {
		this.x=x;	
		this.y=y;	
		this.dx=dx;	
		this.dy=dy;	
		this.r=r;	//円の半径
		this.c=c;	//円の色
	}
	public void draw(MyFrame2 frame) {
		if(c%3==0) {
			frame.setColor(255, 0, 0);
    	}else if(c%3==1) {
    		frame.setColor(0, 255, 0);
    	}else{
    		frame.setColor(0, 0, 255);
    	}
		
		frame.fillOval(x-r,y-r,2*r,2*r);
	}
	
	public void move() {
		x+=dx;
		y+=dy;
	}
}

