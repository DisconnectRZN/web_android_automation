 @set "configfile=%1"
 @set "logfile=%2.log"
 @set "nodeport=%3"
 @set "chromeport=%4"

 @echo node config: %configfile%
 @echo logfile: %logfile%
 @echo node port: %nodeport%
 @echo chrome port: %chromeport%


 start cmd /c appium --chromedriver-executable chromedriver.exe -p %nodeport% --chromedriver-port %chromeport% --nodeconfig %configfile% ^>^> %logfile%

 :check
 ping -n 30 127.0.0.1 >> null
 find /c "Appium successfully registered with the" %logfile% >NUL && set "err=0" || set "err=1"
 if %err% == 0 goto started
 @echo node not_started
 ping -n 30 127.0.0.1 >> null
 find /c "Grid registration error: Cannot find proxy with ID" %logfile% >NUL && set "err=0" || set "err=1"
 if %err% == 1 goto check
 @echo node proxy error
 @echo restart node
 for /f "tokens=5" %%a in ('netstat -aon ^| find ":%nodeport%" ^| find "LISTENING"') do taskkill /f /t /pid %%a
 for /f "tokens=5" %%a in ('netstat -aon ^| find ":%chromeport%" ^| find "LISTENING"') do taskkill /f /t /pid %%a
 @echo restart node
 ping -n 10 127.0.0.1 >> null
 start cmd /c appium --chromedriver-executable chromedriver.exe -p %nodeport% --chromedriver-port %chromeport% --nodeconfig %configfile% ^>^> %logfile%
 goto check

 :started
 @echo node started
 @set ERRORLEVEL=0