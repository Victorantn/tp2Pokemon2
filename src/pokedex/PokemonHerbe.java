package pokedex;

public class PokemonHerbe extends Pokemon {
	
	public PokemonHerbe(String n) {
		super(n, TypePokemon.Herbe);
	}
	
	public void attaquer(Pokemon p) {
		this.log("J'attaque " + p.getNom() + " : " + this.getType() + " VS " + p.getType());
		p.subir(this);	
		
			
		
	}
	
	public void subir(Pokemon p) {
		
		switch (p.getType()){
		case Feu:
			if(this.getHp() > p.getAtk() * 2) {
				this.hp = this.getHp() - (p.getAtk() * 2);
			}
			else {
				this.hp = 0;
			}
			this.log("C'est très efficace");
			break;
			
		case Herbe : 
			if(this.getHp() > p.getAtk() * 1) {
				this.hp = this.getHp() - (p.getAtk() * 1);
			}
			else {
				this.hp = 0;
			}
			this.log("C'est efficace");
			break;
		
		case Eau :
			if(this.getHp() > p.getAtk() * 0.5) {
				this.hp = (int) (this.getHp() - (p.getAtk() * 0.5));
			}
			else {
				this.hp = 0;
			}
			this.log("C'est peu efficace");
			break;

		}
		
	}
}

