package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jz implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f9574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9575d;

    public /* synthetic */ jz(Object obj, boolean z2, long j, int i4) {
        this.f9572a = i4;
        this.f9575d = obj;
        this.f9573b = z2;
        this.f9574c = j;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f9572a) {
            case 0:
                kz kzVar = (kz) this.f9575d;
                kzVar.f9982c.P0(this.f9573b, this.f9574c);
                break;
            default:
                ((u00) this.f9575d).P0(this.f9573b, this.f9574c);
                break;
        }
    }
}
