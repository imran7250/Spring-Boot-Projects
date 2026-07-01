package com.nt.runner;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.document.StockDetails;
import com.nt.service.IStockMgmtService;

@Component
public class MongoTemplateTestRunner implements CommandLineRunner {

	@Autowired
	private IStockMgmtService service;
	
	@Override
	public void run(String... args) throws Exception {
	/*
	System.out.println("=========Save Document Operations==========");
	StockDetails details=new StockDetails(new Random().nextInt(1000),"ICICI",9000,"BSE");
    String result=service.registerStockDetails(details);
    System.out.println(result);
    */
		/*
		System.out.println("===========Update Document using Save(-)==============");
		StockDetails details=new StockDetails(773,"PUNB",11111,"NSI");
	    String result=service.registerStockDetails(details);
	    System.out.println(result);
		*/
		
		/*
    System.out.println("========InsertAll(-) to save multiple Document=============");
	StockDetails detail1=new StockDetails(new Random().nextInt(1000),"ICICI",99999,"BSE");
	StockDetails detail2=new StockDetails(new Random().nextInt(1000),"SBI",9999,"BSE");
	StockDetails detail3=new StockDetails(new Random().nextInt(1000),"Bajaj",99999,"BSE");
    String msg=service.registerStockDetailsBatch(List.of(detail1,detail2,detail3));
    System.out.println(msg);
    */
		/*
		
		//System.out.println("=========Find(--,0) for selection the document==============);
		service.fetchStocksDetailsByExchange("BSE").forEach(System.out::println);
		System.out.println(".............................................");
		service.fetchStocksDetailsByPriceRange(200, 200000).forEach(System.out::println);
            */
		//System.out.println("773 stockId details are:"+service.fetchStockDetailsByStockId(773));
		
		//System.out.println(service.fetchAndUpdateStockDetatilsByStockId(773, 7484758, "AirtelPayBank"));
		//System.out.println(service.modifyExchangeByStockPriceRange(9999, 60000, "NYKSE"));
		
		//System.out.println(service.registerOrUpdateStockByStockName("SBH", 88899, "CHSI"));
	      System.out.println(service.fetchAndRemoveStockByStockName("SBH"));
	}
	

}
  