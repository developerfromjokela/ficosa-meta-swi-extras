inherit proprietary-qcom

DESCRIPTION = "Audio Caliberation Library"
LICENSE = "QUALCOMM-Proprietary"
PR = "r1"
LIC_FILES_CHKSUM = "file://QUALCOMM-Proprietary;md5=92b1d0ceea78229551577d4284669bb8"
DEPENDS = "glib-2.0 audioalsa acdbmapper acdbloader"

SRC_URI = "file://audcaltests-bin.tar.bz2"

S = "${WORKDIR}/audcaltests-bin"

do_install_append(){
    cp -R --preserve=links ${S}/usr ${D}
}

