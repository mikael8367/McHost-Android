package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class z1 extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17009a;

    public static b2 a() {
        return new b2("Protocol message tag had invalid wire type.");
    }

    public static z1 b() {
        return new z1("Protocol message contained an invalid tag (zero).");
    }

    public static z1 c() {
        return new z1("Protocol message had invalid UTF-8.");
    }

    public static z1 d() {
        return new z1("CodedInputStream encountered a malformed varint.");
    }

    public static z1 e() {
        return new z1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static z1 f() {
        return new z1("Failed to parse the message.");
    }

    public static z1 g() {
        return new z1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
