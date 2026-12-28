SUMMARY = "Parses image files' header and return image size."
HOMEPAGE = "https://github.com/shibukawa/imagesize_py"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE.rst;md5=0c128f0f7e8a02e1b83884c0b5a41cda"

SRC_URI[sha256sum] = "04bb6059acb22cbc4bc4bd6f292bd8ade46cd9fa0aa26095eb94e21611d38196"

inherit pypi python_setuptools_build_meta

BBCLASSEXTEND = "native nativesdk"

RDEPENDS:${PN} = "python3-xml"
