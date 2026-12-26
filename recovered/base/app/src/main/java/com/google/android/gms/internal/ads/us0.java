package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class us0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f13669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13670d;

    public /* synthetic */ us0(int i4, Object obj, boolean z2, boolean z8) {
        this.f13667a = i4;
        this.f13670d = obj;
        this.f13668b = z2;
        this.f13669c = z8;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f13667a) {
            case 0:
                ((u50) ((ru0) this.f13670d).f12521d).y(this.f13668b, this.f13669c);
                break;
            default:
                ((h8.q) this.f13670d).d(this.f13668b, this.f13669c);
                break;
        }
    }
}
