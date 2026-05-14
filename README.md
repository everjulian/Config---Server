# Spring Cloud Config Server

Este proyecto implementa un Servidor de Configuración centralizado utilizando **Spring Cloud Config**.

## ¿Qué es Config Server y para qué sirve?

En una arquitectura de microservicios, mantener las configuraciones (`application.yml` o `application.properties`) dentro de cada proyecto se vuelve difícil de manejar. **Spring Cloud Config Server** proporciona un lugar centralizado para gestionar las configuraciones de todos los microservicios en todos los entornos.

De esta forma, en lugar de que `categoria-service` y `producto-service` tengan sus propios archivos de configuración codificados, se conectan a este `config-server` al arrancar para obtener sus parámetros (como puertos, conexiones a bases de datos, mensajes personalizados, etc.).

## Características de este proyecto

- **Puerto:** `8888` (Puerto por defecto para Config Server).
- **Modo:** `native` (Local). En lugar de requerir un repositorio Git, busca los archivos de configuración localmente dentro de la carpeta `config-repo/`.
- **Dependencias Principales:** `spring-cloud-config-server`, `spring-boot-starter-web`.

## Cómo ejecutarlo

Asegúrate de tener Java 21 o superior instalado. Este proyecto utiliza Maven.

Para iniciar el servidor, ejecuta desde la carpeta raíz del proyecto:

```bash
./mvnw spring-boot:run
```
*(En Windows puedes usar `mvnw.cmd spring-boot:run`)*

El servidor arrancará en `http://localhost:8888`.

## Cómo probarlo

Una vez que el servidor esté en ejecución, puedes probar que está sirviendo las configuraciones correctamente accediendo a los siguientes endpoints (puedes abrirlos en tu navegador o usar Postman/curl):

- Configuración para Categoria Service:
  [http://localhost:8888/categoria-service/default](http://localhost:8888/categoria-service/default)

- Configuración para Producto Service:
  [http://localhost:8888/producto-service/default](http://localhost:8888/producto-service/default)

Deberías ver una respuesta JSON con la configuración que hemos definido en los archivos dentro de `config-repo/`.

## Cómo lo consumirían `categoria-service` y `producto-service`

Para que tus otros microservicios obtengan su configuración de este servidor, debes agregar la dependencia de cliente de Config Server en sus respectivos `build.gradle` o `pom.xml`:

```xml
<!-- Para Maven (pom.xml) -->
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-config</artifactId>
</dependency>
```

Y luego, en el archivo `application.yml` de cada microservicio, debes configurarlo para que importe la configuración:

**Ejemplo para `categoria-service/src/main/resources/application.yml`:**
```yaml
spring:
  application:
    name: categoria-service
  config:
    import: optional:configserver:http://localhost:8888
```

Al arrancar, `categoria-service` se conectará automáticamente a `http://localhost:8888`, pedirá la configuración para `categoria-service`, y aplicará el puerto `8081` y el mensaje de prueba que definimos.

## Cambiar a repositorio Git en el futuro (Opcional)

Si más adelante deseas usar un repositorio de GitHub para almacenar las configuraciones en lugar de la carpeta local, puedes cambiar el archivo `src/main/resources/application.yml` del Config Server de esta forma:

```yaml
server:
  port: 8888

spring:
  application:
    name: config-server
  cloud:
    config:
      server:
        git:
          uri: https://github.com/tu-usuario/tu-repo-de-configuracion.git
          default-label: main
```
Y eliminar `spring.profiles.active: native`.
