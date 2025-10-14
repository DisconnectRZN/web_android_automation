chcp 65001
del /q *.log
adb start-server
start cmd /c java -jar .\src\test\java\invitro\ru\automation\grid\selenium-server-standalone.jar -role hub ^>^> grid.log ^2^>^&^1 ^&
start cmd /c %LOCALAPPDATA%\Android\Sdk\emulator\emulator -avd Demo80_3 -port 5556 -netfast -no-audio -no-snapshot-load ^>^> demo80_3.log
start cmd /c %LOCALAPPDATA%\Android\Sdk\emulator\emulator -avd Demo80 -port 5554 -netfast -no-audio -no-snapshot-load ^>^> demo80.log
ping -n 120 127.0.0.1 >> null
cmd /c start_appium_node .\src\test\java\invitro\ru\automation\grid\node_config\android\nodeconfig-android.json appium_node1 4771 8111>> node1_start.log
echo node1_started
cmd /c start_appium_node .\src\test\java\invitro\ru\automation\grid\node_config\android\nodeconfig-android1.json appium_node2 4723 8113>> node2_start.log
echo node2_started
ping -n 30 127.0.0.1 >> null
@set ERRORLEVEL=0