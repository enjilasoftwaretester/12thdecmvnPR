package SecondPack1226;

import org.testng.annotations.Test;

public class Login 
{
  @Test
  public void UserCredentials()
  {
	  System.out.println("Verify user can login with valid credentials");
  }
  
  @Test
  public void OTPVerification()
  {
	  System.out.println("Verify that user is able to login after valid OTP is inserted");
  }
  
  @Test
  public void SubmitDisabled()
  {
	  System.out.println("Verify that submit option is disabled when mandatory field are left empty");
  }
}
