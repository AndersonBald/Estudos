package umjogo.Modelo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;


import javax.swing.ImageIcon;
import javax.swing.Timer;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
public class Player implements ActionListener{
	
	private int x,y;
	private int dx,dy;
	private Image imagem;
	private int altura, largura;
	private List <Tiro> tiros;
	private boolean isVisivel, isTurbo;
	private Timer timer;
	
	public Player() {
		this.x = 100;
		this.y = 100;
		isVisivel = true;
		isTurbo = false;
		tiros = new ArrayList<Tiro>();
		
		timer = new Timer(5000, this);
		timer.start();
		
	}
	
	

	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (isTurbo() == true) {
		    turbo(); 
		    
		    
		
	    }
	    
		if (isTurbo() == false) {
		    load();
	    }

	}
	public void load() {
		
		ImageIcon referencia = new ImageIcon("res\\moto.png");
		imagem = referencia.getImage();
		
		altura = imagem.getHeight(null);
		largura = imagem.getWidth(null);
		
	}
	
	public void update() {
		x += dx;
		y += dy;
	}
	
	public void tiroSimples() {
		this.tiros.add(new Tiro(x+largura, y + (altura/2)));
	}
	
	public void turbo() {
		isTurbo = true;
		ImageIcon referencia = new ImageIcon("res\\");
		imagem = referencia.getImage();
	}
	
	
	
	public Rectangle getBounds() {
    	return new Rectangle(x,y,largura,altura);
    }
	
    public void keyPressed(KeyEvent tecla){
	  int codigo = tecla.getKeyCode();
	
	  if (codigo == KeyEvent.VK_I){
		  if(isTurbo == false) {
			  
		  turbo();
	      }
	  }
	  if (codigo == KeyEvent.VK_U){
			if (isTurbo == false) {
			    tiroSimples();
	}
	  }
			
			
	  if (codigo == KeyEvent.VK_W){
		dy=-3;
	}
	   if (codigo == KeyEvent.VK_S){
		dy=3;
	}
	   if (codigo == KeyEvent.VK_A){
		dx=-3;
	}
	   if (codigo == KeyEvent.VK_D){
		dx=3;
	}

}

public void keyReleased(KeyEvent tecla){
	int codigo = tecla.getKeyCode();
	
	if (codigo == KeyEvent.VK_W){
		dy=0;
	}
	if (codigo == KeyEvent.VK_S){
		dy=0;
	}
	if (codigo == KeyEvent.VK_A){
		dx=0;
	}
	if (codigo == KeyEvent.VK_D){
		dx=0;
	}

}

public boolean isTurbo() {
	return isTurbo;
}

public boolean isVisivel() {
	return isVisivel;
}

public void setVisivel(boolean isVisivel) {
	this.isVisivel = isVisivel;
}

public int getX() {
	return x;
}

public int getY() {
	return y;
}

public Image getImagem() {
	return imagem;
}

public List<Tiro> getTiros() {
	return tiros;
}



}














