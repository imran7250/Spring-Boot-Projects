package com.nt.runners;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.document.Tourist;
import com.nt.service.ITouristMgmtService;

@Component
public class MongoDBTestRunners implements CommandLineRunner {

	@Autowired
	private ITouristMgmtService service;
	@Override
	public void run(String... args) throws Exception {
		//========================Save Document=======================
//		
//         try {
//      //   Tourist tourist=new Tourist(null,"Imran","USA",45.0f,"2375547LMGH4YU",9999999999L,true);//with 7 fielsd
//        	/* Tourist tourist=new Tourist();
//        	 tourist.setTouristName("Imran");
//        	 tourist.setNativePlace("Nepal");  // with 3 fields
//        	 */
//        	 Tourist tourist=new Tourist(null,"Imran","USA",45.0f,"2375547LMGH4YU",9999999999L,true,200,LocalDateTime.of(2028,10,20,11,34));
//        	 String result=service.registerTourist(tourist);
//        	 System.out.println(result);
//         }catch(Exception e) {
//        	 e.printStackTrace();
//         }                
            
         
//         //===================Find All Document Method===================================================
//         service.fetchAllTourist().forEach(System.out::println);

//		
//		//=================Save All method======================================
//		try {
//		Tourist tourist1=new Tourist(null,"Faiz","Canada",49.0f,"2375547UGGH4YU",88888888888L,true,100,LocalDateTime.of(2028,10,20,11,34));
//		 Tourist tourist2=new Tourist();
//   	     tourist2.setTouristName("Imran");
//    	 tourist2.setNativePlace("Nepal"); 
//		 Tourist tourist3=new Tourist(null,"Nisat","London",49.0f,"2375547PERGH4YU",7777777777L,true,null,null);
//		 List<Tourist>touristList=List.of(tourist1, tourist2,tourist3);
//		 String msg=service.saveTouristGroup(touristList);
//		 System.out.println(msg);  
//		}
//		catch(Exception e) {
//			e.printStackTrace();  
//		}
		
		//service.fetchAllTourists(true,"touristName","contactNo").forEach(System.out::println);
		
//		Optional<Tourist> opt=service.fetchTouristById("68a57a1f3b0b4f14bd9a252e");
//		if(opt.isPresent()) {
//			System.out.println("Document is:"+opt.get());
//		}else {
//			System.out.println("Document is not found");
//		}
		
	//	System.out.println(service.modifyTouristById("68a57a1f3b0b4f14bd9a252e", 7250816173l));
		System.out.println(service.removeTouristById("68a57a1f3b0b4f14bd9a252e"));
	}//Runner Method

}//class
