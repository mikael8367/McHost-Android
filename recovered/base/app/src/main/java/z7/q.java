package z7;

import com.google.android.gms.internal.ads.bp1;
import com.google.android.gms.internal.ads.fb;
import com.google.android.gms.internal.ads.hb;
import com.google.android.gms.internal.ads.my;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends hb {
    public final my I;
    public final a8.j J;

    public q(String str, my myVar) {
        super(0, str, new oj.a(myVar, 23));
        this.I = myVar;
        a8.j jVar = new a8.j();
        this.J = jVar;
        if (a8.j.c()) {
            jVar.e("onNetworkRequest", new we.m(str, "GET", null, null));
        }
    }

    @Override // com.google.android.gms.internal.ads.hb
    public final com.google.android.gms.common.api.internal.z h(fb fbVar) {
        return new com.google.android.gms.common.api.internal.z(fbVar, bp1.i(fbVar));
    }

    @Override // com.google.android.gms.internal.ads.hb
    public final void i(Object obj) {
        fb fbVar = (fb) obj;
        Map map = fbVar.f7951c;
        int i4 = fbVar.f7949a;
        a8.j jVar = this.J;
        jVar.getClass();
        if (a8.j.c()) {
            jVar.e("onNetworkResponse", new a8.g(i4, map, 0));
            if (i4 < 200 || i4 >= 300) {
                jVar.e("onNetworkRequestError", new a8.h(null, 0));
            }
        }
        byte[] bArr = fbVar.f7950b;
        if (a8.j.c() && bArr != null) {
            jVar.e("onNetworkResponseBody", new q5.j(bArr, 2));
        }
        this.I.b(fbVar);
    }
}
