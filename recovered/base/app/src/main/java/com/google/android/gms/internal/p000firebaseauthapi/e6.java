package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class e6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16392a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16394c;

    public /* synthetic */ e6() {
    }

    public abstract byte[] a();

    public abstract void b(byte[] bArr, int i4, int i10);

    public String toString() {
        switch (this.f16392a) {
            case 0:
                return String.format("%s(0x%04x)", this.f16394c, Integer.valueOf(this.f16393b));
            default:
                return super.toString();
        }
    }

    public e6(String str, int i4) {
        this.f16394c = str;
        this.f16393b = i4;
    }
}
