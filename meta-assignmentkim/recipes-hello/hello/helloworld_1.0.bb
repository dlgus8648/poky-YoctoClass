DESCRIPTION="It is My simple hello world"
LICENSE="CLOSED"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI = "file://helloworld/helloworld.c"
S = "${WORKDIR}/helloworld"

do_compile(){
    ${CC} helloworld.c ${LDFLAGS} -o helloworld
}
do_install() {
    install -d ${D}${bindir}
    install -m 0755 helloworld ${D}${bindir}
}
