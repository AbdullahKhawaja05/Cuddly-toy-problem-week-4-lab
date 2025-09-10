package ToyCompany;


       public class Main {
		    public static void main(String[] args) {
		      
		        CuddlyToy toy1 = new EngineDriver(10, "Blue", "EngineDriver");
		        CuddlyToy toy2 = new Gardener(12, "Red", "Gardener");
		        CuddlyToy toy3 = new Clown(8, "White", "Clown");
		        CuddlyToy toy4 = new BankManager(9, "Black", "Bank Manager");

		        
		        toy1.makeNoise();
		        toy1.introduce();

		        toy2.makeNoise();
		        toy2.introduce();

		        toy3.makeNoise();
		        toy3.introduce();

		        toy4.makeNoise();
		        toy4.introduce();



	      }

      }
