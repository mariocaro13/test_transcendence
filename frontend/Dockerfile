# ============================
# RUNTIME STAGE
# ============================
FROM nginx:stable-alpine

COPY default.conf.template /etc/nginx/templates/default.conf.template
COPY export/html5 /usr/share/nginx/html

EXPOSE 80
EXPOSE 443
