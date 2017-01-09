inherit proprietary-qcom

DESCRIPTION = "QMI Framework Library"
LICENSE = "QUALCOMM-Proprietary"
LIC_FILES_CHKSUM = "file://QUALCOMM-Proprietary;md5=92b1d0ceea78229551577d4284669bb8"
PR = "r3"

SRC_URI = "file://qmi-framework-bin.tar.bz2"

DEPENDS = "qmi"

S = "${WORKDIR}/qmi-framework-bin"

do_install_append() {
    # Copy the /usr tree across for imaging
    cp -R --preserve=links ${S}/usr ${D}
    chmod 0755 ${D}/usr/lib/libqmi*
}

