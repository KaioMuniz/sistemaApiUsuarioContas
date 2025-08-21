#Criando uma máquina virtual do JDK21
FROM openjdk:21

#Criando uma pasta para copiar o conteudo do projeto
WORKDIR /app

#Copiando os arquivos do projeto para dentro desta pasta
COPY . /app

#Fazer o deploy (implantação / publicação) do projeto
RUN ./mvnw -B clean package -DskipTests

#Informar a porta em que o projeto será executado
EXPOSE 8082

#Executar o projeto
CMD ["java", "-jar", "target/projetoUsuariosApi-0.0.1-SNAPSHOT.jar"]