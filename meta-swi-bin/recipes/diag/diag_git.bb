inherit proprietary-qcom

DESCRIPTION = "Library and routing applications for diagnostic traffic"
HOMEPAGE = "http://support.cdmatech.com"
LICENSE = "QUALCOMM-Proprietary"
LIC_FILES_CHKSUM = "file://QUALCOMM-Proprietary;md5=92b1d0ceea78229551577d4284669bb8"
DEPENDS = "glib-2.0 system-core"

PR = "r6"

SRC_URI = "file://diag-bin.tar.bz2"

S = "${WORKDIR}/diag-bin"

do_install_append() {
    cp -R --preserve=links ${S}/usr ${D}
}

