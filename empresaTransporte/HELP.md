# Para agregar nuevos microservicios!
1) crear una nueva carpeta independiente con el siguiente formato en empresaTransporte: ejemplo-service
2) crear todas las carpetas: ejemplo-service.src.main.java
3) crear el proyecto de punto de entrada spring con el nombre servicioAplication 
4) copiar el pom.xml de api-gateway y ponerlo a la altura de ejemplo-service/pom.xml 
5) agregar un dokerfile en la carpeta ejemplo copiando al dockerfile de apigateway y cambiando los nombres 
6) agregar un nuevo servicio a docker-compose.yml copiando al api-gateway y agregando un puerto que no este en uso, 
incluir el formato autoincremental de a un digito: 8081, 8082, 8083 (para que los puertos de los servicios no colisionen)
7) compilar el codigo parado en la carpeta donde esté el .java con maven con mvn clean package -DskipTests

8) jecutar docker compose build --no-cache y luego  docker compose up -d
