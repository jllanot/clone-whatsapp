![Kruger Corp](https://img.shields.io/badge/Kruger_Corp_®-Copyright_2022-blue)

# WpRootRoot

Base project for Springboot 3 applications.
This project was generated with [Spring boot 3](https://spring.io/projects/spring-boot)

[https://aplpre.favorita.ec/wpServices/swagger-ui/index.html](https://aplpre.favorita.ec/wpServices/swagger-ui/index.html)

## First steps
### 1. Important
```
Use Java jdk-21 with gradle v8.7
```

### 2. Clone
```
git clone https://user@bitbucket.org/corporacionfavorita/wp-root-root.git
```

### 3. Install dependencies
Locate at the root folder project and install dependencies
```
gradlew clean build
```

### 4. Run development server
    1. `java -jar wp-root-services.jar`  (spring boot takes the default profile)
    
    2. `java -jar -Dspring.profiles.active=CONSOLA wp-root-services-1.0.99-SNAPSHOT.jar`  (spring boot takes the CONSOLA profile)
    
    3. `SPRING_PROFILES_ACTIVE=CONSOLA java -jar wp-root-services-1.0.99-SNAPSHOT.jar`  (spring boot takes the CONSOLA profile)
    
    4. `SPRING_PROFILES_ACTIVE=CONSOLA gradle bootRun`  (spring boot takes the CONSOLA profile))

    5. Define environment variable
        `export SPRING_PROFILES_ACTIVE='CONSOLA'` for linux or macos and window `SET SPRING_PROFILES_ACTIVE='CONSOLA'`

# New backend project from this template

Review in detail the documentation for springboot projects https://favorita.atlassian.net/wiki/spaces/CWC/pages/3345154092/Repositorio+fwk-base-root+Spring+boot+3 and then:

1. Clone the assigned repository for your project
2. Copy the base project files EXCEPT the .git folder

## ClientId Configuration
1. Request the creation of the clientId in keycloak https://favorita.atlassian.net/wiki/spaces/KEY/pages/2556198982/KEY-+Solicitar+creaci+n+client+id
2. Copy the clientId in the .yaml environment files.

v3.0.0
