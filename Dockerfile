FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY App.java /app/App.java

RUN javac App.java

CMD ["java", "App"]