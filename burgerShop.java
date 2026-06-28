import java.util.*;
class burgerShop{
	
	public static void main (String[] args) {
		Scanner input = new Scanner(System.in);
		
		String id = "" ;
		int arrId = 0;
		
		String[] ids= new String[50];
		int[] values= new int[50];
	
		
		do{ 
			
			if(arrId == ids.length){
				String[] tempIds = new String[ids.length + 5];
				int[] tempValues = new int[values.length + 5];
				for (int i = 0; i < ids.length; i++) {
						tempIds[i] = ids[i];
						tempValues[i] = values[i];
				}
				ids = tempIds;
				values = tempValues;
			}
			
			System.out.print("Enter Customer ID (Enter -1 to stop) : ");
			id = input.next();
			ids[arrId] = id;
			
			if(id.equals("-1")){
				ids[arrId] = null;
				break;
			}
			
			System.out.print("Enter Bill Value : ");
			int billValue =  input.nextInt();
			values[arrId] = billValue;
			
			arrId++;
			
		}while(!(id.equals("-1")));
		
		for(int i=0; i<ids.length; i++){
			for(int j=0; i>j; j++){
				if(ids[i]!=null && ids[j]!=null){
					if(ids[i].equals(ids[j])){
						System.out.println(ids[j]);
						System.out.println(values[j]);
						ids[j] = null;
						values[j] = 0;
					}
				}
				
			}
			
		}
	
		
		for(int i =0; i<ids.length-1;i++){
			
			for(int j = i+1 ; j<ids.length; j++){
				
				
				if (values[i]<values[j]){
					String temid = ids[i];
					ids[i] = ids[j];
					ids[j] = temid;
					
					int temvalues = values[i];
					values[i] = values[j];
					values[j] = temvalues;
				}
				
			}
		}
		
		System.out.println("\nCustomer ID   |  Total Bill Value");
		System.out.println("---------------------------------");
		
		for(int i =0; i<ids.length; i++){
			if (ids[i] != null){
				System.out.printf("%-13s | %10d \n",ids[i],values[i]);
			}	
		}
		
		
	}
		
		
}
	

