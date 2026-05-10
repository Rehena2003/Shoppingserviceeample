FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY target/shoppingservice.jar shopping.jar
EXPOSE 8900
ENTRYPOINT ["java", "-jar", "shopping.jar"]