package Practice_Tasks;

public class Tests {
	
		
		static {
			
			System.out.println("Static Block");
			System.out.println("Instance Block");
		}
		
		
		Tests(){
			System.out.println("Constructor");
			
		}
		

		public static void main(String[] args) {
			System.out.println("Main");
			
			Tests t=new Tests();
			//Tests t1=new Tests();
			

		}

	}



