
GRANT SELECT, INSERT, UPDATE, DELETE
ON ecommerce_db.*
TO 'commercepulse_app'@'localhost';
ALTER USER 'commercepulse_app'@'localhost'
IDENTIFIED BY 'REPLACE_WITH_YOUR_LOCAL_PASSWORD';