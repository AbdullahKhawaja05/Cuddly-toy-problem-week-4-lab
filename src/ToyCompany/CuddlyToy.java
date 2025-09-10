package ToyCompany;

public class CuddlyToy {
	
	private int size;
	private String colour;
	private String job;
	
	
	public CuddlyToy (int size, String colour, String job) {
		
		this.size = size;
		this.colour = colour;
		this.job = job;
		
	}
	
	public void setSize(int size) {
		this.size = size;
	}
	
	public void setColour(String colour) {
		this.colour = colour;
	}
	
	public void setJob(String job) {
		this.job = job;
	}
	
	public int getSize() {
		return size;
	}
	
	public String getColour() {
		return colour;
	}
	
	public String getJob() {
		return job; 
	}
	
	public void introduce() {
		System.out.println("I am a size " + size + " , " + colour + " toy and my job is a " + job);
	}
	
	public void makeNoise() {
		System.out.println("Cuddly toy noise");
		
		
		
		
	}

}
