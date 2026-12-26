package z7;

import android.content.Context;
import v7.n1;
import v7.z1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f37010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f37011b;

    public h(j jVar, Context context) {
        this.f37010a = context;
        this.f37011b = jVar;
    }

    @Override // v7.o1
    public final void b1(z1 z1Var) {
        if (z1Var == null) {
            return;
        }
        this.f37011b.i(this.f37010a, z1Var.f34186b, true, true);
    }
}
