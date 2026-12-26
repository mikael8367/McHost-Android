Official JNA5.14.0 Android ARM64 JNI (jni/arm64-v8a/libjnidispatch.so), modified as stated below, redistributed under Apache2.0; libffi notice included.
Source: https://github.com/java-native-access/jna/tree/5.14.0
AAR: https://repo.maven.apache.org/maven2/net/java/dev/jna/jna/5.14.0/jna-5.14.0.aar
AAR SHA256: 81a8b9afc65f9d6b205338c25908af8de0ff8411a00985104c9d83fffdfab380
Official native SHA256: 3730ce014f7a6807ae74af78c3b9f5a3cba1f5886316b3d3858493df923efe96
Shipped native SHA256 (libmchost-jna-5.14.0.so): e60927343ec3212ab222c5d4f343a0ad0c419917a041c5aaa87b704e68cafa1f
Modification (22. 11. 2026): the program header type of PT_GNU_RELRO was changed to PT_NULL (4 bytes, code and data untouched) by tools/strip-misaligned-relro.py, because that RELRO ended inside a 16 KB page shared with writable data, which Google Play flags as unsafe on 16 KB page devices.
Java SHA256: 34ed1e1f27fa896bca50dbc4e99cf3732967cec387a7a0d5e3486c09673fe8c6
Reproduction: tools/fetch-jna-5.14.0-android.py. No JNA Java/Dex classes added to Android main application.
Enable only for exact hash-verified declared modern NeoForge runtime pair. No generic glibc emulation.
Static ELF alignment65536; physical16KB hardware remains untested. Native runtime validation remains separate.
