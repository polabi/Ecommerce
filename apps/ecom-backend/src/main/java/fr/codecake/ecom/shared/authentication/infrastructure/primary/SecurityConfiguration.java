package fr.codecake.ecom.shared.authentication.infrastructure.primary;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
/**
 * Configuración principal de seguridad para la aplicación.
 *
 * Esta clase define las políticas de acceso a los endpoints expuestos por el backend
 * utilizando Spring Security y OAuth2. Configura las rutas públicas y privadas, así como
 * el comportamiento del servidor de recursos basado en JWT.
 *
 * Principales responsabilidades:
 * - Especificar qué endpoints requieren autenticación y cuáles son públicos.
 * - Deshabilitar la protección CSRF (Cross-Site Request Forgery) en un contexto de API REST.
 * - Integrar el servidor de recursos OAuth2 para validar tokens JWT emitidos por un proveedor externo (Kinde).
 * - Utilizar el convertidor personalizado {@link KindeJwtAuthenticationConverter}
 *   para transformar los JWT en un objeto de autenticación compatible con Spring Security.
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfiguration {
  /**
   * Define la cadena de filtros de seguridad que intercepta todas las solicitudes HTTP.
   *
   * @param http instancia de {@link HttpSecurity} utilizada para construir las reglas de seguridad.
   * @return el {@link SecurityFilterChain} configurado.
   * @throws Exception si ocurre algún error en la configuración.
   */
  @Bean
  public SecurityFilterChain configure(HttpSecurity http) throws Exception {
    http.authorizeHttpRequests(authorize ->
        authorize
          .requestMatchers(HttpMethod.GET, "api/categories").permitAll()
          .requestMatchers(HttpMethod.GET, "api/products-shop/**").permitAll()
          .requestMatchers(HttpMethod.GET, "api/orders/get-cart-details").permitAll()
          .requestMatchers(HttpMethod.POST, "api/orders/webhook").permitAll()
          .requestMatchers("/api/**").authenticated())
      .csrf(AbstractHttpConfigurer::disable)
      .oauth2ResourceServer(
        oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(new KindeJwtAuthenticationConverter())));

    return http.build();
  }
}
