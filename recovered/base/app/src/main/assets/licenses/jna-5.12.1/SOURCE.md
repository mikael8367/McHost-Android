Official JNA5.12.1 AndroidARM64 JNI (jni/arm64-v8a/libjnidispatch.so), modified as stated below.
Source: https://github.com/java-native-access/jna/tree/5.12.1
AAR: https://repo.maven.apache.org/maven2/net/java/dev/jna/jna/5.12.1/jna-5.12.1.aar
AAR SHA256: 8b1fe7a9154c4227eded493810c749dd1579d25374d2f1135fc0f565124d553a
Official native SHA256: d0009f8c6f38845fcf832d454d4996302f1c182f621cb33d87d2c77ea7029347
Shipped native SHA256 (libmchost-jna-5.12.1.so): db11b92ac259f6b434520226aa4da61e95c057a836cd0656adc927769e004ce4
Modification (22. 11. 2026): the program header type of PT_GNU_RELRO was changed to PT_NULL (4 bytes, code and data untouched) by tools/strip-misaligned-relro.py, because that RELRO ended inside a 16 KB page shared with writable data, which Google Play flags as unsafe on 16 KB page devices.
Java JAR SHA256: 91a814ac4f40d60dee91d842e1a8ad874c62197984403d0e3c30d39e55cf53b3
Redistributed under Apache2.0; libffi notice included. Only exact validated Forge runtime Java/native pair may enable this library. No Android DEX Java classes shipped.
ELF LOAD p_align65536; physical16KB device remains untested. Native/libudev/glibc compatibility outside JNA is not supplied by this binary.
NativeAccessAndroidTest with exact5.12.1 pair passed libc getpid and native memory transfer on hosted Java17/21/25, physical SM-X710 Android36 ARM64 4096-byte pages (audit62 V15). This alone does not certify a modpack. That run used the official bytes, before the RELRO patch.
