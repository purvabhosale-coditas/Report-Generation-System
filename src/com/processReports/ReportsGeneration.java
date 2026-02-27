package com.processReports;

import java.util.concurrent.CountDownLatch;

public class ReportsGeneration implements Runnable{

	int report_id;
	CountDownLatch latch;
	
	public ReportsGeneration() {
	}
	
	public ReportsGeneration(int report_id, CountDownLatch latch) {
		this.report_id = report_id;
		this.latch = latch;
	}

	@Override
	public void run() {
		System.out.println("Report " + report_id + " started by Engine: " + Thread.currentThread().getName());
//		System.out.println("Engine Name: " + Thread.currentThread().getName());
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Report " + report_id + " completed by Engine: " + Thread.currentThread().getName());
		latch.countDown();
	}
	
	

}
