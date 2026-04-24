
package com.example;

import org.keycloak.authentication.*;
import org.keycloak.models.*;
import jakarta.ws.rs.core.Response;
import java.security.SecureRandom;

public class OtpAuthenticator implements Authenticator {

    private static final SecureRandom random = new SecureRandom();

    @Override
    public void authenticate(AuthenticationFlowContext context) {
        String otp = String.valueOf(100000 + random.nextInt(900000));
        context.getAuthenticationSession().setAuthNote("otp", otp);

        System.out.println("OTP: " + otp);

        context.challenge(context.form().createForm("otp.ftl"));
    }

    @Override
    public void action(AuthenticationFlowContext context) {
        String entered = context.getHttpRequest().getDecodedFormParameters().getFirst("otp");
        String actual = context.getAuthenticationSession().getAuthNote("otp");

        if (actual != null && actual.equals(entered)) {
            context.success();
        } else {
            context.failureChallenge(AuthenticationFlowError.INVALID_CREDENTIALS,
                context.form().setError("Invalid OTP").createForm("otp.ftl"));
        }
    }

    @Override public boolean requiresUser() { return true; }
    @Override public boolean configuredFor(KeycloakSession s, RealmModel r, UserModel u) { return true; }
    @Override public void setRequiredActions(KeycloakSession s, RealmModel r, UserModel u) {}
    @Override public void close() {}
}
