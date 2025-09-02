package testNG;

import org.testng.annotations.Test;

public class TestCase extends GenericLaunchBro{
	@Test
	public void fetchUrl()
	{
		System.out.println(driver.getPageSource());
	}
	@Test
	public void fetchTitle()
	{
		System.out.println(driver.getTitle());
	}
	@Test
	public void fetchSc()
	{
		System.out.println(driver.getCurrentUrl());
	}
}
