<p align="center">
  <img src="/img/logo-epigijon.png" alt="EPI Gijón logo" width="200"/>
</p>

# Práctica: Tecnologías de Servidor/Tecnologías de Cliente

## Equipo TEW1- 12

- [Jose Soeiro](https://github.com/J27REPO)    -UO296611@uniovi.es
- [Adrián Blanco](https://github.com/uo294437) -UO294437@uniovi.es

## Contenido

- [Práctica 1: Tecnologías de Servidor](#práctica-1-tecnologías-de-servidor)
  - [Equipo TEW1- 12](#equipo-tew1--12)
  - [Contenido](#contenido)
  - [Mapa de Navegación\[^1\]](#mapa-de-navegación1)
  - [Descripción de las acciones asociadas a las transiciones de pantalla \[^2\]](#descripción-de-las-acciones-asociadas-a-las-transiciones-de-pantalla-2)
  - [Decisiones de implementación\[^3\]](#decisiones-de-implementación3)

---

## Mapa de Navegación

A continuación se presenta el mapa de navegación de la aplicación:

<div style="zoom:1.5">

```mermaid

  ---
title: Navigation Diagram
---
stateDiagram-v2
    %% =====================
    %% LOGIN FLOW
    %% =====================
    login.xhtml --> admin/ListadoIncidenciasAdmin.xhtml: Administrador
    login.xhtml --> tecnico/ListadoIncidencias.xhtml: Técnico
    login.xhtml --> usuario/ListadoIncidencias.xhtml: Usuario
    login.xhtml --> login.xhtml: errorLogin
    
    %% =====================
    %% ADMINISTRADOR
    %% =====================
    admin/ListadoIncidenciasAdmin.xhtml --> admin/detalle.xhtml: detalle
    admin/ListadoIncidenciasAdmin.xhtml --> admin/crearUsuario.xhtml: menú
    admin/ListadoIncidenciasAdmin.xhtml --> admin/listadoUsuarios.xhtml: menú
    admin/ListadoIncidenciasAdmin.xhtml --> admin/Estadisticas.xhtml: menú
    admin/crearUsuario.xhtml --> admin/listadoUsuarios.xhtml: limpiar
    admin/Estadisticas.xhtml --> admin/detalle.xhtml: redireccion
    admin/detalle.xhtml --> admin/ListadoIncidenciasAdmin.xhtml: volverListado
    admin/ListadoIncidenciasAdmin.xhtml --> login.xhtml: logout

    %% =====================
    %% TECNICO
    %% =====================
    tecnico/ListadoIncidencias.xhtml --> tecnico/detalleTecnico.xhtml: detalleUsuario
    tecnico/detalleTecnico.xhtml --> tecnico/ListadoIncidencias.xhtml: volverListadoTecnico
    tecnico/ListadoIncidencias.xhtml --> login.xhtml: logout

    %% =====================
    %% USUARIO
    %% =====================
    usuario/ListadoIncidencias.xhtml --> usuario/detalleUsuario.xhtml: verDetalles
    usuario/ListadoIncidencias.xhtml --> usuario/crearIncidencia.xhtml: crearIncidencia
    usuario/crearIncidencia.xhtml --> usuario/ListadoIncidencias.xhtml: exitoCreacion
    usuario/detalleUsuario.xhtml --> usuario/ListadoIncidencias.xhtml: volverListadoUsuario
    usuario/ListadoIncidencias.xhtml --> login.xhtml: logout


````
</div>

---

## Descripción de las acciones asociadas a las transiciones de pantalla

1. index.xhtml → login.xhtml (iniciar sesión):
El usuario accede a la página de inicio y selecciona la opción para iniciar sesión, redirigiéndose al formulario de autenticación.

2. login.xhtml → dashboard.xhtml (éxito):
Tras ingresar credenciales válidas, el sistema valida al usuario y lo redirige al panel principal.

3. dashboard.xhtml → profile.xhtml (ver perfil):
Desde el panel principal, el usuario puede acceder a su perfil para visualizar y editar información personal.

4. dashboard.xhtml → settings.xhtml (configuración):
El usuario puede acceder a la configuración de la aplicación para personalizar opciones.

5. settings.xhtml → dashboard.xhtml (guardar cambios):
Una vez realizadas las modificaciones en la configuración, el usuario guarda los cambios y regresa al panel principal.

6. profile.xhtml → dashboard.xhtml (volver):
Desde la página de perfil, el usuario puede regresar al panel principal.

7. dashboard.xhtml → logout.xhtml (cerrar sesión):
El usuario puede cerrar sesión desde el panel principal, redirigiéndose a la página de cierre de sesión.

---
## Decisiones de implementación

1. alidación de credenciales:
Se implementó un sistema de autenticación basado en tokens para garantizar la seguridad en el inicio de sesión.

2. Gestión de sesiones:
Se utilizó una librería de manejo de sesiones para mantener el estado del usuario mientras navega por la aplicación.

3. Diseño responsivo:
Todas las páginas se diseñaron utilizando CSS y frameworks como Bootstrap para garantizar una experiencia óptima en dispositivos móviles y de escritorio.

4. Navegación dinámica:
Se emplearon rutas dinámicas y controladores para gestionar las transiciones entre pantallas de manera eficiente.

5. Persistencia de datos:
Los datos del usuario se almacenan en una base de datos relacional, y se accede a ellos mediante un ORM para facilitar las operaciones CRUD.

6. Manejo de errores:
Se añadieron páginas de error personalizadas para manejar casos como credenciales inválidas o errores en el servidor.