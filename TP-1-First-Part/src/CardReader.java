import java.util.Scanner;

public class CardReader {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public long readCardFromUser() {
		Scanner na9raFiId = new Scanner (System.in);
		System.out.println("Iddini Id el carte yaychek ");
		//nextLong methode tji m3e ell System.in just to parse and retrieve long integer
		// values from an input source
		return na9raFiId.nextLong();
		
		
	}

}
