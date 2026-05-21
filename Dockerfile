FROM tomcat:10.1-jdk17

COPY target/gestioneAgenziaImmobiliare-1.0.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080