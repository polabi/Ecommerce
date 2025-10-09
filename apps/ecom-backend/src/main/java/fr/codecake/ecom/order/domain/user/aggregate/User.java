package fr.codecake.ecom.order.domain.user.aggregate;

import fr.codecake.ecom.order.domain.user.vo.*;
import fr.codecake.ecom.shared.error.domain.Assert;
import org.jilt.Builder;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Representa la entidad raíz del agregado {@code User} dentro del dominio de pedidos.
 *
 * <p>Un {@code User} modela a una persona registrada en el sistema, incluyendo su información
 * personal, dirección, roles (autoridades) y metadatos de auditoría. Esta entidad constituye
 * el punto central para gestionar la identidad y privilegios de acceso del usuario dentro de la aplicación.</p>
 *
 * <p>En el contexto de <b>Domain-Driven Design (DDD)</b>, esta clase actúa como
 * la raíz del agregado de usuario, garantizando la consistencia de sus invariantes
 * a través de validaciones en la creación y modificación de sus propiedades.</p>
 *
 * <p>Se utiliza el patrón {@link Builder} (proporcionado por {@code org.jilt.Builder})
 * para facilitar la construcción de instancias complejas de manera inmutable y legible.</p>
 *
 * <p>Los distintos atributos del usuario están encapsulados mediante objetos de valor
 * (Value Objects) como {@link UserEmail}, {@link UserFirstname} y {@link UserAddress},
 * lo que refuerza la integridad del modelo de dominio.</p>
 *
 * @author Mary
 * @version 1.0
 */
@Builder
public class User {

  private UserLastname lastname;

  private UserFirstname firstname;

  private UserEmail email;

  private UserPublicId userPublicId;

  private UserImageUrl imageUrl;

  private Instant lastModifiedDate;

  private Instant createdDate;

  private Set<Authority> authorities;

  private Long dbId;

  private UserAddress userAddress;

  private Instant lastSeen;

  public User(UserLastname lastname, UserFirstname firstname, UserEmail email, UserPublicId userPublicId, UserImageUrl imageUrl, Instant lastModifiedDate, Instant createdDate, Set<Authority> authorities, Long dbId, UserAddress userAddress, Instant lastSeen) {
    this.lastname = lastname;
    this.firstname = firstname;
    this.email = email;
    this.userPublicId = userPublicId;
    this.imageUrl = imageUrl;
    this.lastModifiedDate = lastModifiedDate;
    this.createdDate = createdDate;
    this.authorities = authorities;
    this.dbId = dbId;
    this.userAddress = userAddress;
    this.lastSeen = lastSeen;
  }

  private void assertMandatoryFields() {
    Assert.notNull("lastname", lastname);
    Assert.notNull("firstname", firstname);
    Assert.notNull("email", email);
    Assert.notNull("authorities", authorities);
  }

  public void updateFromUser(User user) {
    this.email = user.email;
    this.imageUrl = user.imageUrl;
    this.firstname = user.firstname;
    this.lastname = user.lastname;
  }

  public void initFieldForSignup() {
    this.userPublicId = new UserPublicId(UUID.randomUUID());
  }

  public static User fromTokenAttributes(Map<String, Object> attributes, List<String> rolesFromAccessToken) {

    return null;
  }

  public UserLastname getLastname() {
    return lastname;
  }

  public UserFirstname getFirstname() {
    return firstname;
  }

  public UserEmail getEmail() {
    return email;
  }

  public UserPublicId getUserPublicId() {
    return userPublicId;
  }

  public UserImageUrl getImageUrl() {
    return imageUrl;
  }

  public Instant getLastModifiedDate() {
    return lastModifiedDate;
  }

  public Instant getCreatedDate() {
    return createdDate;
  }

  public Set<Authority> getAuthorities() {
    return authorities;
  }

  public Long getDbId() {
    return dbId;
  }

  public UserAddress getUserAddress() {
    return userAddress;
  }

  public Instant getLastSeen() {
    return lastSeen;
  }
}

