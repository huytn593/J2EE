@echo off
chcp 65001 > nul
javac -encoding UTF-8 -d out src/main/java/vn/edu/iuh/fit/se/*.java
java -Dfile.encoding=UTF-8 -cp out vn.edu.iuh.fit.se.Application
pause
