inherit proprietary-qcom

DESCRIPTION = "Coex Binary Apps"
LICENSE = "QUALCOMM-Proprietary"
LIC_FILES_CHKSUM = "file://QUALCOMM-Proprietary;md5=92b1d0ceea78229551577d4284669bb8"
PR = "r1"
RDEPENDS_${PN} = "qmi-framework"

S= "${WORKDIR}/cxm-apps-bin"

SRC_URI = "file://cxm-apps-bin.tar.bz2"

do_install_append() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/usr/bin/cxmapp ${D}${bindir}
}

