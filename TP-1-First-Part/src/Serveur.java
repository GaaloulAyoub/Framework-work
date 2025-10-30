
public class Serveur {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CardReader reader = new CardReader();
		long CardId = reader.readCardFromUser();
		
		Packet packet = new PacketGenerator().generatePacket(CardId);
		packet.PacketInformation();
		
		
		
	}

}
