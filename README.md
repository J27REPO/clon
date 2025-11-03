
# Práctica 1: Tecnologías de Servidor

## Equipo TEW1- 12

- [Jose Soeiro](https://github.com/J27REPO)    -UO296611@uniovi.es
- [Adrián Blanco](https://github.com/uo294437) -UO294437@uniovi.es

## Contenido

- [Práctica 1: Tecnologías de Servidor](#práctica-1-tecnologías-de-servidor)
  - [Equipo TEW1- 12](#equipo-tew1--12)
  - [Contenido](#contenido)
  - [Mapa de Navegación](#mapa-de-navegación)
  - [Descripción de las acciones asociadas a las transiciones de pantalla](#descripción-de-las-acciones-asociadas-a-las-transiciones-de-pantalla)
    - [Login](#login)
    - [Administrador](#administrador)
    - [Técnico](#técnico)
    - [Usuario](#usuario)
  - [Decisiones de implementación](#decisiones-de-implementación)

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

Esto sucede cuando un usuario que es administrador inicia sesion de forma correcta. Que el usuario sea correcto y la redirrecion a admin/ListadoIncidenciasAdmin.xhtml se hace en el metodo login() que esta en BeanLogin. 

login.xhtml → tecnico/ListadoIncidencias.xhtml:
Esto sucede cuando un usuario que es técnico inicia sesion de forma correcta. 

login.xhtml → usuario/ListadoIncidencias.xhtml:
Esto sucede cuando un usuario que tiene el rol de usuario inicia sesion de forma correcta.

login.xhtml → login.xhtml:
Cuando se produce un error de inicio de sesión (DNI/contraseña incorrectos) no se hace ninguna transición de pantalla.

### Administrador

ListadoIncidenciasAdmin.xhtml → detalle.xhtml:
Cada incidencia listada contiene un enlace el cual te dirige a detalle.xhtml y te muestra en más detalle la incidencia sobre la que se pulso para obtener los detalles. 


ListadoIncidenciasAdmin.xhtml → crearUsuario.xhtml:
Se puede accer a crearUsuario.xhtml mediante un menú que se muestra al principio de la página. Este menú es generico para todos los administradores y sale en todas las vistas de estos. 


ListadoIncidenciasAdmin.xhtml → listadoUsuarios.xhtml:
Se puede accer a listadoUsuarios.xhtml mediante un menú que se muestra al principio de la página


ListadoIncidenciasAdmin.xhtml → Estadisticas.xhtml:
Se puede accer a Estadisticas.xhtml mediante un menú que se muestra al principio de la página

crearUsuario.xhtml → listadoUsuarios.xhtml:
Una vez se crea un usuario se generara una contraseña aleatoria para este y se mostrara en la vista una vez pase esto hay un boton de continuar al pulsalo nos llevara a listadoUsuarios.xhtml en la que podremos ver el nuevo usuario que acabamos de crear.

Estadisticas.xhtml → detalle.xhtml:
En Estadisticas.xhtml vamos a ver cual es la incidencia más antigua sin resolver y tendremos un boton el cual al pulsar nos llevara a ver los detalles de esta incidencia

detalle.xhtml → ListadoIncidenciasAdmin.xhtml:
Si pulsamos el botón de volver al listado este nos llevara al listado (ListadoIncidenciasAdmin.xhtml)

ListadoIncidenciasAdmin.xhtml → login.xhtml:
Una vez que cerremos sesión pulsando al boton de cerrar sesión del menú se cerrara sesión y volveremos a login.xhtml para volver a iniciar sesión si fuera necesario e indicarnos que la sesión se cerro correctamente.

### Técnico

ListadoIncidencias.xhtml → detalleTecnico.xhtml:
Cada incidencia listada contiene un enlace el cual te dirige a detalle.xhtml y te muestra en más detalle la incidencia sobre la que se pulso para obtener los detalles.

detalleTecnico.xhtml → ListadoIncidencias.xhtml:
Si pulsamos el botón de volver al listado este nos llevara al listado (ListadoIncidencias.xhtml)

ListadoIncidencias.xhtml → login.xhtml:
Una vez que cerremos sesión pulsando al boton de cerrar sesión del menú se cerrara sesión y volveremos a login.xhtml para volver a iniciar sesión si fuera necesario e indicarnos que la sesión se cerro correctamente.

### Usuario

ListadoIncidencias.xhtml → detalleUsuario.xhtml:
Cada incidencia listada contiene un enlace el cual te dirige a detalle.xhtml y te muestra en más detalle la incidencia sobre la que se pulso para obtener los detalles. 

ListadoIncidencias.xhtml → crearIncidencia.xhtml:
Enlace en el menú de la plantilla de usuario la cual te permite acceder a crearIncidencia.xhtml.

crearIncidencia.xhtml → ListadoIncidencias.xhtml:
Una vez se crea la incidencia correctamente se redirige a ListadoIncidencias.xhtml en la cual podremos ver la nueva incidencia entre las demás si es que hay alguna.

detalleUsuario.xhtml → ListadoIncidencias.xhtml:
Si pulsamos el botón de volver al listado este nos llevara al listado (ListadoIncidencias.xhtml)

ListadoIncidencias.xhtml → login.xhtml:
Una vez que cerremos sesión pulsando al boton de cerrar sesión del menú se cerrara sesión y volveremos a login.xhtml para volver a iniciar sesión si fuera necesario e indicarnos que la sesión se cerro correctamente.



---
## Decisiones de implementación

1. Gestión de Autenticación y Sesión (CDI y JSF)
Bean de Sesión: Se utiliza un bean de CDI (@Named("BeanLogin")) con ámbito de sesión (@SessionScoped) para gestionar el estado del usuario que inicio sesión.

En Sesión HTTP: Tras un inicio de sesión con exito, el DTO Usuario (sin la contraseña) se guarda en el SessionMap de FacesContext (que es una abstracción de la HttpSession) bajo la clave "LOGGEDIN_USER".

Lógica de Roles en el Bean: El BeanLogin no solo gestiona el login/logout, sino que también tiene la comprobación de roles mediante métodos auxiliares (isAdmin(), isTecnico(), isUsuario()). Estos métodos consultan el SessionMap para comprobar el rol del usuario que tiene sesión iniciada.

2. Control de Acceso y Seguridad (Servlet Filter)

Para controlar el acceso indevido a partes restringidas de la web decidimos crear LoginFilter (@WebFilter) en el cual restringimos el acceso a todas nuestras vistas para los usuarios no logeados menos la de login.xhtml para permitir el inicio de sesión de los usuario.

Para que cada usuario solo pueda acceder a las vistas que le pertenecen obtenemos el Usuario que guardamos previamente en BeanLogin y comprobamos el rol de este y como tenemos separadas en carpetas diferentes las vistas a las que puede acceder cada usuario por rol (Con esto lo que conseguimos es que las urls de cada vista sean rol/vista.xhtml) filtramos la url y si contiene el rol del usuario se le permite acceder y si no pues el usuario se le redigira al login ya que no tiene acceso a la vista que quiere acceder.  

3. Navegación (JSF Navegación Declarativa)
La navegación entre las diferentes vistas se basa sobre todo en los plantillas creadas para cada rol de usuario (administrador,técnico,usuarios) las cuales contienen botones con diferentes funcionalidades (ajustadas a cada rol) 

Tambien tenemos redirecciones. Por ejemplo cuando un usario inicia sesión de forma correcta se redirecciona del login.xhtml a rol/listarIncidencias. Esto lo hacemos mediante el metodo login() del BeanLogin el cual devuelve el rol del usuario que esta iniciando sesión, si este es correcto mediante un faces-config.xml en el cual definimos que si de esa vista sale un rol de usuario nos rediriga a la url mencionada anteriormente.


4. Internacionalización (i18n)
Gestión de Idioma (Bean de Sesión): Se utiliza un bean de sesión (@Named("settings"), BeanSettings.java) para almacenar el idioma seleccionado por el usuario.

Este idioma almacenado se puede cambiar mediante el menú que tiene cada rol en el cual incluye dos enlaces uno para el idioma de español y otro para el idioma de ingles.


