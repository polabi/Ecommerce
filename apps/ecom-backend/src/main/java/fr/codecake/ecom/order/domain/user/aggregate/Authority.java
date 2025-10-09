package fr.codecake.ecom.order.domain.user.aggregate;

import fr.codecake.ecom.order.domain.user.vo.AuthorityName;
import fr.codecake.ecom.shared.error.domain.Assert;
import org.jilt.Builder;
/**
 * Representa una autoridad o rol dentro del sistema de usuarios.
 *
 * <p>En el contexto del dominio, una {@code Authority} define el nivel de acceso o
 * los permisos que puede tener un usuario dentro de la aplicación.
 * Por ejemplo: {@code ADMIN}, {@code CUSTOMER}, {@code MANAGER}, etc.</p>
 *
 * <p>Esta clase forma parte del agregado {@code User} y actúa como un
 * Value Object, dado que su identidad depende únicamente del nombre
 * de la autoridad ({@link AuthorityName}).</p>
 *
 * <p>Se utiliza el patrón Builder (a través de {@link org.jilt.Builder}) para
 * facilitar la creación de instancias de {@code Authority} de manera
 * fluida y legible.</p>
 *
 * <p>Las instancias de esta clase son inmutables y validadas en el momento
 * de su creación para garantizar la consistencia del dominio.</p>
 *
 * @author Mary
 * @version 1.0
 */
@Builder
public class Authority {

  private AuthorityName name;

  public Authority(AuthorityName authorityName) {
    Assert.notNull("name", authorityName);
    this.name = authorityName;
  }

  public AuthorityName getName() {
    return name;
  }
}
