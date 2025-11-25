//R8_2
public class Face {
	int x,y,vx,w,h;
	public Face(int x, int y, int vx ,int w, int h) {
		this.x=x;
		this.y=y;
		this.vx=vx;
		this.w=w;
		this.h=h;
	}
	public void draw(MyFrame2 frame) {
		frame.fillOval(x,y,2*w/5,4*h/6);
		frame.fillOval(x+3*w/5,y,2*w/5,4*h/6);
		frame.fillRect(x,y+5*h/6,5*w/5,h/6);
	}
	public void move() {
		x+=vx;
	}
	public void moveOrigin() {
		x=0;
	}
	
	/*Faceクラスのテスト
	public static void main(String[] Args) {

	       int ww = 400, wh = 400;  // ウィンドウの幅と高さ 
	       int x = 150;             // 顔の左端 x 座標
	       int y = 150;             // 顔の上端 y 座標

	       int w = 100;             // 顔の幅
	       int h = 120;             // 顔の高さ

	       MyFrame2 f = new MyFrame2();

	       Face face = new Face(x, y ,w, h);
	       face.draw(f);

	       int wu = w/5;
	       int hu = h/6;

	       f.setColor(255, 0, 0);
	       for (int i = 0; i <= 5; i++) {
	           f.drawLine(x + i*wu , 0, x+ i*wu, wh);
	       }
	       for (int i = 0; i <= 6; i++) {
	           f.drawLine(0, y + i*hu, ww, y + i*hu);
	       }
	   }
	   */
}
