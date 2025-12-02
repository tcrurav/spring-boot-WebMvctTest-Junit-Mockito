# Unit Tests Example using @WebMvcTest with JUnit and Mockito in Spring boot

This project is just an example of use of Unit Tests using @WebMvcTest with JUnit and Mockito in Spring boot.

This project has been a great help to create this example:
https://www.bezkoder.com/spring-boot-webmvctest/

In eclipse you could see the following tests running correctly:

![tests](/docs/screenshot-01.png)

## important dependencies in this project related to Testing

In this project we need this dependencies related to Testing:

```
<dependency>
	<groupId>org.springframework.boot</groupId>
	<artifactId>spring-boot-starter-test</artifactId>
	<scope>test</scope>
</dependency>

<dependency>
	<groupId>org.springframework.boot</groupId>
	<artifactId>spring-boot-starter-data-jpa-test</artifactId>
	<scope>test</scope>
</dependency>

<dependency>
	<groupId>org.springframework.boot</groupId>
	<artifactId>spring-boot-starter-webmvc-test</artifactId>
	<scope>test</scope>
</dependency>
```

## Prerequisites

You need a working environment with:
* [Git](https://git-scm.com) - You can install it from https://git-scm.com/downloads.

## Getting started

To test this project clone the project:

```
git clone https://github.com/tcrurav/spring-boot-WebMvctTest-Junit-Mockito.git
```

Open the backend with Eclipse and change the backend/src/main/resources/application.properties according to your database credentials.

Don't forget to create your database in MySQL.

Now you can start your backend project.

Happy coding with Spring Boot Testing.

Enjoy!!!

## Built With

* [Eclipse IDE](https://www.eclipse.org/ide/) - The IDE used
* [Maven](https://maven.apache.org/) - Dependency Management
* [Spring Tools 4](https://spring.io/tools) - The framework used
* [MySQL Workbench](https://www.mysql.com/products/workbench/) - The Database used

## Acknowledgments

* https://gist.github.com/PurpleBooth/109311bb0361f32d87a2. A very complete template for README.md files.
* https://www.conventionalcommits.org/en/v1.0.0/. A specification for adding human and machine readable meaning to commit messages.
* https://github.com/bezkoder/spring-boot-unit-test-rest-controller?tab=readme-ov-file. Spring Boot Rest API unit testing with Junit 5, Mockito, Maven.
* https://www.bezkoder.com/spring-boot-webmvctest/. Spring Boot – Rest Controller Unit Test with @WebMvcTest.

