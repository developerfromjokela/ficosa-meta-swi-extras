#!/bin/sh
# Copyright 2012 Sierra Wireless
#
# Starts the swiapp in the background

# Set environment vaiables to tell swiapp where to get/put its data
export SWIAPP_USERDIR="/mnt/flash"
export SIERRA_ABORTDIR="/mnt/flash/swiabort"


# detect the power key path - on PMIC
export SIERRA_PWR_KEY="/dev/input/`basename /sys/bus/platform/devices/pm8xxx-pwrkey/input/inp*/even*`"

# The timeout value (5S) of app_init wakelock for all applicaiton ready when power on.
timeout_val=5000000000

if [ -f /etc/legato/.STOPSWI -o -f /etc/legato/STOPSWI ]
then
    echo "SWI app launch stopped by presence of STOPSWI file"
    exit 0
fi

case "$1" in
    start)
        echo app_init $timeout_val > /sys/power/wake_lock
        /usr/bin/swisync > /dev/null 2>&1 &
        /usr/bin/swiapp > /dev/null 2>&1 &
        /usr/sbin/restart_swi_apps &
        /usr/sbin/restartNMEA > /dev/null 2>&1 &
        ;;
    stop)
        killall -q -HUP restart_swi_apps
        killall -q -HUP swisync
        killall -q -HUP swiapp
        killall -q -HUP restartNMEA
        ;;
    *)
        exit 1
        ;;
esac

exit 0
