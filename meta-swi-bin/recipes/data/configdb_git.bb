inherit proprietary-qcom

DESCRIPTION = "Qualcomm Data Configdb Module"
HOMEPAGE = "http://support.cdmatech.com"
LICENSE = "QUALCOMM-Proprietary"
LIC_FILES_CHKSUM = "file://QUALCOMM-Proprietary;md5=92b1d0ceea78229551577d4284669bb8"
DEPENDS = "dsutils diag xmllib glib-2.0"
PR = "r4"

SRC_URI = "file://configdb-bin.tar.bz2"
S = "${WORKDIR}/configdb-bin"

do_install_append() {
    cp -R --preserve=links ${S}/usr ${D}
}
