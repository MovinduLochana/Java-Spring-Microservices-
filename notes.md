 
### Terms

- Realm: workspace or group for users
- Client: that connects to Keycloak
- Roles: define permissions
- Identity provider: Google, Facebook
- Protocol: OIDC and SAML

### Auth Protocals

- OIDC: Modern 
  - Built on top of OAuth2
  - Uses JWT
  - [How OIDC Works](https://openid.net/developers/how-connect-works/)
- SAML: Older
  - Based on XML

### OAuth (Open Authorization)

```text
login -> send to google login -> google ok 
-> app receive from token -> token include permission to access google
```

- Resource owner (user): person who own account 
- Third party application: app that want to access user account 
- Resourse server: server that host user account (Google, Facebook)
- Authorization server: server that issue access token to third party application 
- Client: third party application that want to access user account

#### Flows

- Authorization code flow:
  1. User login to app
  2. App redirect to authorization server (Google)
  3. User login to authorization server (Google)
  4. Authorization server redirect back to app with authorization code
  5. App send authorization code to authorization server (Google) to get access token

- Authorization code flow with PKCE (Proof Key for Code Exchange):
  1. User login to app
  2. App generate code verifier and code challenge
  3. App redirect to authorization server (Google) with code challenge
  4. User login to authorization server (Google)
  5. Authorization server redirect back to app with authorization code
  6. App send authorization code and code verifier to authorization server (Google) to get access token
  7. App receive access token and use it to access resource server (Google)

- Client credentials flow:
  1. App send client id and client secret to authorization server (Google) to get access token
  2. App receive access token and use it to access resource server (Google)

App receive access token and use it to access resource server (Google)
App can refresh access token when it expires
App can revoke access token when user logout
App can use access token to access resource server (Google) on behalf of user


#### Class `DefaultAuthorizationCodeTokenResponseClient`
DefaultAuthorizationCodeTokenResponseClient is a class in
Spring Security that is responsible for exchanging an 
authorization code for an access token in the OAuth 2.0 authorization code flow.
It is part of the Spring Security OAuth 2.0 client support and is used 
when implementing OAuth 2.0 client applications that need to authenticate 
users and obtain access tokens from an authorization server.

Spring Boot's SecurityAutoConfiguration
SecurityAutoConfiguration is the core class
responsible for triggering Spring Boot's automatic
security setup when Spring Security dependencies 
are detected on your classpath

This replcaed by RestClientAuthorizaitonCodeTokenResponseClient
