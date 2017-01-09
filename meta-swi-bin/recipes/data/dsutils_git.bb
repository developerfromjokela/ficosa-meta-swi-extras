inherit proprietary-qcom

DESCRIPTION = "Qualcomm Data DSutils Module"
HOMEPAGE = "http://support.cdmatech.com"
LICENSE = "QUALCOMM-Proprietary"
LIC_FILES_CHKSUM = "file://QUALCOMM-Proprietary;md5=92b1d0ceea78229551577d4284669bb8"
PR = "r4"

DEPENDS = "diag glib-2.0"

SRC_URI = "file://dsutils-bin.tar.bz2"
S = "${WORKDIR}/dsutils-bin"

do_install_append() {
    cp -R --preserve=links ${S}/usr ${D}
}
