FROM openjdk:21


copy src/main/java/ /temp

WORKDIR temp

CMD java com.Project1.Launcher