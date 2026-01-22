FROM ubuntu:20.04

RUN apt-get update && \
    apt-get install -y wget && \
    apt-get install -y redis-tools && \
    wget https://download.java.net/java/GA/jdk20.0.2/6e380f22cbe7469fa75fb448bd903d8e/9/GPL/openjdk-20.0.2_linux-x64_bin.tar.gz && \
    tar -xvf openjdk-20.0.2_linux-x64_bin.tar.gz && \
    mv jdk-20.0.2 /opt/jdk-20.0.2 && \
    rm openjdk-20.0.2_linux-x64_bin.tar.gz

ENV JAVA_HOME /opt/jdk-20.0.2
ENV PATH $JAVA_HOME/bin:$PATH

RUN java -version

WORKDIR /app
COPY target/ServiceServer-0.0.1-SNAPSHOT.jar /app/service-server.jar

EXPOSE 9000

ENTRYPOINT ["java", "-jar", "service-server.jar"]