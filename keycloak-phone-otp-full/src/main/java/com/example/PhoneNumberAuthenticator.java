
package com.example;

import org.keycloak.authentication.*;
import org.keycloak.models.*;
import jakarta.ws.rs.core.Response;

public class PhoneNumberAuthenticator implements Authenticator {

    @Override
    public void authenticate(AuthenticationFlowContext context) {
        context.challenge(context.form().createForm("phone.ftl"));
    }

    @Override
    public void action(AuthenticationFlowContext context) {
        String phone = context.getHttpRequest().getDecodedFormParameters().getFirst("phone");

        UserModel user = context.getSession().users()
            .searchForUserByUserAttributeStream(context.getRealm(), "phoneNumber", phone)
            .findFirst().orElse(null);

        if (user == null) {
            context.failureChallenge(AuthenticationFlowError.INVALID_USER,
                context.form().setError("User not found").createForm("phone.ftl"));
            return;
        }

        context.setUser(user);
        context.success();
    }

    @Override public boolean requiresUser() { return false; }
    @Override public boolean configuredFor(KeycloakSession s, RealmModel r, UserModel u) { return true; }
    @Override public void setRequiredActions(KeycloakSession s, RealmModel r, UserModel u) {}
    @Override public void close() {}
}
