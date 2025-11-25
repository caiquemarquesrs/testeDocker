# Usar imagem base do OpenJDK 17 atualizada
FROM eclipse-temurin:17-jdk-alpine

# Definir diretório de trabalho
WORKDIR /app

# Copiar o código fonte para o container
COPY src/Main.java /app/

# Compilar a aplicação Java
RUN javac Main.java

# Comando para manter o container ativo e permitir interação
CMD ["sh"]
