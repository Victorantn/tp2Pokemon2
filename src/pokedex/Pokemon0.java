package pokedex;

import java.util.Random;	


public abstract class Pokemon {
	private String nom;
	private int niveau;
	private int hpbase;
	private int hp;
	private int atk;
	
	
	public Pokemon0(String n){
		Random r = new Random();
		this.nom = n;
		this.niveau = r.nextInt(1, 11);
		this.hpbase = 2 * this.niveau;
		this.hp = this.hpbase;
		this.atk = (this.niveau / 2) + 1;
	}
	
	public String getNom() {
		return this.nom;
	}
	
	public int getNiveau() {
		return this.niveau;
	}
	public int getHpBase() {
		return hpbase;
	}
	
	public int getHp() {
		return this.hp;
	}
	
	public int getAtk() {
		return this.atk;
	}
	
	public void setHp(int n) {
		this.hp = n;
	}
	
	
	public void setAtk(int n) {
		this.atk = n;
	}
	
	
	public boolean isKo() {
		if(getHp() == 0) {
			return true;
		}
		return false; 
	}
	
	public void soigner() {
		this.hp = this.hpbase;
	}
	
	
	public void attaquer(Pokemon0 p) {
		if(p.getHp() > this.getAtk()) {
			p.setHp(p.getHp() - this.getAtk());
		}
		else {
			p.setHp(0);
		}
	}
	
	public String toString() {
		String ch = "";
		ch += "[Pokemon " + this.nom + "] : Je m'appelle " + this.nom + " !\n"; 
		ch += "   je suis de niveau " + this.niveau + "\n";
		ch += "   j'ai  " + this.hp + " points de vie" + "\n";
		ch += "   mon attaque de base est de  " + this.atk + "\n";
		return ch;
		
	}
	
	public void log(String msg) {
		System.out.println(msg);
	}
	
}
