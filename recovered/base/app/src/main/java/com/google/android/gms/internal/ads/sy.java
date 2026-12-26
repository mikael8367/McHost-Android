package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sy implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vy f12994d;

    public /* synthetic */ sy(vy vyVar, int i4, int i10, int i11) {
        this.f12991a = i11;
        this.f12992b = i4;
        this.f12993c = i10;
        this.f12994d = vyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12991a) {
            case 0:
                yy yyVar = ((ty) this.f12994d).M;
                if (yyVar != null) {
                    yyVar.j(this.f12992b, this.f12993c);
                }
                break;
            default:
                yy yyVar2 = ((kz) this.f12994d).C;
                if (yyVar2 != null) {
                    yyVar2.j(this.f12992b, this.f12993c);
                }
                break;
        }
    }
}
