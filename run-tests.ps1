$env:JAVA_HOME = "C:\Program Files\Java\jdk-11.0.2"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
$mvn = "C:\Program Files\JetBrains\IntelliJ IDEA 2026.3\plugins\maven-plugin\lib\maven3\bin\mvn.cmd"
$root = "C:\Users\Administrator\Doubao\chats\2026-12-28\new-chat\java-junit-demo"

Set-Location $root
Write-Host "===== Java JUnit 单元测试  (java-junit-demo) =====" -ForegroundColor Cyan
Write-Host "项目目录: $root"
Write-Host ""

& $mvn clean test

Write-Host ""
Read-Host "===== 测试结束，截图后按回车键关闭窗口 ====="
