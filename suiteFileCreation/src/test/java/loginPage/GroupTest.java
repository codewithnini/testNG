package loginPage;

import org.testng.annotations.Test;

public class GroupTest {
	
	 @Test (groups = "smoke")
	    public void smokeTest01() {
	        System.out.println("smokeTest01");
	    }

	    @Test  (groups = "smoke")
	    public void smokeTest02() {
	        System.out.println("smokeTest02");
	    }
	    
	    @Test  (groups = "regression")
	    public void regressionTest01() {
	        System.out.println("regressionTest01");
	    }

	    @Test  (groups = "regression")
	    public void regressionTest02() {
	        System.out.println("regressionTest02");
	    }
	    
	    @Test (groups = "sanity")
	    public void sanityTest01() {
	        System.out.println("sanityTest01");
	    }

	    @Test (groups = "sanity")
	    public void sanityTest02() {
	        System.out.println("sanityTest02");
	    }
	

}
