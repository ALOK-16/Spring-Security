package com.example.config;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.oidc.OidcScopes;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.server.authorization.client.InMemoryRegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.config.annotation.web.configurers.OAuth2AuthorizationServerConfigurer;
import org.springframework.security.oauth2.server.authorization.settings.AuthorizationServerSettings;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.settings.OAuth2TokenFormat;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
import org.springframework.security.oauth2.server.authorization.token.JwtEncodingContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenCustomizer;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.oauth2.server.authorization.config.annotation.web.configuration.OAuth2AuthorizationServerConfiguration;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CsrfFilter;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.security.web.util.matcher.RegexRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.time.Duration;
import java.util.List;
import java.util.UUID;

@Configuration
@EnableAsync
@EnableMethodSecurity
public class ProjectConfig {
    @Autowired
    private CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler;
    @Autowired
    private CustomAuthentincationFailureHandler customAuthentincationFailureHandler;

    @Autowired
    private AuthenticationLoggingFilter authenticationLoggingFilter;

    @Autowired
    private StaticKeyAuthenticationFilter staticKeyAuthenticationFilter;

    // using keyseturi from application.properties
//    @Value("${KeySetURI}")
//    private String KeySetURI;




    @Bean
    @Order(2)
    SecurityFilterChain configure(HttpSecurity http) throws Exception {
//        http.authenticationProvider(authenticationProvider)
//                .httpBasic(Customizer.withDefaults())
//                .addFilterAt(staticKeyAuthenticationFilter, BasicAuthenticationFilter.class)
//                .addFilterBefore(
//                        new RequestValidationFilter(),
//                        BasicAuthenticationFilter.class
//                )
//                .addFilterAfter(
//                        authenticationLoggingFilter,
//                        BasicAuthenticationFilter.class
//                )
//                .authorizeHttpRequests(c -> c.anyRequest().authenticated());
//              return http.build();

        //configuration for CustomEntryPoint e use here httpBasic
//        http.httpBasic(c -> {
//            c.realmName("OTHER");
//            c.authenticationEntryPoint(new CustomEntryPoint());
//        });
//        http.authorizeHttpRequests(c -> c.anyRequest().authenticated());
//        return http.build();

//        http.authenticationProvider(authenticationProvider)
//        //http.formLogin(c->c.defaultSuccessUrl("/dashboard",true));this will call dashboard automatically
//        .formLogin(c->c.successHandler(customAuthenticationSuccessHandler).failureHandler(customAuthentincationFailureHandler));
//        http.authorizeHttpRequests(c->c.anyRequest().authenticated());

//        http.csrf(c->c.disable());
//        http.httpBasic(Customizer.withDefaults());
////        http.authorizeHttpRequests(c->c.requestMatchers(HttpMethod.GET,"/a")
////                .authenticated()
//        http.authorizeHttpRequests(c->c
//                .requestMatchers("/a/b/**").authenticated().anyRequest().permitAll()
//        );

//        http.csrf(c->c.disable());
//        http.httpBasic(Customizer.withDefaults());
//        //http.authorizeHttpRequests(c->c.requestMatchers("/product/{code:^[0-9]*$}").permitAll().anyRequest().denyAll());
//        http.authorizeHttpRequests(c->c.requestMatchers(new RegexRequestMatcher(".*/(us|uk|ca)+/(en|fr).*",null)).authenticated().anyRequest().hasAuthority("premium"));
//
//       return http.build();

//        http.addFilterAfter(new CsrfTokenLogger(), CsrfFilter.class)
//                .authorizeHttpRequests(c->c.anyRequest().permitAll());
//
//        http.csrf(c->c.disable());
//http.authorizeHttpRequests(c->c.anyRequest().permitAll());

//        http.cors(c ->
//        {
//            CorsConfigurationSource source = request ->
//            {
//                CorsConfiguration config = new CorsConfiguration();
//                config.setAllowedOrigins(List.of("example.com","example.org"));
//                config.setAllowedMethods(List.of("GET","POST","PUT","DELETE"));
//                config.setAllowedHeaders(List.of("*"));
//                return config;
//            };
//                c.configurationSource(source);
//        });
//        http.csrf(
//                c -> c.disable()
//        );
//        http.authorizeHttpRequests(
//                c -> c.anyRequest().authenticated()
//        );
//        return http.build();

//        http.csrf(c -> c.disable());
//
//        http.authorizeHttpRequests(c -> c.anyRequest().authenticated());
//
//        http.httpBasic(Customizer.withDefaults());
//
//        return http.build();

        http.formLogin(Customizer.withDefaults());
        http.authorizeHttpRequests(
                c -> c.anyRequest().authenticated()
        );
        return http.build();

    }
    @Bean
    @Order(1)
    public SecurityFilterChain asFilterChain(HttpSecurity http) throws Exception {

        org.springframework.security.oauth2.server.authorization.config.annotation.web.configuration.OAuth2AuthorizationServerConfiguration
                .applyDefaultSecurity(http);

        http.getConfigurer(
                org.springframework.security.oauth2.server.authorization.config.annotation.web.configurers.OAuth2AuthorizationServerConfigurer.class
        ).oidc(Customizer.withDefaults());

        http
                .formLogin(Customizer.withDefaults());// ✅ ADD THIS LINE


        return http.build();
    }
    public InitializingBean initializingBean()
    {
        return ()-> SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);
    }

    @Bean
    public UserDetailsService userDetailsService()
    {
        var manager= new InMemoryUserDetailsManager();
        var user1=User.withUsername("nikolai").password("12345").authorities("read").build();
        var user2=User.withUsername("julien").password("12345").authorities("write").build();

        manager.createUser(user1);
        manager.createUser(user2);

        return manager;
    }

    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return NoOpPasswordEncoder.getInstance();
    }


/// this is authorization code grant type
//    @Bean
//    public RegisteredClientRepository registeredClientRepository()
//    {
//        RegisteredClient registeredClient=RegisteredClient.withId(UUID.randomUUID().toString())
//                .clientId("client")
//                .clientSecret("secret")
//                .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
//                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
//                //.authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
//                //.authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
//                .tokenSettings(TokenSettings.builder().accessTokenTimeToLive(Duration.ofHours(12)).build())
//                .redirectUri("http://localhost:8080/callback")
//                .scope(OidcScopes.OPENID)
//                .clientSettings(ClientSettings.builder()//this is used to disable PKCE, but it's recommended to use PKCE
//                        .requireProofKey(false)
//                        .build())
//                .build();
//
//        return new InMemoryRegisteredClientRepository(registeredClient);
//    }

/// this is client credential grant type
//    @Bean
//    public RegisteredClientRepository registeredClientRepository()
//    {
//        RegisteredClient registeredClient=RegisteredClient.withId(UUID.randomUUID().toString())
//                .clientId("client")
//                .clientSecret("secret")
//                .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
//                .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
//                .scope("CUSTOM")
//                .build();
//        return new InMemoryRegisteredClientRepository(registeredClient);
//    }

///  this is client credential with opaque token
//@Bean
//public RegisteredClientRepository registeredClientRepository()
//{
//    RegisteredClient registeredClient=RegisteredClient.withId(UUID.randomUUID().toString())
//            .clientId("client")
//            .clientSecret("secret")
//            .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
//           .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)// this is client credential grant type
//            .tokenSettings(TokenSettings.builder()//this is opaque token
//                    .accessTokenFormat(OAuth2TokenFormat.REFERENCE)//this is opaque token
////                    .accessTokenFormat(OAuth2TokenFormat.SELF_CONTAINED) this is non opaque token
//                    .accessTokenTimeToLive(Duration.ofHours(12))//access token time to live
//                    .build())
//            .scope("CUSTOM")
//            .build();
//
////resource server configuration
//    RegisteredClient resourceServer=RegisteredClient.withId(UUID.randomUUID().toString())
//            .clientId("resource_server")
//            .clientSecret("resource_server_secret")
//            .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
//            .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS
//            )
//            .build();
//
//    return new InMemoryRegisteredClientRepository(registeredClient,resourceServer);
//}

///    OAUTH2 Client
//    @Bean
//    public RegisteredClientRepository registeredClientRepository()
//    {
//       RegisteredClient registeredClient=RegisteredClient.withId(UUID.randomUUID().toString())
//               .clientId("client")
//               .clientSecret("secret")
//               .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
//               .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
//               .redirectUri("http://localhost:8080/login/oauth2/code/my_authorization_server")
//               .scope(OidcScopes.OPENID)
//               .build();
//       return new InMemoryRegisteredClientRepository(registeredClient);
//
//
//    }

// client registration for service to service communication using OAUTH2 through client_credentials
   @Bean
   public RegisteredClientRepository registeredClientRepository()
   {
       RegisteredClient registeredClient=RegisteredClient.withId(UUID.randomUUID().toString())
               .clientId("client")
               .clientSecret("secret")
               .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
               .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
               .scope(OidcScopes.OPENID)
               .build();
       return new InMemoryRegisteredClientRepository(registeredClient);
   }


    @Bean
    public JWKSource<SecurityContext> jwkSource()throws NoSuchAlgorithmException
    {
        KeyPairGenerator keyPairGenerator=KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        KeyPair keyPair=keyPairGenerator.generateKeyPair();

        RSAPublicKey publicKey=(RSAPublicKey) keyPair.getPublic();
        RSAPrivateKey privateKey=(RSAPrivateKey) keyPair.getPrivate();

        RSAKey rsaKey=new RSAKey.Builder(publicKey)
                .privateKey(privateKey)
                .keyID(UUID.randomUUID().toString())
                .build();


        JWKSet jwkSet=new JWKSet(rsaKey);
        return new ImmutableJWKSet<>(jwkSet);

    }


    @Bean
    public AuthorizationServerSettings authorizationServerSettings()
    {
        return AuthorizationServerSettings.builder().build();
    }


    /// writing a custom value in access token body
    @Bean
    public OAuth2TokenCustomizer <JwtEncodingContext> jwtCustomizer()
    {
      return context -> {
          JwtClaimsSet.Builder claims=context.getClaims();
          claims.claim("priority","HIGH");
      };
    }
}
