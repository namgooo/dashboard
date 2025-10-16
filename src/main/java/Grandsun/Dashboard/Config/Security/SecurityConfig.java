package Grandsun.Dashboard.Config.Security;

import Grandsun.Dashboard.Config.Auth.WebUserDetailService;
import Grandsun.Dashboard.Config.Provider.WebAuthenticationProvider;
import groovy.util.logging.Slf4j;
import jakarta.servlet.DispatcherType;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password.StandardPasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.csrf.CsrfFilter;
import org.springframework.security.web.csrf.HttpSessionCsrfTokenRepository;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CharacterEncodingFilter;


import java.util.HashMap;
import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    // Failure Handler 만들어서 로그인 실패시 팝업창이나 메시지 뜨도록 해야 함
    // -- ID or Password 가 일치하지 않습니다.
    //

//    @Autowired
//    WebAuthenticationProvider provider;
//
//    @Autowired
//    public void configure(AuthenticationManagerBuilder builder) throws Exception {
//        builder.authenticationProvider(provider);
//    }


//    @Autowired
//    private final WebUserDetailService webUserDetailService;
//
//    @Autowired
//    private final WebAuthenticationProvider webAuthenticationProvider;
//
//    @Autowired
//    public void configure(AuthenticationManagerBuilder builder) throws Exception {
//        builder.authenticationProvider(webAuthenticationProvider);
//    }

    // FORM, API 다중 로그인 적용
    // - spring security 에 jwt 와 form 로그인을 따로 class 를 만들어서 적용할 수 있는 방법이 있을듯
    // - api 페이지를 만들 경우 jwt 를 만들어서 로그인 할 수 있도록 조치할 것.
    // - 하나의 서버에 2가지 로그인을 모두 사용 가능하도록 적용해보자 !!

    // securityMatcher 사용을 위해서 인증이 되어야 접근 가능한 목록을 작성.. login 페이지 허용이 될 수 있게.
    // navbar 에 작성된거 때문에 어려울듯.. 나중에 통합하는 작업 진행해야 될듯.
    // 이렇게 하면 images, css 등의 리소스에 모두 접근 가능하도록 변경할 수 있음.
    // - web : dashboard/main/**, dashboard/detail/**, dashboard/nav/**
    // - api : api/dashboard/main/**, api/dashboard/detail/**, api/dashboard/nav/**

//    private static final String[] allowWebs = {
//            "/images/**", "/css/**", "/assets/**", "/js/**", "/icons/**", "/error", "/login", "/"
//    };
//
//    private static final String[] allowApis = {
//            "/images/**", "/css/**", "/assets/**", "/js/**", "/icons/**", "/error", "/api/login", "/api/board/**", "/"
//    };

    // 서버 분리
    //
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration corsConfiguration = new CorsConfiguration();

//        corsConfiguration.setAllowedOriginPatterns(List.of("localhost:3000", "localhost:5173", "dashboard.itsmore.co.kr"));
//        corsConfiguration.setAllowedHeaders(List.of("Authorization", "Cache-Control", "Content-Type"));
//        corsConfiguration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "HEAD", "OPTIONS"));
//        corsConfiguration.setAllowCredentials(true);

        corsConfiguration.setAllowedOriginPatterns(List.of("*"));
        corsConfiguration.setAllowedHeaders(List.of("*"));
        corsConfiguration.setAllowedMethods(List.of("GET", "POST", "HEAD", "OPTIONS"));
        corsConfiguration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", corsConfiguration);
        return source;
    }

    // Jwt Login - MLPE Dashboard
    // 추가 제작해야 함
    @Bean
    @Order(1)
    public SecurityFilterChain apiFilterchain(HttpSecurity http) throws Exception {
        try {
            http
                    .securityMatcher("/api/**")
                    .csrf(AbstractHttpConfigurer::disable)
//                    .formLogin(AbstractHttpConfigurer::disable)
//                    .httpBasic(AbstractHttpConfigurer::disable)
                    .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                    .sessionManagement( session -> session
                            .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                    .authorizeHttpRequests( authorize -> authorize
//                            .requestMatchers("/api/dashboard/**").authenticated()
                            .requestMatchers("/api/swagger/**", "/api/swagger-ui/**").permitAll()
                            .requestMatchers("/api/board/**").permitAll()
                            .anyRequest().permitAll())
//                    .exceptionHandling(new AuthenticationEntryPoint())

////                    .cors(cors -> cors.configurationSource(corsConfigurationSource()))
//                    .csrf(AbstractHttpConfigurer::disable)
////                    .sessionManagement(session ->
////                            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
////                    .httpBasic(AbstractHttpConfigurer::disable)
////                    .formLogin(AbstractHttpConfigurer::disable)
//                    // formLogin 은 안됨.. api 로 동작하지 않고 dashboard 자체로 넘어감.
////                    .formLogin(formLogin -> formLogin
////                            .loginPage("/api/login")
////                            .defaultSuccessUrl("/api/dashboard/main")
//////                            .failureForwardUrl("/api/login")
////                    )
//                    .authorizeHttpRequests(authorize -> authorize
////                            .requestMatchers("/api/dashboard/**").authenticated()
//                            .requestMatchers(allowApis).permitAll()
//                    )
            ;
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

        return http.build();
    }


    // Form Login - MORE Dashboard
    @Bean
    @Order(2)
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        try {
            http
                    .securityMatcher("/dashboard/**")
                    .csrf(AbstractHttpConfigurer::disable)
                    .authorizeHttpRequests(authorize -> authorize // 에러페이지 제작 필요,
                            .requestMatchers("/dashboard/admin/**").hasAnyRole("ADMIN", "EDITOR")
                            .requestMatchers("/dashboard/main/**", "/dashboard/detail/**", "/dashboard/nav/**").authenticated()
                            .requestMatchers("/dashboard/login").permitAll()
                            .dispatcherTypeMatchers(DispatcherType.FORWARD).permitAll()
                            .anyRequest().permitAll()
                    )
                    .formLogin(formLogin -> formLogin // WEB LOGIN 처리
                            .loginPage("/dashboard/login")
                            .defaultSuccessUrl("/dashboard/main")
                    )
                    .logout(logout -> logout
                            .logoutUrl("/dashboard/logout")
                            .deleteCookies("JSESSIONID")
                            .invalidateHttpSession(true)
                            .clearAuthentication(true)
                            .logoutSuccessUrl("/dashboard/login")
                    )
                    .sessionManagement(session -> session
                            .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                            .sessionFixation().changeSessionId()
                            .sessionAuthenticationErrorUrl("/dashboard/login")
                    )
            ;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return http.build();
    }


//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        try {
//            // 한글 로그인 되지 않을 시 추가(테스트 필요)
////            CharacterEncodingFilter filter = new CharacterEncodingFilter();
////            filter.setEncoding("UTF-8");
////            filter.setForceEncoding(true);
////            http.addFilterBefore(filter, CsrfFilter.class);
//            http
//                    .csrf(AbstractHttpConfigurer::disable)
////                    .authorizeHttpRequests(authorize -> authorize
////                            .anyRequest().permitAll()
////                    )
//                    .authorizeHttpRequests(authorize -> authorize // 에러페이지 제작 필요,
////                            .dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.ERROR).permitAll()
////                            .requestMatchers("/images/**", "/css/**", "/js/**", "/assets/**").permitAll()
////                            .requestMatchers("/login/**").permitAll()
//                                    .requestMatchers("/admin/**").hasAnyRole("ADMIN", "EDITOR")
//                                    .requestMatchers("/dashboard", "/dashboard/**").authenticated()
//                                    .anyRequest().permitAll()
////                                    .requestMatchers("/assets/**", "/css/**", "/icons/**", "/images/**", "/js/**", "/login/**").permitAll()
////                                    .anyRequest().authenticated()
//                    )
////                    .oauth2Login( oauth2 -> oauth2
////                            .loginPage("/login") // 이거부터 수정.. 여기부터 Sns Login 작업
////                    )
//                    .formLogin(formLogin -> formLogin // WEB LOGIN 처리
//                                    .loginPage("/login")
////                            .usernameParameter("userid")
////                            .passwordParameter("userpw")
////                            .loginProcessingUrl("/loginproc") // 이게 없어도 로그인 요청이 가능할듯
//                                    .defaultSuccessUrl("/dashboard/main")
////                            .successHandler(new SimpleUrlAuthenticationSuccessHandler("/main"))
////                            .failureUrl("/login")
////                            .failureHandler(new WebAuthenticationFailureHandler())
//                    )
////                    .oauth2Login(snsLogin -> snsLogin // SNS LOGIN 처리
////                            .loginPage("/login")
//////                            .userInfoEndpoint()
//////                            .userService()
////                    )
//                    .logout(logout -> logout
//                            .logoutUrl("/logout")
//                            .deleteCookies("JSESSIONID")
//                            .invalidateHttpSession(true)
//                            .clearAuthentication(true)
//                            .logoutSuccessUrl("/login")
//                    )
////                    .rememberMe( rememberMe -> rememberMe
////                            .key("remember")
////                            .rememberMeParameter("remember-me")
////                            .tokenValiditySeconds(3600 * 24 * 365) // 1년 설정
////                            .alwaysRemember(false)
////                            .userDetailsService(webUserDetailService) // 인증 토근 생성 시 사용할 UserDetailService
////                    )
//                    .sessionManagement(session -> session
//                                    .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
//                                    .sessionFixation().changeSessionId()
//                                    .sessionAuthenticationErrorUrl("/login")
////                            .sessionFixation().changeSessionId()
////                            .maximumSessions(1).maxSessionsPreventsLogin(false)
//////                            .expiredSessionStrategy() // customSessionExpiredStrategy 정의
////                            .expiredUrl("/login")
//////                            .sessionRegistry(new SessionRegistryImpl())
//                    )
//            ;
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//        return http.build();
//    }


//    @Bean
//    public AuthenticationProvider authenticationProvider() {
//        return new WebAuthenticationProvider();
//    }
//
//    @Bean
//    AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
//        return authenticationConfiguration.getAuthenticationManager();
//    }


    // AuthenticationProvider 인터페이스 상속 받아서 정의
    // - WebAuthenticationProvider, SnsAuthenticationProvider
    // -- 메서드 :
    // 정의한 후에 정의된 클래스를 ProviderMananger 에 넣어줘야 함

//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        String pw = "password";
//        HashMap<String, PasswordEncoder> encoderMap = new HashMap<>();
//        encoderMap.put("AES", new StandardPasswordEncoder());
//        return new BCryptPasswordEncoder();
//
//    }
}
