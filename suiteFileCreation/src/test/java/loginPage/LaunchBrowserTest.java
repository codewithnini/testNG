package loginPage;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LaunchBrowserTest {
	 @Test 
	 @Parameters ({"browser", "env"})
	    public void launchBrowser(String browser, String env) {
	        System.out.println("launchBrowser with "+browser+" | "+env);
	    }

	    @Test
	    @Parameters ({"browser", "env"})
	    public void closeBrowser(String browser, String env) {
	        System.out.println("closeBrowser  with "+browser+" | "+env);
	    }

}
