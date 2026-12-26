package y;

import bf.e3;
import com.google.android.gms.common.api.internal.j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f36282a = new j0(12, (byte) 0);

    public f(kg.c cVar) {
        cVar.invoke(this);
    }

    public static void a(f fVar, String str, kg.f fVar2, int i4) {
        int i10 = 1;
        if ((i4 & 1) != 0) {
            str = null;
        }
        fVar.f36282a.b(1, new k9.e(18, str != null ? new s.e(str, 1) : null, new p(i10, 3), new t0.a(-1010194746, new e3(fVar2, 4), true)));
    }

    public final void b(int i4, kg.c cVar, kg.c cVar2, t0.a aVar) {
        this.f36282a.b(i4, new k9.e(18, cVar, cVar2, aVar));
    }
}
