package z7;

import android.content.Context;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.n8;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends ea.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.p f37034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xc.c f37036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, String str, String str2, xc.c cVar) {
        super(5);
        String strE = u7.k.C.f33309c.E(context, str);
        this.f37034b = new a8.p(context, strE);
        this.f37035c = str2;
        this.f37036d = cVar;
    }

    @Override // ea.l
    public final void v() {
        String str = this.f37035c;
        xc.c cVar = this.f37036d;
        if (cVar == null) {
            this.f37034b.a(str, null);
            return;
        }
        new n8((a8.l) cVar.f35910b, this.f37034b, ky.f9967e, null, null, 9).c(str);
    }
}
