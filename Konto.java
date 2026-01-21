package _11_21;

public abstract class Konto {
	protected String inhaber;
	protected String iban;
	protected double kontostand;
	public Konto(String inhaber, String iban, double kontostand) {
	
		this.inhaber = inhaber;
		this.iban = iban;
		this.kontostand = kontostand;
	}
	
	public void einzahlen(double betrag) {
		this.kontostand += betrag;
	}
	
	public abstract boolean auszahlen(double betrag);

}

class Girokonto extends Konto{
	private double dispo;

	public Girokonto(String inhaber, String iban, double kontostand, double dispo) {
		super(inhaber, iban, kontostand);
		this.dispo = dispo;
	}

	@Override
	public boolean auszahlen(double betrag) {
		if(betrag <= kontostand + dispo) {
			this.kontostand -= betrag;
			return true;
		}
		return false;
	}

}
class Sparkonto extends Konto{
	private double zinssatz;

	public Sparkonto(String inhaber, String iban, double kontostand, double zinssatz) {
		super(inhaber, iban, kontostand);
		this.zinssatz = zinssatz;
	}

	@Override
	public boolean auszahlen(double betrag) {
		if(betrag <= kontostand ) {
			this.kontostand -= betrag;
			return true;
		}
		return false;
	}
	
}
