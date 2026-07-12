package dev.movindu.productservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.security.oauth2.client.*;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class ProductServiceApplication {

    static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    // keep track of authorized keycloak clients and tokens
    @Bean
    public OAuth2AuthorizedClientService authorizedClientService(ClientRegistrationRepository crr) {
        return new InMemoryOAuth2AuthorizedClientService(crr);
    }

    // create a manger that know how to get access tokens from keycloak using client credentials flow
    @Bean
    public OAuth2AuthorizedClientManager authorizedClientManager(
            ClientRegistrationRepository crr, OAuth2AuthorizedClientService acs
    ) {
        // manage token requests and authorized clients
        var manager = new AuthorizedClientServiceOAuth2AuthorizedClientManager(crr, acs);

        var provider = OAuth2AuthorizedClientProviderBuilder.builder()
                .clientCredentials() // tells to use client credentials flow to get access token
                .build();

        manager.setAuthorizedClientProvider(provider);

        return manager;
    }

    @Bean
    public CommandLineRunner run(
            OAuth2AuthorizedClientManager manager,
            RestTemplate restTemplate,
            @Value("${resourceserver.port}") String rs
    ) {

        return args -> {

            var authReq = OAuth2AuthorizeRequest
                    .withClientRegistrationId("keycloak-client")
                    .principal("machine") // arbitrary name for the client
                    .build();


            var client = manager.authorize(authReq);

            var headers = new HttpHeaders();
            headers.setBearerAuth(client.getAccessToken().getTokenValue());

            var rex = restTemplate.exchange(
                    rs + "/data",
                    HttpMethod.GET,
                    new HttpEntity<>(headers),
                    String.class
            );

            IO.println("Response from resource server: " + rex);
        };

    }


}
