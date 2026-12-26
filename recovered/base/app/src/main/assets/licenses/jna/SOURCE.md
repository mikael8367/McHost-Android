# JNA 5.19.1 — Android ARM64 JNI only
Official source: https://github.com/java-native-access/jna/tree/5.19.1
Official artifact: https://repo.maven.apache.org/maven2/net/java/dev/jna/jna/5.19.1/jna-5.19.1.aar
AAR SHA-256: b57125cb7d16253f0d65a80f7d3a4c3664effa711b8bdbb7f87fb572ce1624ed
jni/arm64-v8a/libjnidispatch.so SHA-256: abc26e994517bcaa3309acdb0a27373864086c7569c89d3087b8626fada9ef06
Renamed packaged binary: libmchost-jna-5.19.1.so (bytes unchanged).
Dual license; McHost redistributes under Apache-2.0. Included libffi notice applies.
No Android Java/Dex classes are included. Hosted Paper JNA retains its original Java code.
Only enabled when Paper libraries.list declares exact official JNA 5.19.1 Java SHA-256.
Does not provide glibc, Windows DLLs, libudev or arbitrary native dependencies.
NativeAccessAndroidTest proves libc getpid + native memory transfer on hosted Java17/21/25, SM-A556B Android36 ARM64 4KB pages. ELF LOAD alignment16KB is static validation; real16KB device untested.
