SUMMARY = "A collection of tools for internationalizing Python applications"
DESCRIPTION = "\
Babel is a Python library that provides an integrated collection of \
utilities that assist with internationalizing and localizing Python \
applications, in particular web-based applications. It includes the \
Unicode CLDR locale data."
HOMEPAGE = "https://babel.pocoo.org/"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=a2b86daab39fdb8ce59d97e9fecc90ee"

SRC_URI[sha256sum] = "fddd2cbbbac7c299af3c2880be23609c331bd94f0912baca6cb0abfe054dfc27"

SRC_URI += "file://0001-Fix-required-hatchling-version-1490.patch"

inherit pypi python_hatchling

CVE_PRODUCT = "pocoo:babel"

S = "${UNPACKDIR}/babel-${PV}"

RDEPENDS:${PN} += "\
    python3-codecs \
    python3-difflib \
    python3-netserver \
    python3-numbers \
    python3-pickle \
    python3-shell \
    python3-threading \
    python3-zoneinfo \
"

BBCLASSEXTEND = "native nativesdk"
