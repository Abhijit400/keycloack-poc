
package com.example;
import org.keycloak.authentication.*;
import org.keycloak.models.*;

public class OtpFactory implements AuthenticatorFactory {
    public static final String ID = "otp-auth";
    public Authenticator create(KeycloakSession s) { return new OtpAuthenticator(); }
    public String getId() { return ID; }
    public String getDisplayType() { return "OTP Login"; }
    public String getHelpText() { return "OTP verification"; }
    public boolean isConfigurable() { return false; }
    public boolean isUserSetupAllowed() { return false; }
}
