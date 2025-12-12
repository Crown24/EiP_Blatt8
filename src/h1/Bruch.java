package h1;

public class Bruch {

	public int zaehler, nenner;
	
	public Bruch(int zaehler, int nenner)
	{
		this.zaehler = zaehler;
		
		this.nenner = nenner;
	}
	
	private int ggT(int x, int y)
	{
		int xneu;
		
		if(x > 0 && y > 0)
		{
			if (x < y)			//Falls y > x ist, Werte umtauschen
			{
				xneu = x;
				x = y;
				y = xneu;
				
			}
			
			while(x % y != 0)
			{
				xneu = y;
				y = (x%y);	
				x = xneu;
			}
			
			return y;
		}
		
		return 0;		//keine positiven Zahlen angegeben
	}
	
	public void shorten()
	{
		int faktor = this.ggT(zaehler, nenner);
		
		zaehler = zaehler / faktor;
		nenner = nenner / faktor;
		
	}
	
	public boolean hasSameValuesAs(Bruch b)
	{
		
		if(b.zaehler * this.nenner == this.zaehler * b.nenner)		//Kreuzmultiplikation der Brüche
		{
			return true;
		}
		else
		{
			return false;
		}
		
	}
	
}
