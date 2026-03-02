package com.processReports;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Trigger {

	public Trigger() {
	}

	public static void main(String[] args) throws InterruptedException {
		
		int workers = 2;
		ExecutorService engine = Executors.newFixedThreadPool(workers);
		
		CountDownLatch latch = new CountDownLatch(8);
		
		for(int i=1; i<=8; i++) {
			ReportsGeneration reports = new ReportsGeneration(i, latch);
			engine.execute(reports);
		}
		
		engine.shutdown();
		
		boolean done = latch.await(60, TimeUnit.SECONDS);
		
//		while(!engine.isTerminated()) {
//			
//		}
		
		if(done) {
			System.out.println("All reports generated. Dashboard is ready.");
		}
		else {
			System.out.println("Something went wrong!.");
		}
		
		
	}

}
