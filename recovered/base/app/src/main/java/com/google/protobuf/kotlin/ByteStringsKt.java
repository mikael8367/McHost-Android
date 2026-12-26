package com.google.protobuf.kotlin;

import com.google.protobuf.ByteString;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ByteStringsKt {
    public static final byte get(ByteString byteString, int i4) {
        m.f(byteString, "<this>");
        return byteString.byteAt(i4);
    }

    public static final boolean isNotEmpty(ByteString byteString) {
        m.f(byteString, "<this>");
        return !byteString.isEmpty();
    }

    public static final ByteString plus(ByteString byteString, ByteString other) {
        m.f(byteString, "<this>");
        m.f(other, "other");
        ByteString byteStringConcat = byteString.concat(other);
        m.e(byteStringConcat, "concat(other)");
        return byteStringConcat;
    }

    public static final ByteString toByteString(byte[] bArr) {
        m.f(bArr, "<this>");
        ByteString byteStringCopyFrom = ByteString.copyFrom(bArr);
        m.e(byteStringCopyFrom, "copyFrom(this)");
        return byteStringCopyFrom;
    }

    public static final ByteString toByteStringUtf8(String str) {
        m.f(str, "<this>");
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(str);
        m.e(byteStringCopyFromUtf8, "copyFromUtf8(this)");
        return byteStringCopyFromUtf8;
    }

    public static final ByteString toByteString(ByteBuffer byteBuffer) {
        m.f(byteBuffer, "<this>");
        ByteString byteStringCopyFrom = ByteString.copyFrom(byteBuffer);
        m.e(byteStringCopyFrom, "copyFrom(this)");
        return byteStringCopyFrom;
    }
}
