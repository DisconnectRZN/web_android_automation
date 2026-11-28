#!/bin/bash
echo "Shutdown emulators"
xcrun simctl shutdown all
sleep 60s
rm -R /private/var/tmp/*.logarchive
rm rf ./*.txt
pwd | pbcopy
node1=1
node2=1
node3=1
node4=1
echo "$node1 $node2 $node3 $node4"
while [ "$node1" = 1 ] || [ "$node2" = 1 ] || [ "$node3" = 1 ] || [ "$node4" = 1 ] ;
do
    echo "Kill processes and close terminals"
    kill $(lsof -ti:4444,4723,4771,4755,4731)
    sleep 30s
    osascript -e 'tell application "Terminal"' -e 'close (every window whose id ≠ 0)' -e 'end tell'
    sleep 30s
    echo "Start selenium grid server"
    pwd | pbcopy
    osascript -e 'tell app "Terminal" to do script "cd `pbpaste`  && java -jar ./src/test/java/invitro/ru/automation/grid/selenium-server-standalone.jar -role hub > grid.txt 2>&1"'
    sleep 30s
    echo "Start appium nodes"
    pwd | pbcopy
    osascript -e 'tell app "Terminal" to do script "cd `pbpaste` && appium -p 4723 --webdriveragent-port 8120 --nodeconfig ./src/test/java/invitro/ru/automation/grid/node_config/ios/nodeconfig-ios1.json >> node1_start.txt"'
    sleep 10s
    pwd | pbcopy
    osascript -e 'tell app "Terminal" to do script "cd `pbpaste` && appium -p 4771  --webdriveragent-port 8125 --nodeconfig ./src/test/java/invitro/ru/automation/grid/node_config/ios/nodeconfig-ios2.json >> node2_start.txt"'
    sleep 10s
    pwd | pbcopy
    osascript -e 'tell app "Terminal" to do script "cd `pbpaste` && appium -p 4755 --webdriveragent-port 8115 --nodeconfig ./src/test/java/invitro/ru/automation/grid/node_config/ios/nodeconfig-ios3.json >> node3_start.txt"'
   sleep 10s
    pwd | pbcopy
    osascript -e 'tell app "Terminal" to do script "cd `pbpaste` && appium -p 4731 --webdriveragent-port 8110 --nodeconfig ./src/test/java/invitro/ru/automation/grid/node_config/ios/nodeconfig-ios4.json >> node4_start.txt"'
    sleep 60s
    grep -iq "Appium successfully registered with the" node1_start.txt
    node1=$?
    grep -iq "Appium successfully registered with the" node2_start.txt
    node2=$?
    grep -iq "Appium successfully registered with the" node3_start.txt
    node3=$?
    grep -iq "Appium successfully registered with the" node4_start.txt
    node4=$?
    echo "$node1 $node2 $node3 $node4"
done
echo "All nodes registered at grid server"