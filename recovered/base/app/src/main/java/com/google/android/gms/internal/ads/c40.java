package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c40 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e40 f6782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6784d;

    public /* synthetic */ c40(e40 e40Var, int i4, int i10, int i11) {
        this.f6781a = i11;
        this.f6782b = e40Var;
        this.f6783c = i4;
        this.f6784d = i10;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f6781a) {
            case 0:
                e40 e40Var = this.f6782b;
                e40Var.f7552b.execute(new c40(e40Var, this.f6783c, this.f6784d, 1));
                break;
            default:
                this.f6782b.c(this.f6783c - 1, this.f6784d);
                break;
        }
    }
}
