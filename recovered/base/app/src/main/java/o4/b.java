package o4;

import ab.g;
import androidx.lifecycle.z0;
import g4.e0;
import q.v;
import r8.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class b extends z0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f28537c = new e0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f28538a = new v(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28539b = false;

    @Override // androidx.lifecycle.z0
    public final void onCleared() {
        v vVar = this.f28538a;
        int iG = vVar.g();
        for (int i4 = 0; i4 < iG; i4++) {
            a aVar = (a) vVar.h(i4);
            d dVar = aVar.f28534l;
            dVar.a();
            dVar.f31500c = true;
            g gVar = aVar.f28536n;
            if (gVar != null) {
                aVar.h(gVar);
            }
            a aVar2 = dVar.f31498a;
            if (aVar2 == null) {
                throw new IllegalStateException("No listener register");
            }
            if (aVar2 != aVar) {
                throw new IllegalArgumentException("Attempting to unregister the wrong listener");
            }
            dVar.f31498a = null;
            if (gVar != null) {
                boolean z2 = gVar.f347b;
            }
            dVar.f31501d = true;
            dVar.f31499b = false;
            dVar.f31500c = false;
            dVar.f31502e = false;
        }
        int i10 = vVar.f30123d;
        Object[] objArr = vVar.f30122c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        vVar.f30123d = 0;
        vVar.f30120a = false;
    }
}
