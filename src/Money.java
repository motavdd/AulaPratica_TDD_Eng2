
public class Money {

	protected int amount;

	public Money() {
		super();
	}
	
	public boolean equals(Object object)  {
	      Money money = (Money) object;
	      return amount == money.amount;
   }
}