
package com.example;
import org.keycloak.authentication.*;
import org.keycloak.models.*;

public class PhoneFactory implements AuthenticatorFactory {
    public static final String ID = "phone-auth";
    public Authenticator create(KeycloakSession s) { return new PhoneNumberAuthenticator(); }
    public String getId() { return ID; }
    public String getDisplayType() { return "Phone Login"; }
    public String getHelpText() { return "Login using phone"; }
    public boolean isConfigurable() { return false; }
    public boolean isUserSetupAllowed() { return false; }
}
