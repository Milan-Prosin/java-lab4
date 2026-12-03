@echo off
chcp 65001 > nul
call mvn clean package
java -p order-app\target\modules;order-app\target\order-app-1.0.jar -m order.app/com.example.order.app.Main
