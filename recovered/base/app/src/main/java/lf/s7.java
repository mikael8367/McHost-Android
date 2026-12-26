package lf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s7 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f27532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27533c;

    public /* synthetic */ s7(File file, l0.t0 t0Var, int i4) {
        this.f27531a = i4;
        this.f27532b = file;
        this.f27533c = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27531a) {
            case 0:
                this.f27533c.setValue(this.f27532b);
                break;
            case 1:
                this.f27533c.setValue(this.f27532b);
                break;
            default:
                this.f27533c.setValue(this.f27532b);
                break;
        }
        return vf.r.f34459a;
    }
}
