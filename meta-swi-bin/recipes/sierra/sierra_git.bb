inherit proprietary-qcom

DESCRIPTION = "Sierra Wireless Library"
HOMEPAGE = "http://www.sierrawireless.com"
LICENSE = "SierraWireless-Proprietary"
LIC_FILES_CHKSUM = "file://../LICENSE;md5=dbdf22205bb8b7f613788e897d3e869e"

PN = "sierra"
PR = "r0"

DEPENDS = "configdb audcal acdbloader acdbmapper"
DEPENDS += "qmi-framework"
DEPENDS += "data"
DEPENDS += "alsa-intf"
DEPENDS += "loc-api"

SRC_URI = " \
            file://sierra-bin.tar.bz2 \
            file://LICENSE \
            "

S = "${WORKDIR}/sierra-bin"

USERRW_MOUNTPOINT = "/mnt/userrw"
PERSIST_MOUNTPOINT = "/mnt/persist"
# Flash mountpoint is for the large flash partition
FLASH_MOUNTPOINT = "/mnt/flash"
# SMACK mountpoint
SMACK_MOUNTPOINT = "/mnt/smack"
# Extra flash mount point for misc flash use (e.g. mounting user0 partition).
FLASH_MOUNTPOINT_LEGATO = "/mnt/legato"
# Required by some
DATA_DIR = "/data"

# old Legato installs in opt with libs in /usr/local
# preserved for now for compatibility - allows running old installed legato if necessary
OLD_LEGATO_MOUNTPOINT = "/opt"
OLD_LEGATO_LIBS = "/usr/local"

# legato now installs in /legato
LEGATO_MOUNTPOINT = "/legato"

# Tell bitbake that we built another packages as well
# .. and assign files to these packages
PACKAGES =+ "${PN}-webserver"
FILES_${PN}-webserver = "${bindir}/SierraWebApp \
                         ${bindir}/../web \
                         "


# Install all additional files/dirs
do_install_append() {
    # create USERRW mount point
    install -m 0755 -d ${D}${USERRW_MOUNTPOINT}
    install -m 0755 -d ${D}${PERSIST_MOUNTPOINT}
    install -m 0755 -d ${D}${FLASH_MOUNTPOINT}
    install -m 0755 -d ${D}${SMACK_MOUNTPOINT}
    install -m 0755 -d ${D}${FLASH_MOUNTPOINT_LEGATO}
    install -m 0755 -d ${D}${DATA_DIR}
    install -m 0755 -d ${D}${LEGATO_MOUNTPOINT}
    install -m 0755 -d ${D}${OLD_LEGATO_MOUNTPOINT}
    install -m 0755 -d ${D}${OLD_LEGATO_LIBS}
    cp -R --preserve=links ${S}/usr ${D}
    cp -R --preserve=links ${S}/data ${D}
}

# Add files/dirs that need to be put into sierra package
FILES_${PN} += " \
               ${USERRW_MOUNTPOINT} \
               ${PERSIST_MOUNTPOINT} \
               ${FLASH_MOUNTPOINT} \
               ${SMACK_MOUNTPOINT} \
               ${FLASH_MOUNTPOINT_LEGATO} \
               ${DATA_DIR}/* \
               ${LEGATO_MOUNTPOINT} \
               ${OLD_LEGATO_MOUNTPOINT} \
               ${OLD_LEGATO_LIBS} \
               "
