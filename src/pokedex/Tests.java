package pokedex;

public class Tests {

	public static void main(String[] args) {
		System.out.println("\nTEST POKEMON \n");
		PokemonFeu feu = new PokemonFeu("Pokefeu");
		PokemonHerbe herbe = new PokemonHerbe("PokeHerbe");
		PokemonEau eau = new PokemonEau("PokeEau");
		eau.log(eau.toString());
		feu.log(feu.toString());
		eau.attaquer(feu);
		feu.attaquer(eau);
		eau.log(eau.toString());
		feu.log(feu.toString());
	}

}
