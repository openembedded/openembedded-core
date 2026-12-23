SUMMARY = "Sato icon theme"
HOMEPAGE = "https://www.yoctoproject.org/"
BUGTRACKER = "http://bugzilla.yoctoproject.org/"

LICENSE = "CC-BY-SA-3.0"
LIC_FILES_CHKSUM = "file://COPYING;md5=56a830bbe6e4697fe6cbbae01bb7c2b2"
SECTION = "x11"

DEPENDS = "icon-naming-utils-native libxml-simple-perl-native"

SRC_URI = "git://git.yoctoproject.org/sato-icon-theme.git;protocol=https;branch=master"
SRCREV = "d23f04ecb0328f655bf195df8eb04c1b734d53a9"
UPSTREAM_CHECK_COMMITS = True

inherit autotools pkgconfig allarch gtk-icon-cache perlnative

# The configure script uses pkg-config to find native binaries to execute, so
# tell it to use our pkg-config-native wrapper.
export PKG_CONFIG = "pkg-config-native"

FILES:${PN} += "${datadir}/icons/Sato"

do_install:append() {
	# The scalable directory only contains SVG files, all other sizes are PNG
	for icondir in ${D}${datadir}/icons/Sato/*/; do
		case $icondir in
		*/scalable/) ext=svg ;;
		*) ext=png ;;
		esac
		ln -s preferences-system.$ext ${icondir}apps/preferences-desktop.$ext
		ln -s file-manager.$ext ${icondir}apps/system-file-manager.$ext
		ln -s ../apps/terminal.$ext ${icondir}places/computer.$ext
	done
}
