
do_patch_qmi() {
    if ! [ -e "${S}/proprietary/qct" ]; then
        return
    fi

    if [ -e "${S}/proprietary/qct/update.sh" ]; then
        cd ${S}/proprietary/qct

        # Provide fallback for versions of Legato with platform-specific headers
        if grep QCT_PRODUCT update.sh; then
            ./update.sh "${WORKSPACE}/.." mdm9x15
            return
        fi

        for target in ${LEGATO_ROOTFS_TARGETS}; do
            ./update.sh "${WORKSPACE}/.." $target
        done
    fi
}

addtask patch_qmi after do_patch before do_build

do_install_qmi() {
    if ! [ -e "${S}/proprietary/qct" ]; then
        return
    fi

    cd ${S}/proprietary/qct

    mkdir -p ${DEPLOY_DIR}/distrib

    # Create tarball (all headers)
    tar jcvf ${DEPLOY_DIR}/distrib/legato-QMI-headers.tar.bz2 *

    # Diff
    git diff . > ${DEPLOY_DIR}/distrib/legato-QMI-headers.patch
}

addtask install_qmi after do_patch_qmi before do_build

