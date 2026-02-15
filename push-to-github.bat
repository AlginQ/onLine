@echo off
echo ==========================================
echo 推送代码到GitHub仓库
echo ==========================================

echo 正在添加所有文件...
git add .

echo 正在提交更改...
git commit -m "Update: %date% %time%"

echo 正在推送到GitHub...
git push origin main

echo.
echo ==========================================
echo 推送完成！
echo 仓库地址: https://github.com/AlginQ/onLine
echo ==========================================

pause