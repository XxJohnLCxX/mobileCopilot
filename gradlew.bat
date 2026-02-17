@echo off
setlocal
set DIR=%~dp0
if exist "%DIR%gradle\wrapper\gradle-wrapper.jar" (
  set CLASSPATH=%DIR%gradle\wrapper\gradle-wrapper.jar
  set GRADLE_USER_HOME=%DIR%.gradle
  java -Xmx64m -cp "%CLASSPATH%" org.gradle.wrapper.GradleWrapperMain %*
) else (
  echo The Gradle wrapper was not found in the expected location.
  exit /b 1
)
