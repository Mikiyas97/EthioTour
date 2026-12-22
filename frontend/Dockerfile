FROM node:20-alpine AS build
WORKDIR /app

COPY package.json package-lock.json ./
RUN npm ci

COPY . .
RUN npm run build

FROM nginx:1.27-alpine

COPY --from=build /app/dist /usr/share/nginx/html
COPY nginx.conf.template /etc/nginx/templates/default.conf.template

ENV PORT=80 \
    BACKEND_URL=http://localhost:8080

EXPOSE 80

CMD ["/bin/sh", "-c", "export BACKEND_URL=${BACKEND_URL%/}; exec /docker-entrypoint.sh nginx -g 'daemon off;'"]
