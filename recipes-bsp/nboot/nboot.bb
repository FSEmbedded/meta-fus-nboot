# Copyright (C) 2024 F&S Elektronik Systeme GmbH
# Released under the MIT license (see COPYING.MIT for the terms)

DESCRIPTION = "NBOOT bootloader for F&S boards and modules"

PROVIDES += "nboot"

LICENSE = "GPL-2.0-or-later"
LIC_FILES_CHKSUM = "file://Licenses/README;md5=2ca5f2c35c8cc335f0a19756634782f1"

FIRMWARE_ELE_IMX = "firmware-ele-imx"
FIRMWARE_UPOWER = "firmware-upower"
IMX_BOOT_FIRMWARE = "imx-boot-firmware-files"

FUS_EXTRA_FIRMWARE:mx9-generic-bsp = " ${FIRMWARE_ELE_IMX} ${IMX_BOOT_FIRMWARE}"
FUS_EXTRA_FIRMWARE:mx8ulp-generic-bsp = " ${FIRMWARE_ELE_IMX} ${IMX_BOOT_FIRMWARE} ${FIRMWARE_UPOWER}"
FUS_EXTRA_FIRMWARE:mx8m-generic-bsp = " ${IMX_BOOT_FIRMWARE}"

include nboot.inc

# Use this to build from local source
#SRC_URI = "git://${DL_DIR}/u-boot-fus;branch=master;protocol=file"
SRC_URI = "git://github.com/FSEmbedded/u-boot-fus;branch=${SRCBRANCH};protocol=https"

SRCBRANCH = "master"

#NOTE: UPDATE PV with new releases
PV:fsimx93 = "2026.11"
SRCREV:fsimx93 = "dee2e32866fd1c60f3ff80166557e0a67dbdb653"

PV:fsimx91 = "2026.10"
SRCREV:fsimx91 = "658788554b7183783fac04d8bc49c2f3866dd256"

PV:fsimx8ulp = "2026.11"
SRCREV:fsimx8ulp = "36752d5d681fd2280e7dbb0323e63bd8c5d5c31b"

PV:fsimx8mp = "2026.07"
SRCREV:fsimx8mp = "49bd2eeef5f1038eaa155ac0109b6a1d63d15f6c"

PV:fsimx8mm = "2026.10"
SRCREV:fsimx8mm = "be558d0b5a98a3acf90f1f429c42d70d57a32cba"

PV:fsimx8mn = "2026.11"
SRCREV:fsimx8mn = "450485fb0075d7cb7cb2eac8cb8a7fbe453e8d05"

S = "${WORKDIR}/git"
B = "${WORKDIR}/build"

PACKAGE_ARCH = "${MACHINE_ARCH}"
COMPATIBLE_MACHINE = "(mx8|mx91|mx93)"

