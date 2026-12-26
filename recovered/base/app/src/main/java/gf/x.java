package gf;

import cf.bd;
import cf.cd;
import cf.od;
import cf.zc;
import com.fatfrog.mchost.R;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f22832b;

    public /* synthetic */ x(z zVar, int i4) {
        this.f22831a = i4;
        this.f22832b = zVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        String message;
        switch (this.f22831a) {
            case 0:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    Set setW = wf.l.W(new bd[]{bd.f3306b, bd.f3307c, bd.f3308d});
                    z zVar = this.f22832b;
                    cd cdVar = (cd) zVar.D.getValue();
                    if (wf.m.e0(setW, cdVar != null ? cdVar.f3410a : null)) {
                        boolean z2 = th2 instanceof CancellationException;
                        xg.h1 h1Var = zVar.D;
                        bd bdVar = z2 ? bd.C : bd.f3310f;
                        if (z2) {
                            message = zc.DOWNLOAD_CANCELLED.a();
                        } else {
                            zVar.f22869e.getClass();
                            message = od.f(th2).getMessage();
                        }
                        cd cdVar2 = new cd(bdVar, 0L, null, message, 6);
                        h1Var.getClass();
                        h1Var.k(null, cdVar2);
                    }
                }
                return vf.r.f34459a;
            case 1:
                String str = (String) obj;
                xg.h1 h1Var2 = this.f22832b.D;
                cd cdVar3 = new cd(bd.f3308d, 0L, null, str, 6);
                h1Var2.getClass();
                h1Var2.k(null, cdVar3);
                break;
            default:
                xg.h1 h1Var3 = this.f22832b.D;
                cd cdVar4 = new cd(bd.f3308d, 0L, null, qf.c.b(new Object[]{(String) obj}, R.string.t_2a91dfd80a, "Plugins: %1$s"), 6);
                h1Var3.getClass();
                h1Var3.k(null, cdVar4);
                break;
        }
        return vf.r.f34459a;
    }
}
