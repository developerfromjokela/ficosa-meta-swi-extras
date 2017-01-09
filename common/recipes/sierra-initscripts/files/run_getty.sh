#!/bin/sh
# Copyright 2014 Sierra Wireless
#
# start getty

source /etc/run.env

uart_get_srv

if [ ${UART1_SERVICE} = "CONSOLE" ]; then
  swi_log "UART1 (=${UART1_DEVICE}) reserved for CONSOLE"
  [ -e /sys/devices/platform/msm_serial_hs.0/console ] &&
    echo 1 >/sys/devices/platform/msm_serial_hs.0/console
  [ -e /sys/devices/platform/msm_serial_hsl.0/console ] &&
    echo 1 >/sys/devices/platform/msm_serial_hsl.0/console
  /sbin/getty ${UART1_DEVICE} 115200 vt100
elif [ ${UART2_SERVICE} = "CONSOLE" ]; then
  swi_log "UART2 (=${UART1_DEVICE}) reserved for CONSOLE"
  echo 1 >/sys/devices/platform/msm_serial_hsl.1/console
  /sbin/getty ${UART2_DEVICE} 115200 vt100
else
  swi_log "No UART mapped to CONSOLE"

  # This script is run from inittab and will be respawned 
  # by init if it exits. That is why blocking call is needed 
  # to prevent exit from happening
  while [ 1 ]; do
      sleep 2147483648
  done
fi

