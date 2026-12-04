require libxcrypt.inc

inherit ptest

SRC_URI += "file://run-ptest"

do_compile_ptest() {
    oe_runmake check TESTS=
}

LIBXCRYPT_PTEST_SKIP = "test/alg-yescrypt"

do_install_ptest() {
    install -d ${D}${PTEST_PATH}/test
    for t in $(makefile-getvar ${B}/Makefile TESTS); do
        case " ${LIBXCRYPT_PTEST_SKIP} " in
        *" $t "*) continue ;;
        esac
        ${B}/libtool --mode=install install -m 0755 ${B}/$t ${D}${PTEST_PATH}/test/
    done
}

