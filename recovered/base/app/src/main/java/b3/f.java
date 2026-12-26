package b3;

import com.google.android.gms.internal.ads.oa0;
import java.util.ArrayList;
import q.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements d3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1930b;

    public /* synthetic */ f(Object obj, int i4) {
        this.f1929a = i4;
        this.f1930b = obj;
    }

    @Override // d3.a
    public final void accept(Object obj) {
        switch (this.f1929a) {
            case 0:
                g gVar = (g) obj;
                if (gVar == null) {
                    gVar = new g(-3);
                }
                ((oa0) this.f1930b).u(gVar);
                return;
            default:
                g gVar2 = (g) obj;
                synchronized (h.f1935c) {
                    try {
                        u uVar = h.f1936d;
                        ArrayList arrayList = (ArrayList) uVar.get((String) this.f1930b);
                        if (arrayList == null) {
                            return;
                        }
                        uVar.remove((String) this.f1930b);
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ((d3.a) arrayList.get(i4)).accept(gVar2);
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }
}
