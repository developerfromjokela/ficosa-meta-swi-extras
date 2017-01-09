inherit proprietary-qcom

DESCRIPTION = "Qualcomm XML Library"
HOMEPAGE = "http://support.cdmatech.com"
LICENSE = "QUALCOMM-Proprietary"
LIC_FILES_CHKSUM = "file://QUALCOMM-Proprietary;md5=92b1d0ceea78229551577d4284669bb8"
DEPENDS = "diag glib-2.0"
PR = "r7"

SRC_URI = "file://xmllib-bin.tar.bz2"
S = "${WORKDIR}/xmllib-bin"

do_install_append() {
    cp -R --preserve=links ${S}/usr ${D}
}

