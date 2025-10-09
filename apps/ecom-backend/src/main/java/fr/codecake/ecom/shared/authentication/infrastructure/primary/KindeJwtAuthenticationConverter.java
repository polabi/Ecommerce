package fr.codecake.ecom.shared.authentication.infrastructure.primary;

import fr.codecake.ecom.shared.authentication.application.AuthenticatedUser;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.Stream;
/**
 * Convertidor personalizado de tokens JWT para la plataforma Kinde.
 *
 * Esta clase se encarga de transformar un {@link Jwt} (token firmado emitido por un
 * proveedor de identidad) en un objeto de autenticación que Spring Security pueda
 * utilizar internamente para gestionar permisos y roles de usuario.
 *
 * Responsabilidades:
 * - Extraer las autoridades (roles o permisos) embebidas en el token JWT.
 * - Combinar las autoridades por defecto con las específicas de la aplicación.
 * - Construir un {@link JwtAuthenticationToken} válido con toda la información de seguridad.
 */
public class KindeJwtAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

  /**
   * Convierte un token JWT en una instancia de {@link JwtAuthenticationToken}.
   *
   * @param source el token JWT recibido por el servidor de recursos.
   * @return una autenticación válida con las autoridades extraídas del token.
   */
  @Override
  public AbstractAuthenticationToken convert(@NonNull Jwt source) {
    return new JwtAuthenticationToken(source,
      Stream.concat(new JwtGrantedAuthoritiesConverter().convert(source).stream(), extractResourceRoles(source).stream()).collect(Collectors.toSet()));
  }
  /**
   * Extrae las autoridades personalizadas definidas por la aplicación
   * desde las reclamaciones (claims) del token JWT.
   *
   * @param jwt el token JWT que contiene los roles del usuario autenticado.
   * @return una colección de {@link GrantedAuthority} basada en los roles extraídos.
   */
  private Collection<? extends GrantedAuthority> extractResourceRoles(Jwt jwt) {
    return AuthenticatedUser.extractRolesFromToken(jwt).stream()
      .map(SimpleGrantedAuthority::new)
      .collect(Collectors.toSet());
  }
}
