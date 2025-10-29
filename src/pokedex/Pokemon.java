package pokedex;

import java.util.Random;	


public abstract class Pokemon {
	private String nom;
	private int niveau;
	private static final int niveauMax = 10;
	protected int hp;
	private int atk;
	private TypePokemon type;
	private static Random r = new Random();
	
	
	public enum TypePokemon{
		Eau, Feu, Herbe;
		
		public String getType(){
			return this.name();
		}
	}
	
	public Pokemon(String n, TypePokemon type){
		this.nom = n;
		this.niveau = r.nextInt(1, 11);
		this.hp = 2 * this.niveau;
		this.atk = (this.niveau / 2) + 1;
		this.type = type;
	}
	
	public String getNom() {
		return this.nom;
	}
	
	public int getNiveau() {
		return this.niveau;
	}
	
	public int getHp() {
		return this.hp;
	}
	
	public int getAtk() {
		return this.atk;
	}
	
	public TypePokemon getType() {
		return this.type;
	}
	
	
	public boolean isKo() {
		if(getHp() == 0) {
			return true;
		}
		return false; 
	}
	
	public void soigner() {
		this.hp = 2 * this.getNiveau();
	}
	
	
	public abstract void attaquer(Pokemon p);
	
	public abstract void subir(Pokemon p);
	
	public String toString() {
		String ch = "";
		ch += " Je m'appelle " + this.getNom() + " !\n"; 
		ch += "   je suis de niveau " + this.getNiveau() + "\n";
		ch += "   j'ai " + this.getHp() + " points de vie" + "\n";
		ch += "   mon attaque de base est de " + this.getAtk() + "\n";
		ch += "	Je suis de type " + this.getType() + "\n";
		return ch;
		
	}
	
	private String prefixe() {
		return "[Pokemon " + this.getNom() + "] " ;
	}
	
	public void log(String msg) {
		System.out.println(prefixe() + msg);
	}
	
}
