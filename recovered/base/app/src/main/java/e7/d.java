package e7;

import android.content.Context;
import bf.x0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements f7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20754b;

    public /* synthetic */ d(Object obj, int i4) {
        this.f20753a = i4;
        this.f20754b = obj;
    }

    @Override // uf.a
    public final Object get() {
        switch (this.f20753a) {
            case 0:
                return new x0(7, (Context) ((d) this.f20754b).f20754b, new kj.d(6), new kj.e(5));
            default:
                return this.f20754b;
        }
    }
}
