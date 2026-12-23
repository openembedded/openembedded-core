SUMMARY = "Test recipe for fetching npm:// URLs without nodejs-native"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

INHIBIT_DEFAULT_DEPS = True
UPSTREAM_VERSION_UNKNOWN = True

SRC_URI = "npm://registry.npmjs.org;package=@savoirfairelinux/node-server-example;version=${PV};sha512sum=f2dd7d88cb9a129fbb97eb87a8b5103bab24f783420fd7587f8000a355a12bf783f1263230afc588123958b73e36bb241f63eaf08119aac5aa2a870bc4de9223"
