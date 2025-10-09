import { Component } from '@angular/core';
import { FaIconComponent } from '@fortawesome/angular-fontawesome';

/**
 * Componente de pie de página de la aplicación.
 * 
 * Este componente representa el footer que se muestra en la parte inferior
 * de todas las páginas de la aplicación. Incluye información de copyright,
 * enlaces a redes sociales y enlaces útiles.
 * 
 * @example
 * ```html
 * <ecom-footer></ecom-footer>
 * ```
 * 
 * @author Equipo Frontend E-commerce
 * @since 2025
 */
@Component({
  selector: 'ecom-footer',
  imports: [FaIconComponent],
  templateUrl: './footer.html',
  styleUrl: './footer.scss',
})
export class Footer {
  /**
   * Componente de pie de página.
   * 
   * Proporciona información adicional y enlaces de navegación secundarios
   * que complementan la barra de navegación principal.
   */
}
