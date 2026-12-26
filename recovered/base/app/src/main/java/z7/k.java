package z7;

import android.content.Context;
import com.google.android.gms.internal.ads.bc1;
import com.google.android.gms.internal.ads.fb;
import com.google.android.gms.internal.ads.hb;
import com.google.android.gms.internal.ads.ib;
import com.google.android.gms.internal.ads.kb;
import com.google.android.gms.internal.ads.sb;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.zu;
import java.io.File;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends zu {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f37023e;

    public k(Context context, bc1 bc1Var) {
        super(bc1Var);
        this.f37023e = context;
    }

    public static ib B(Context context) {
        ib ibVar = new ib(new sb(new File(new File(context.getCacheDir(), "admob_volley").getPath())), new k(context, new bc1(19)));
        ibVar.a();
        return ibVar;
    }

    @Override // com.google.android.gms.internal.ads.zu, com.google.android.gms.internal.ads.cb
    public final fb f(hb hbVar) throws kb {
        int i4 = hbVar.f8601b;
        String str = hbVar.f8602c;
        if (i4 == 0) {
            if (Pattern.matches((String) v7.r.f34166e.f34169c.a(yl.G5), str)) {
                a8.f fVar = v7.p.f34156g.f34157a;
                v8.f fVar2 = v8.f.f34210b;
                Context context = this.f37023e;
                if (fVar2.d(context, 13400000) == 0) {
                    fb fbVarF = new v8.j(context, 2).f(hbVar);
                    if (fbVarF != null) {
                        z.k("Got gmscore asset response: ".concat(String.valueOf(str)));
                        return fbVarF;
                    }
                    z.k("Failed to get gmscore asset response: ".concat(String.valueOf(str)));
                }
            }
        }
        return super.f(hbVar);
    }
}
