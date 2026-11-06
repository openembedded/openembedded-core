require sqlite3.inc

LICENSE = "PD"
LIC_FILES_CHKSUM = "file://sqlite3.h;endline=11;md5=786d3dc581eff03f4fd9e4a77ed00c66"

SRC_URI = "http://www.sqlite.org/2024/sqlite-autoconf-${SQLITE_PV}.tar.gz \
           file://CVE-2025-3277.patch \
           file://CVE-2025-29088.patch \
           file://CVE-2025-6965.patch \
           file://CVE-2025-7709.patch \
           file://CVE-2025-70873.patch \
           file://CVE-2026-11822_CVE-2026-11824.patch \
           file://CVE-2026-119373.patch \
           file://CVE-2026-119374.patch \
           file://CVE-2026-119379.patch \
           file://CVE-2026-119377-dependent_p1.patch \
           file://CVE-2026-119377-dependent_p2.patch \
           file://CVE-2026-119377_p1.patch \
           file://CVE-2026-119377_p2.patch \
           file://CVE-2026-119375.patch \
           file://CVE-2026-119372.patch \
           file://CVE-2026-119378.patch \
           file://CVE-2026-119376.patch \
           file://CVE-2026-119371-dependent.patch \
           file://CVE-2026-119371.patch \
           file://CVE-2026-119591.patch \
          "
SRC_URI[sha256sum] = "b2809ca53124c19c60f42bf627736eae011afdcc205bb48270a5ee9a38191531"

