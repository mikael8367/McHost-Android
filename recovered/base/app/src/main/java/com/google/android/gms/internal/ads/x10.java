package com.google.android.gms.internal.ads;

import android.webkit.CookieManager;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x10 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f14383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f14384c;

    public /* synthetic */ x10(mt1 mt1Var, mt1 mt1Var2, int i4) {
        this.f14382a = i4;
        this.f14383b = mt1Var;
        this.f14384c = mt1Var2;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        jy jyVar;
        switch (this.f14382a) {
            case 0:
                return new w10((s10) this.f14383b.zzb(), (se0) this.f14384c.zzb());
            case 1:
                return new y10((ScheduledExecutorService) this.f14384c.zzb());
            case 2:
                return ((Boolean) v7.r.f34166e.f34169c.a(yl.R3)).booleanValue() ? new qf((of) this.f14384c.zzb()) : new qf((of) this.f14383b.zzb());
            case 3:
                ci ciVar = (ci) this.f14383b.zzb();
                es esVar = (es) this.f14384c.zzb();
                ul ulVar = yl.X6;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    jyVar = ky.f9965c;
                } else {
                    jyVar = ((Boolean) rVar.f34169c.a(yl.W6)).booleanValue() ? ky.f9963a : ky.f9968f;
                }
                nn1.c(jyVar);
                return new i40(ciVar.f6891c, esVar, jyVar);
            case 4:
                n40 n40Var = (n40) this.f14383b.zzb();
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                Set setSingleton = ((JSONObject) this.f14384c.zzb()) == null ? Collections.EMPTY_SET : Collections.singleton(new s90(n40Var, jyVar2));
                nn1.c(setSingleton);
                return setSingleton;
            case 5:
                n40 n40Var2 = (n40) this.f14383b.zzb();
                jy jyVar3 = ky.f9963a;
                nn1.c(jyVar3);
                Set setSingleton2 = ((JSONObject) this.f14384c.zzb()) == null ? Collections.EMPTY_SET : Collections.singleton(new s90(n40Var2, jyVar3));
                nn1.c(setSingleton2);
                return setSingleton2;
            case 6:
                n40 n40Var3 = (n40) this.f14383b.zzb();
                jy jyVar4 = ky.f9963a;
                nn1.c(jyVar4);
                Set setSingleton3 = ((JSONObject) this.f14384c.zzb()) == null ? Collections.EMPTY_SET : Collections.singleton(new s90(n40Var3, jyVar4));
                nn1.c(setSingleton3);
                return setSingleton3;
            case 7:
                n40 n40Var4 = (n40) this.f14383b.zzb();
                jy jyVar5 = ky.f9963a;
                nn1.c(jyVar5);
                Set setSingleton4 = ((JSONObject) this.f14384c.zzb()) == null ? Collections.EMPTY_SET : Collections.singleton(new s90(n40Var4, jyVar5));
                nn1.c(setSingleton4);
                return setSingleton4;
            case 8:
                return new ga0((i80) this.f14383b.zzb(), (p90) this.f14384c.zzb());
            case 9:
                return new ye0((xe0) this.f14384c.zzb(), (String) this.f14383b.zzb());
            case 10:
                return new bg0((sf0) this.f14383b.zzb(), (fe0) this.f14384c.zzb());
            case 11:
                es0 es0Var = (es0) this.f14383b.zzb();
                CookieManager cookieManagerQ = u7.k.C.f33312f.q();
                Objects.requireNonNull(es0Var);
                sf sfVar = new sf(cookieManagerQ, 4);
                ra1 ra1Var = es0Var.f7710a;
                na1 na1Var = es0.f7709d;
                List list = Collections.EMPTY_LIST;
                ListenableFuture listenableFutureI = ((jy) ra1Var).I(sfVar);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                fj fjVar = new fj(es0Var, cs0.WEBVIEW_COOKIE, null, na1Var, list, r41.R(listenableFutureI, 1L, TimeUnit.SECONDS, es0Var.f7711b));
                o30 o30Var = new o30(14);
                es0 es0Var2 = (es0) fjVar.f8026f;
                return new fj(es0Var2, fjVar.f8023c, (String) fjVar.f8021a, (ListenableFuture) fjVar.f8022b, (List) fjVar.f8024d, r41.Q((ListenableFuture) fjVar.f8025e, Exception.class, o30Var, es0Var2.f7710a)).q();
            case 12:
                jy jyVar6 = ky.f9963a;
                nn1.c(jyVar6);
                gn0 gn0Var = new gn0(jyVar6, 2);
                b9.a aVar = (b9.a) this.f14383b.zzb();
                nn1.c(jyVar6);
                return new fn0(gn0Var, ((Long) um.f13630f.o()).longValue(), aVar, jyVar6, (se0) this.f14384c.zzb());
            case 13:
                return new gq0((b9.a) this.f14383b.zzb(), (se0) this.f14384c.zzb());
            case 14:
                return new hu0((iu0) this.f14383b.zzb(), (cu0) this.f14384c.zzb());
            case 15:
                w3.g gVar = (w3.g) this.f14383b.zzb();
                ExecutorService executorService = ky.f9969g;
                nn1.c(executorService);
                return new py0(gVar, new fl0(executorService, 8), (de0) this.f14384c.zzb(), new ap0(13, (byte) 0));
            case 16:
                Executor executor = (Executor) this.f14383b.zzb();
                return new qz0(executor);
            default:
                return new a41((xy0) this.f14383b.zzb(), (a01) this.f14384c.zzb());
        }
    }
}
