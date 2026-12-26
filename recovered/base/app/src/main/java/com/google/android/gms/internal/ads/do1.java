package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class do1 implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f7355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7356b;

    @Override // java.lang.CharSequence
    public final char charAt(int i4) {
        return this.f7355a[i4];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f7355a.length;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i4, int i10) {
        return new String(this.f7355a, i4, i10 - i4);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        if (this.f7356b == null) {
            this.f7356b = new String(this.f7355a);
        }
        return this.f7356b;
    }
}
