
public class Packet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("hello here it is a constructor without variable ");
	
		

	}
	
	public double   temp ;
	public double[] gps = new double[2] ;
	public long idCarte ;
	public long timeFrame ;
	public double checksum ;
	
	public Packet(double temp, double[] gps, long idCarte, long timeFrame, double checksum) {
		super();
		this.temp = temp;
		this.gps = gps;
		this.idCarte = idCarte;
		this.timeFrame = timeFrame;
		this.checksum = checksum;
	}
	public void PacketInformation() {
		System.out.println("temperature is equal to "+ this.temp);
		System.out.println("gps : latitude  is equal to "+ this.gps[0] + " degré celcius");
		System.out.println("gps : langitude is equal to "+ this.gps[1] + " degré celcius");
		System.out.println("idCart is : "+ this.idCarte);
		System.out.println("timeFrame is equal to "+ this.timeFrame);
		System.out.println("checksum is equal to " +this.checksum);
		
	}
	public double getTemp() {
		return temp;
	}
	public void setTemp(double temp) {
		this.temp = temp;
	}
	public double[] getGps() {
		return gps;
	}
	public void setGps(double[] gps) {
		this.gps = gps;
	}
	public long getIdCarte() {
		return idCarte;
	}
	public void setIdCarte(long idCarte) {
		this.idCarte = idCarte;
	}
	public long getTimeFrame() {
		return timeFrame;
	}
	public void setTimeFrame(long timeFrame) {
		this.timeFrame = timeFrame;
	}
	public double getChecksum() {
		return checksum;
	}
	public void setChecksum(double checksum) {
		this.checksum = checksum;
	}
	
	
	
	
	
	

}
