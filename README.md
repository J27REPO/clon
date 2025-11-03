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

### Login

login.xhtml → admin/ListadoIncidenciasAdmin.xhtml:
Transición realizada tras un inicio de sesión correcto de un usuario con rol Administrador. Acción ejecutada desde el método login() del bean BeanLogin.

login.xhtml → tecnico/ListadoIncidencias.xhtml:
Transición realizada tras un inicio de sesión correcto de un usuario con rol Técnico.

login.xhtml → usuario/ListadoIncidencias.xhtml:
Transición realizada tras un inicio de sesión correcto de un usuario con rol Usuario.

login.xhtml → login.xhtml:
Transición que se produce cuando hay un error de autenticación (errorLogin).

### Administrador

ListadoIncidenciasAdmin.xhtml → detalle.xhtml:
Enlace que permite consultar el detalle de una incidencia seleccionada.
Acción disparada por el <h:link outcome="detalle">.

ListadoIncidenciasAdmin.xhtml → crearUsuario.xhtml:
Navegación mediante el menú lateral del template admin (<p:menuitem outcome="crearUsuario">).

ListadoIncidenciasAdmin.xhtml → listadoUsuarios.xhtml:
Navegación mediante el menú (<p:menuitem outcome="listadoUsuarios">).

ListadoIncidenciasAdmin.xhtml → Estadisticas.xhtml:
Navegación mediante el menú (<p:menuitem outcome="Estadisticas">).

crearUsuario.xhtml → listadoUsuarios.xhtml:
Acción de limpiar formulario o volver tras crear un usuario correctamente.
Outcome definido como "limpiar" en el faces-config.xml.

Estadisticas.xhtml → detalle.xhtml:
Transición producida al seleccionar un elemento que redirige al detalle de incidencia.

detalle.xhtml → ListadoIncidenciasAdmin.xhtml:
Acción de volver al listado principal, mediante un botón con outcome "volverListado".

ListadoIncidenciasAdmin.xhtml → login.xhtml:
Acción de cerrar sesión (#{BeanLogin.logout}), definida como "exitoLogout" en faces-config.xml.

### Técnico

ListadoIncidencias.xhtml → detalleTecnico.xhtml:
Enlace en el listado que permite consultar los detalles de una incidencia asignada.
Acción disparada por <h:link outcome="detalleTecnico">.

detalleTecnico.xhtml → ListadoIncidencias.xhtml:
Botón de volver al listado de incidencias del técnico.

ListadoIncidencias.xhtml → login.xhtml:
Acción de logout desde el menú del template técnico.

### Usuario

ListadoIncidencias.xhtml → detalleUsuario.xhtml:
Enlace que permite ver los detalles de una incidencia concreta del usuario.
Acción disparada por <h:link outcome="detalleUsuario">.

ListadoIncidencias.xhtml → crearIncidencia.xhtml:
Enlace o botón que permite crear una nueva incidencia.

crearIncidencia.xhtml → ListadoIncidencias.xhtml:
Transición tras un envío exitoso del formulario de creación de incidencia (exitoCreacion).

detalleUsuario.xhtml → ListadoIncidencias.xhtml:
Botón de volver al listado principal de incidencias.

ListadoIncidencias.xhtml → login.xhtml:
Acción de cerrar sesión, mediante el menú del template usuario.



---
## Decisiones de implementación

1. Gestión de Autenticación y Sesión (CDI y JSF)
Bean de Sesión: Se utiliza un bean de CDI (@Named("BeanLogin")) con ámbito de sesión (@SessionScoped) para gestionar el estado del usuario logueado.

Almacenamiento en Sesión HTTP: Tras un login exitoso, el objeto Usuario completo se almacena directamente en el SessionMap de FacesContext (que es una abstracción de la HttpSession) bajo la clave "LOGGEDIN_USER".

Lógica de Roles en el Bean: El BeanLogin no solo gestiona el login/logout, sino que también centraliza la comprobación de roles con métodos auxiliares (isAdmin(), isTecnico(), isUsuario()). Estos métodos consultan el SessionMap para verificar el rol del usuario actual.

2. Control de Acceso y Seguridad (Servlet Filter)
Filtrado de Peticiones: Se ha optado por un jakarta.servlet.Filter (@WebFilter) llamado LoginFilter para proteger las áreas privadas.

Patrones de URL Protegidos: El filtro intercepta todas las peticiones a /admin/*, /tecnico/* y /usuario/*.

Lógica de Autorización (RBAC):

El filtro comprueba si existe el atributo "LOGGEDIN_USER" en la HttpSession. Si no existe, redirige a /login.xhtml.

Si el usuario existe, se extrae su rol (.getRol()).

Se implementa una lógica de permisos jerárquica:

Administrador: Puede acceder a todo.

Tecnico: Puede acceder a /tecnico/* y /usuario/*, pero no a /admin/*.

Usuario: Solo puede acceder a /usuario/*.

Cualquier intento de acceso no autorizado es redirigido a la página de login.

3. Navegación (JSF Navegación Declarativa)
Navegación basada en faces-config.xml: Todo el flujo de navegación de la aplicación se define de forma declarativa en WEB-INF/faces-config.xml usando <navigation-rule>.

Outcomes Dinámicos desde el Bean: La navegación principal tras el login es dinámica. El método BeanLogin.login() devuelve un outcome (String) que coincide con el rol del usuario. faces-config.xml mapea estos outcomes ("Administrador", "Tecnico", "Usuario") a las páginas de inicio de cada rol.

Redirecciones (Redirect): La mayoría de las navegaciones clave (login, logout, creación) incluyen la etiqueta <redirect/>. Esto fuerza al navegador a realizar una nueva petición GET, limpiando la URL y previniendo reenvíos de formulario.

4. Internacionalización (i18n)
Gestión de Idioma (Bean de Sesión): Se utiliza un bean de sesión (@Named("settings"), BeanSettings.java) para almacenar el Locale (idioma) seleccionado por el usuario.

Cambio de Idioma: Los métodos setSpanish() y setEnglish() en BeanSettings actualizan el Locale en el ViewRoot de FacesContext.

Resource Bundles: El faces-config.xml declara el resource bundle base (es.tew.Messages) bajo la variable msgs. Esto permite a JSF cargar automáticamente los ficheros .properties (ej. messages_es.properties, messages_en.properties) según el Locale almacenado en el BeanSettings.