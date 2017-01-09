inherit proprietary-qcom

DESCRIPTION = "USB Mobile Broadband Interface Model (MBIM) Command Processor"
HOMEPAGE = "http://support.cdmatech.com"
LICENSE = "QUALCOMM-Proprietary"
LIC_FILES_CHKSUM = "file://QUALCOMM-Proprietary;md5=92b1d0ceea78229551577d4284669bb8"

DEPENDS = "diag qmi qmi-framework"

# SWISTART 
DEPENDS += "sierra"
# SWISTOP

# Package Revision (update whenever recipe is changed)
PR = "r0"

SRC_URI = "file://mbim-bin.tar.bz2"

S = "${WORKDIR}/mbim-bin"

INITSCRIPT_NAME = "mbim"
INITSCRIPT_PARAMS = "start 96 S . stop 4 S ."

inherit update-rc.d

do_install_append() {
  cp -R --preserve=links ${S}/usr ${D}
  cp -R --preserve=links ${S}/etc ${D}
}

