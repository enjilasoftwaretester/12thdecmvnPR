package FirstPack1226;

import org.testng.annotations.Test;

public class Registration {
  @Test
  public void InputFieldFunctionality() 
  {
	  System.out.println("Verify all input fields (Name, Email, Password, Confirm Password) accept valid data");
  }
  
  @Test
  public void EmailFormatValidation()
  {
	  System.out.println("Verify email field accepts only valid format - such as abc@gmail.com");
  }
  
  @Test
  public void PasswordPolicyValidation()
  {
	  System.out.println("Verify password meets defined rules (length, uppercase, special character, etc.)");
  }
}
