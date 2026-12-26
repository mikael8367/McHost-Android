package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rn1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final rn1 f12467d = new rn1("", "", false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12470c;

    static {
        new rn1("\n", "  ", true);
    }

    public rn1(String str, String str2, boolean z2) {
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f12468a = str;
        this.f12469b = str2;
        this.f12470c = z2;
    }
}
