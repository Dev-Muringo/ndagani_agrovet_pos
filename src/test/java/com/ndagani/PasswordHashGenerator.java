package com.ndagani;

import com.ndagani.utils.PasswordUtil;

public class PasswordHashGenerator {

    public static void main(String[] args) {

        System.out.println("Nicole: " +
                PasswordUtil.hashPassword("Admin@123"));

        System.out.println("Samuel: " +
                PasswordUtil.hashPassword("Supervisor@123"));

        System.out.println("Mary: " +
                PasswordUtil.hashPassword("Cashier@123"));
    }
}


//mvn test-compile exec:java '-Dexec.mainClass=com.ndagani.PasswordHashGenerator' '-Dexec.classpathScope=test'

/*hashed password
Nicole 
$2a$12$9dDCaOhY5GnYOg8tQ.R3b.xr.Y7Vp4yXnAIcXSiFoG9DgkdmBCQhi
Samuel
$2a$12$vBFCy1VOlHfJUQi8wOaaYOpoJ9DRjcvBm3EPWIWbIVwCYaEVe.fSm
Mary
 $2a$12$A6nBsO.HoKvxf7WstTug4ut.ox8wI1AYBCi1o1Jwq2o580ko3csc2


*/