package mj;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f28238d = new a("\n\u0085\u2028\u2029");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f28239e = new a("\u0000\r\n\u0085\u2028\u2029");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f28240f = new a(" \u0000\r\n\u0085\u2028\u2029");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f28241g = new a("\t \u0000\r\n\u0085\u2028\u2029");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f28242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f28243i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f28245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28246c;

    static {
        new a("\u0000 \t");
        f28242h = new a("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_-;/?:@&=+$,_.!~*'()[]%");
        f28243i = new a("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_");
    }

    public a(String str) {
        boolean[] zArr = new boolean[128];
        this.f28245b = zArr;
        this.f28246c = false;
        Arrays.fill(zArr, false);
        StringBuilder sb2 = new StringBuilder();
        for (int i4 = 0; i4 < str.length(); i4++) {
            int iCodePointAt = str.codePointAt(i4);
            if (iCodePointAt < 128) {
                this.f28245b[iCodePointAt] = true;
            } else {
                sb2.appendCodePoint(iCodePointAt);
            }
        }
        if (sb2.length() > 0) {
            this.f28246c = true;
            this.f28244a = sb2.toString();
        }
    }

    public final boolean a(int i4) {
        if (i4 < 128) {
            return this.f28245b[i4];
        }
        return this.f28246c && this.f28244a.indexOf(i4) != -1;
    }

    public final boolean b(int i4) {
        return !a(i4);
    }
}
