SUMMARY = "Bootloader, ATF, and OP-TEE only image"
LICENSE = "MIT"

inherit image

IMAGE_FEATURES = ""
IMAGE_LINGUAS = ""
IMAGE_INSTALL = ""
IMAGE_FSTYPES = ""

do_image[depends] = ""
KERNEL_DEPLOY_DEPEND = ""
KERNELDEPMODDEPEND = ""

EXTRA_IMAGEDEPENDS:remove = "virtual/kernel"

CYCLONEDX_EXTRA_RUNTIME_RECIPES = " nboot "
CYCLONEDX_EXTRA_RUNTIME_RECIPES:append:mx8m-generic-bsp = " imx-atf optee-os imx-boot-firmware-files "
CYCLONEDX_EXTRA_RUNTIME_RECIPES:append:mx8ulp-generic-bsp = " realtimed firmware-upower firmware-ele-imx "
CYCLONEDX_EXTRA_RUNTIME_RECIPES:append:mx93-generic-bsp = " firmware-ele-imx imx-boot-firmware-files "

do_rootfs[depends] += "${@' '.join([pkg + ':do_populate_cyclonedx' for pkg in d.getVar('CYCLONEDX_EXTRA_RUNTIME_RECIPES').split()])}"
