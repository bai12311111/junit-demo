@echo off
chcp 65001 >nul
powershell -NoExit -ExecutionPolicy Bypass -File "%~dp0run-tests.ps1"
