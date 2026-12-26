package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11888c;

    public q3(int i4) {
        this.f11886a = 4;
        this.f11887b = 2;
        this.f11888c = i4;
    }

    public id.o a() {
        return new id.o(this.f11887b, this.f11888c);
    }

    public String toString() {
        switch (this.f11886a) {
            case 8:
                StringBuilder sb2 = new StringBuilder("<");
                sb2.append(this.f11887b);
                sb2.append(' ');
                return com.google.android.recaptcha.internal.a.n(sb2, this.f11888c, '>');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ q3(int i4, byte b10) {
        this.f11886a = i4;
    }

    public /* synthetic */ q3(int i4, int i10, int i11) {
        this.f11886a = i11;
        this.f11887b = i4;
        this.f11888c = i10;
    }

    public q3(oi oiVar, int i4, int i10) {
        this.f11886a = 3;
        this.f11887b = i4;
        this.f11888c = i10;
    }
}
