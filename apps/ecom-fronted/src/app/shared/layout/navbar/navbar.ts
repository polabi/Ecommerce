import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { FaIconComponent } from '@fortawesome/angular-fontawesome';

/**
 * Componente de barra de navegación principal de la aplicación.
 * 
 * Este componente representa la barra de navegación superior que se muestra
 * en todas las páginas de la aplicación. Incluye enlaces de navegación
 * principales y utiliza Font Awesome para los iconos.
 * 
 * @example
 * ```html
 * <ecom-navbar></ecom-navbar>
 * ```
 * 
 * @author Equipo Frontend E-commerce
 * @since 2025
 */
@Component({
  // eslint-disable-next-line @angular-eslint/component-selector
  selector: 'ecom-navbar',
  imports: [RouterLink, FaIconComponent],
  templateUrl: './navbar.html',
  styleUrl: './navbar.scss',
})
export class Navbar {
  /**
   * Componente de navegación principal.
   * 
   * Maneja la navegación entre las diferentes secciones de la aplicación
   * y proporciona acceso rápido a las funcionalidades principales.
   */
}
