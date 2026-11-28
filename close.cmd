chcp 65001
adb kill-server
ping -n 60 127.0.0.1 >> null
taskkill -f -t -im chromedriver.exe
taskkill -f -t -im chrome.exe
for /f "tokens=5" %%a in ('netstat -aon ^| find ":4444" ^| find "LISTENING"') do taskkill /f /t /pid %%a
for /f "tokens=5" %%a in ('netstat -aon ^| find ":4723" ^| find "LISTENING"') do taskkill /f /t /pid %%a
for /f "tokens=5" %%a in ('netstat -aon ^| find ":4771" ^| find "LISTENING"') do taskkill /f /t /pid %%a
for /f "tokens=5" %%a in ('netstat -aon ^| find ":8111" ^| find "LISTENING"') do taskkill /f /t /pid %%a
for /f "tokens=5" %%a in ('netstat -aon ^| find ":8113" ^| find "LISTENING"') do taskkill /f /t /pid %%a
for /f "tokens=5" %%a in ('netstat -aon ^| find ":5556" ^| find "LISTENING"') do taskkill /f /t /pid %%a
for /f "tokens=5" %%a in ('netstat -aon ^| find ":5554" ^| find "LISTENING"') do taskkill /f /t /pid %%a
taskkill /F /IM adb.exe
taskkill /F /IM node.exe
taskkill /F /IM emulator64-crash-service.exe
taskkill /F /IM emulator.exe
"C:\Program Files (x86)\VMware\VMware Workstation\vmrun" stop "C:\MacOS\vm1\macOS Catalina.vmx"
"C:\Program Files (x86)\VMware\VMware Workstation\vmrun" stop "C:\MacOS\vm2\macOS Catalina.vmx"
"C:\Program Files (x86)\VMware\VMware Workstation\vmrun" stop "C:\MacOS\vm3\macOS Catalina.vmx"
"C:\Program Files (x86)\VMware\VMware Workstation\vmrun" stop "C:\MacOS\vm4\macOS Catalina.vmx"
REM "C:\Program Files (x86)\VMware\VMware Workstation\vmrun" stop "C:\MacOS\vm5\macOS Catalina.vmx"
ping -n 60 127.0.0.1 >> null
for /f "tokens=5" %%a in ('netstat -aon ^| find ":4445" ^| find "LISTENING"') do taskkill /f /t /pid %%a
for /f "tokens=5" %%a in ('netstat -aon ^| find ":5037" ^| find "LISTENING"') do taskkill /f /t /pid %%a
ping -n 60 127.0.0.1 >> null
@set ERRORLEVEL=0