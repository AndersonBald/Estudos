package umjogo.Modelo;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Fase extends JPanel implements ActionListener {

	private Image fundo;
	private Player player;
	private Timer timer;
	private List<Inimigo1> inimigo1;
	private List<Estrela> estrela;
	private boolean emJogo;

	public Fase() {
		setFocusable(true);
		setDoubleBuffered(true);

		ImageIcon referencia = new ImageIcon("res\\outro careca.png");
		fundo = referencia.getImage();

		player = new Player();
		player.load();

		addKeyListener(new TecladoAdapter());

		timer = new Timer(5, this);
		timer.start();

		inicializaInimigos();
		inicializaEstrela();
		emJogo = true;

	}

	public void inicializaInimigos() {
		int coordenadas[] = new int[40];
		inimigo1 = new ArrayList<Inimigo1>();

		for (int i = 0; i < coordenadas.length; i++) {
			int x = (int) (Math.random() * 8000 + 1024);
			int y = (int) (Math.random() * 650 + 30);
			inimigo1.add(new Inimigo1(x, y));
		}
	}

	public void inicializaEstrela() {
		int coordenadas[] = new int[500];
		estrela = new ArrayList<Estrela>();
		
		for (int i = 0; i < coordenadas.length; i++) {
			int x = (int) (Math.random() * 1024 + 0);
			int y = (int) (Math.random() * 768 + 0);
			estrela.add(new Estrela(x, y));
		}		
	
	}
	
	
	
	
	public void paint(Graphics g) {
		Graphics2D graficos = (Graphics2D) g;
		if (emJogo == true) {
			graficos.drawImage(fundo, 0, 0, null);
			
			for (int p = 0; p < estrela.size();p++) {
				Estrela q = estrela.get(p);
				q.load();
				graficos.drawImage(q.getImagem(), q.getX(), q.getY(), this);
			}
			
			
			
			graficos.drawImage(player.getImagem(), player.getX(), player.getY(), this);

			List<Tiro> tiros = player.getTiros();
			for (int i = 0; i < tiros.size(); i++) {
				Tiro m = tiros.get(i);
				m.load();
				graficos.drawImage(m.getImagem(), m.getX(), m.getY(), this);
			}

			for (int o = 0; o < inimigo1.size(); o++) {
				Inimigo1 in = inimigo1.get(o);
				in.load();
				graficos.drawImage(in.getImagem(), in.getX(), in.getY(), this);
			}

		} else {
			ImageIcon fimjogo = new ImageIcon("res\\");
			graficos.drawImage(fimjogo.getImage(), 0, 0, null);
		}

		g.dispose();

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		player.update();
		if(player.isTurbo()) {
			timer.setDelay(2);
			
		}
		
		
		if (player.isTurbo() == false)
		timer.setDelay(5);{
			
		}
		
		
		for (int p = 0; p < estrela.size(); p++) {
			Estrela on = estrela.get(p);
			if(on.isVisivel()) {
				on.update();
			}else {
				estrela.remove(p);
			}
		}
		
		
		
		
		List<Tiro> tiros = player.getTiros();
		for (int i = 0; i < tiros.size(); i++) {
			Tiro m = tiros.get(i);
			if (m.isVisivel()) {
				m.update();
				if(player.isTurbo()) {
					tiros.get(i).setVELOCIDADE(-1);
					
				}
				
				if(player.isTurbo() == false) {
					tiros.get(i).setVELOCIDADE(2);
				}
				
			} else {
				tiros.remove(i);
			}
		}

		for (int o = 0; o < inimigo1.size(); o++) {
			Inimigo1 in = inimigo1.get(o);
			if (in.isVisivel()) {
				in.update();
			} else {
				inimigo1.remove(o);
			}
		}
		checarColisoes();
		repaint();

	}

	public void checarColisoes() {
		Rectangle formaMoto = player.getBounds();
		Rectangle formaInimigo1;
		Rectangle formaTiro;

		for (int i = 0; i < inimigo1.size(); i++) {
			Inimigo1 tempInimigo1 = inimigo1.get(i);
			formaInimigo1 = tempInimigo1.getBounds();
			if (formaMoto.intersects(formaInimigo1)) {
				if (player.isTurbo()) {
					tempInimigo1.setVisivel(false);
					
					
				}else {
				
				player.setVisivel(false);
				tempInimigo1.setVisivel(false);
				emJogo = false;
			    }
			
			}
			
		}
		List<Tiro> tiros = player.getTiros();
		for (int j = 0; j < tiros.size(); j++) {
			Tiro tempTiro = tiros.get(j);
			formaTiro = tempTiro.getBounds();
			for (int o = 0; o < inimigo1.size(); o++) {
				Inimigo1 tempInimigo1 = inimigo1.get(o);
				formaInimigo1 = tempInimigo1.getBounds();
				if (formaTiro.intersects(formaInimigo1)) {
					tempInimigo1.setVisivel(false);
					tempTiro.setVisivel(false);
				}

			}

		}

	}

	private class TecladoAdapter extends KeyAdapter {

		@Override
		public void keyPressed(KeyEvent e) {
			player.keyPressed(e);
		}

		@Override
		public void keyReleased(KeyEvent e) {
			player.keyReleased(e);
		}

	}

}
