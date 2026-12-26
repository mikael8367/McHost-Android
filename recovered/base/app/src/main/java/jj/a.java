package jj;

import bb.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25120e;

    public a(String str, int i4, int i10, String str2) {
        super(str2, 1);
        this.f25118c = str;
        this.f25119d = i10;
        this.f25120e = i4;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i4 = this.f25119d;
        StringBuilder sbO = com.google.android.recaptcha.internal.a.o("unacceptable code point '", new String(Character.toChars(i4)), "' (0x");
        sbO.append(Integer.toHexString(i4).toUpperCase());
        sbO.append(") ");
        sbO.append(getMessage());
        sbO.append("\nin \"");
        sbO.append(this.f25118c);
        sbO.append("\", position ");
        sbO.append(this.f25120e);
        return sbO.toString();
    }
}
