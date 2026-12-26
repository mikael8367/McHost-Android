package m0;

import kotlin.jvm.internal.d0;
import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28069b;

    public z(int i4, int i10) {
        this.f28068a = i4;
        this.f28069b = i10;
    }

    public abstract void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar);

    public String b(int i4) {
        return "IntParameter(" + i4 + ')';
    }

    public String c(int i4) {
        return "ObjectParameter(" + i4 + ')';
    }

    public final String toString() {
        String strC = d0.a(getClass()).c();
        return strC == null ? "" : strC;
    }

    public /* synthetic */ z(int i4, int i10, int i11) {
        this((i11 & 1) != 0 ? 0 : i4, (i11 & 2) != 0 ? 0 : i10);
    }
}
