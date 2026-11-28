package zeldaminiclone;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class Inimigo extends Rectangle{
	
	public int spd = 1;
	public int right = 1, up = 0, down = 0, left = 0 , shoot = 0;
	public int dir = 1;
	public int diry = 1;
	
	//Sprites
	
	public boolean player_side_sprite = false;
	public boolean player_front_sprite = true;
	public boolean player_back_sprite = false;
	
	public boolean facingRight = true;
	
	public boolean inimigo_front_sprite = true; 
	
	public int curAnimation = 0;
	public int curFrames = 0;
	public int targetFrames = 15;
	
	//Projeteis
	
	public static List<Bullet> bullets = new ArrayList<>();
	
	
	public Inimigo(int x, int y) {
		super(x,y,32,32);
	}
	
	// ele vai atrás do persongaem 
	// se a posição dele for menor que a posição do player, ele vai tentar chegar a essa posição
	public void perseguirPlayer() {
		Player p = Game.player;
		
		if(x < p.x) {
			x+=spd;
		} else if (x > p.x) {
			x-=spd;
		}
		
		if(y < p.y) {
			y+=spd;
		}else if(y > p.y) {
			y-=spd;
		}
	}
		
	public void tick() {
		
		perseguirPlayer();
		boolean moved = true;
		/*if(right == 1 && World.isFree(x+spd, y)) {
			x++;
		}*/
		
		//05:07 - curso danki
		
		
		
		if(moved) {
			curFrames++;
			if(curFrames == targetFrames) {
				curFrames = 0;
				curAnimation++;
				if(curAnimation == Spritesheet.inimigo_front.length) {
					curAnimation = 0;
				}
				/*if(curAnimation == Spritesheet.player_side.length) {
					curAnimation = 0;
				}
				if(curAnimation == Spritesheet.player_back.length) {
					curAnimation = 0;
				}*/
			}			
		}
		
		/*if(shoot) {
			shoot = false;
			bullets.add(new Bullet(x,y,dir,diry));
		}*/
		
		for(int i = 0; i < bullets.size(); i ++) {
			bullets.get(i).tick();
		}
		
		
	}
	
	public void render(Graphics g) {
		/*g.setColor(Color.blue);
		g.fillRect(x, y, width, height);*/
	   /* if (player_side_sprite) {
	        if (facingRight) {
	            g.drawImage(Spritesheet.player_side[curAnimation],
	                        x + width, y, -width, height, null);
	        } else {
	            g.drawImage(Spritesheet.player_side[curAnimation],
	                        x, y, width, height, null);
	        }
	    } */
	    if (inimigo_front_sprite) {
	        g.drawImage(Spritesheet.inimigo_front[curAnimation],
	                    x, y, width, height, null);
	    }
	    /*else if (player_back_sprite) {
	    	g.drawImage(Spritesheet.player_back[curAnimation], x, y, width, height, null);
	    }*/
	    
	    for(int i = 0; i < bullets.size(); i ++) {
			bullets.get(i).render(g);
		}
	}
}
