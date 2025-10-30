import java.util.Random;

public class PacketGenerator {
	private Random random = new Random();
	private long wa9t =0 ;
	
	public Packet generatePacket (long cardId) {
		// n9oulou température binet -100 degre celcius w +100 
		//double tempRDM = random.nextDouble()*200 -100 ;
		// let have one single integer after vergule
		double tempRDM = Math.round((random.nextDouble()*200 -100 )*10.0)/10.0;
		// GPS 5dhet format DD [ degré fi nord , degré fi sud ]
		double[] gpsRDM = new double[] {
				random.nextDouble() * 360 ,
				random.nextDouble() * 360
		};
		// cardId betbi3ietna 5dhineh
		// timeFrame houwa 3ibara ell we9t
		long timeFrame = wa9t++;
		// checksum ken fard wa9t w fard cardID rahi femma mochkla
		double checksum= createCheckSum(tempRDM, gpsRDM);
		
		return new Packet(tempRDM,gpsRDM,cardId,timeFrame,checksum);
		
	}
	
	// let use a methode to creat checksum and use devisor = 256
	public double createCheckSum(double tempdata ,double[] gpsdata ) {
		double check = (tempdata+gpsdata[0]+gpsdata[1]) / 256;
		return check ;
	}
			
}
