SUMMARY = "Custom image with vim, nano, htop"
DESCRIPTION = "My custom core-image-minimal-based image"
LICENSE = "MIT"

require recipes-core/images/core-image-minimal.bb
#require recipes-graphics/images/core-image-weston.bb

IMAGE_INSTALL += " \
    vim \
    nano \
    htop \
    helloworld \
"