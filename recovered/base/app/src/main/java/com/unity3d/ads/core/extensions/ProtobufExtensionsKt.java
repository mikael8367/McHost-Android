package com.unity3d.ads.core.extensions;

import android.util.Base64;
import com.google.protobuf.ByteString;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import kotlin.jvm.internal.m;
import sg.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ProtobufExtensionsKt {
    private static final int URL_SAFE_AND_NO_WRAP = 10;

    public static final ByteString fromBase64(String str, boolean z2) {
        m.f(str, "<this>");
        ByteString byteStringCopyFrom = ByteString.copyFrom(Base64.decode(str, z2 ? 10 : 2));
        m.e(byteStringCopyFrom, "copyFrom(...)");
        return byteStringCopyFrom;
    }

    public static /* synthetic */ ByteString fromBase64$default(String str, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z2 = false;
        }
        return fromBase64(str, z2);
    }

    public static final String toBase64(ByteString byteString, boolean z2) {
        m.f(byteString, "<this>");
        String strEncodeToString = Base64.encodeToString(byteString.toByteArray(), z2 ? 10 : 2);
        m.e(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public static /* synthetic */ String toBase64$default(ByteString byteString, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z2 = false;
        }
        return toBase64(byteString, z2);
    }

    public static final ByteString toByteString(UUID uuid) {
        m.f(uuid, "<this>");
        ByteString byteStringCopyFrom = ByteString.copyFrom(ByteBuffer.wrap(new byte[16]).order(ByteOrder.BIG_ENDIAN).putLong(uuid.getMostSignificantBits()).putLong(uuid.getLeastSignificantBits()).array());
        m.e(byteStringCopyFrom, "copyFrom(...)");
        return byteStringCopyFrom;
    }

    public static final ByteString toISO8859ByteString(String str) {
        m.f(str, "<this>");
        byte[] bytes = str.getBytes(a.f32174c);
        m.e(bytes, "getBytes(...)");
        ByteString byteStringCopyFrom = ByteString.copyFrom(bytes);
        m.e(byteStringCopyFrom, "copyFrom(...)");
        return byteStringCopyFrom;
    }

    public static final String toISO8859String(ByteString byteString) {
        m.f(byteString, "<this>");
        String string = byteString.toString(a.f32174c);
        m.e(string, "toString(...)");
        return string;
    }

    public static final UUID toUUID(ByteString byteString) {
        m.f(byteString, "<this>");
        ByteBuffer byteBufferAsReadOnlyByteBuffer = byteString.asReadOnlyByteBuffer();
        m.e(byteBufferAsReadOnlyByteBuffer, "asReadOnlyByteBuffer(...)");
        if (byteBufferAsReadOnlyByteBuffer.remaining() == 36) {
            UUID uuidFromString = UUID.fromString(byteString.toStringUtf8());
            m.e(uuidFromString, "fromString(...)");
            return uuidFromString;
        }
        if (byteBufferAsReadOnlyByteBuffer.remaining() == 16) {
            return new UUID(byteBufferAsReadOnlyByteBuffer.getLong(), byteBufferAsReadOnlyByteBuffer.getLong());
        }
        throw new IllegalArgumentException("Expected 16 byte ByteString or UUID string");
    }
}
