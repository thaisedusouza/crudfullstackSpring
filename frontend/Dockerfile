# Etapa 1: Construir a aplicação Angular
FROM node:18 AS build-stage
WORKDIR /app

# Copia os arquivos de configuração de dependências
COPY package*.json ./

# Instala as dependências locais do projeto
RUN npm install --legacy-peer-deps

# Copia o restante do código do frontend
COPY . .

# Compila o projeto para produção
RUN npx ng build --configuration production

# Etapa 2: Nginx para servir os arquivos compilados
FROM nginx:alpine
COPY --from=build-stage /app/dist/* /usr/share/nginx/html/
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]