SUMMARY = "Boom minimal image"
DESCRIPTION = "A lightweight image, with grub EFI and fastfetch."
LICENSE = "MIT"

IMAGE_INSTALL = "packagegroup-core-boot ${CORE_IMAGE_EXTRA_INSTALL}"

IMAGE_INSTALL:append = " coreutils util-linux man-db man-pages"
IMAGE_INSTALL:append = " packagegroup-core-buildessential gdb"
IMAGE_INSTALL:append = " lsb-release"
IMAGE_INSTALL:append = " libcurl zlib cmake fastfetch"
IMAGE_INSTALL:append = " kernel-devsrc"


INHERIT += "rm_work"

IMAGE_LINGUAS = " "
IMAGE_FEATURES:append = " serial-autologin-root"
LICENSE = "MIT"

inherit core-image

IMAGE_ROOTFS_SIZE ?= "8192"
IMAGE_ROOTFS_EXTRA_SPACE:append = "${@bb.utils.contains("DISTRO_FEATURES", "systemd", " + 4096", "", d)}"
