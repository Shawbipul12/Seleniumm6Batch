package testNG;

import org.testng.annotations.Test;

public class Example1 {
	@Test(enabled = true)
	public void sanity() throws InterruptedException 
	{
		Thread.sleep(1000);
		System.out.println("Sanity");
	}
	@Test(enabled = false)
	public void functional()
	{
		System.out.println("functional");
	}
	@Test(enabled = true)
	public void regression()
	{
		System.out.println("regression");
	}
}
