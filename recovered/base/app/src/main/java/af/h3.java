package af;

import android.app.Activity;
import android.os.SystemClock;
import android.util.Log;
import cf.j5;
import cf.n5;
import cf.xd;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.internal.ads.sw;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import qf.b5;
import qf.d5;
import qf.h5;
import qf.i5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h3 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f604f;

    public /* synthetic */ h3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4) {
        this.f599a = i4;
        this.f600b = obj;
        this.f601c = obj2;
        this.f602d = obj3;
        this.f603e = obj4;
        this.f604f = obj5;
    }

    @Override // kg.a
    public final Object invoke() {
        Object objI;
        ff.a aVar;
        int i4 = this.f599a;
        int i10 = 1;
        vf.r rVar = vf.r.f34459a;
        Object obj = this.f603e;
        Object obj2 = this.f602d;
        Object obj3 = this.f604f;
        Object obj4 = this.f600b;
        Object obj5 = this.f601c;
        switch (i4) {
            case 0:
                l0.t0 t0Var = (l0.t0) obj2;
                m3 m3Var = new m3((kg.c) obj4, null, 0);
                t0Var.setValue(Boolean.TRUE);
                ug.e0.D((zg.d) obj5, null, null, new k2(m3Var, (kg.a) obj3, (l0.t0) obj, t0Var, (ag.c) null), 3);
                return rVar;
            case 1:
                return HandleInvocationsFromAdViewer.invoke$lambda$0((HandleInvocationsFromAdViewer) obj4, (String) obj5, (String) obj2, (String) obj, (AdObject) obj3);
            case 2:
                ((l0.t0) obj2).setValue("email");
                String str = (String) ((l0.t0) obj).getValue();
                String str2 = (String) ((l0.t0) obj5).getValue();
                Boolean bool = (Boolean) ((l0.t0) obj3).getValue();
                bool.booleanValue();
                ((kg.f) obj4).invoke(str, str2, bool);
                return rVar;
            case 3:
                kg.c cVar = (kg.c) obj4;
                kg.c cVar2 = (kg.c) obj3;
                l0.t0 t0Var2 = (l0.t0) obj2;
                try {
                    objI = j5.F(wf.m.B0((List) obj5, (String) obj));
                    break;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (!(objI instanceof vf.h)) {
                    cVar.invoke((List) objI);
                    cVar2.invoke("");
                    t0Var2.setValue(null);
                }
                Throwable thB = vf.i.b(objI);
                if (thB != null) {
                    t0Var2.setValue(thB.getMessage());
                }
                return rVar;
            case 4:
                ((l0.t0) obj2).setValue(Boolean.valueOf(((Set) obj4).contains((String) obj5)));
                ((l0.t0) obj).setValue(null);
                ((l0.t0) obj3).setValue(xd.f5285c);
                return rVar;
            case 5:
                h5 h5Var = (h5) obj5;
                Activity activity = (Activity) obj2;
                kg.c cVar3 = (kg.c) obj4;
                String str3 = (String) obj;
                kg.c cVar4 = (kg.c) obj3;
                i5 i5Var = h5Var.f30685b;
                if (!i5Var.f30726e && h5Var.j == null) {
                    if (i5Var.f30724c && i5Var.f30725d && h5.j(activity)) {
                        i5 i5Var2 = h5Var.f30685b;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (!i5Var2.f30722a && jElapsedRealtime >= i5Var2.f30730i) {
                            i5Var2.f30729h = 0;
                        }
                        a8.g gVar = ff.f.f21752a;
                        ff.f.a(ff.b.f21739b, ff.d.f21748d, ff.a.f21732a);
                        h5Var.j = new d5(new WeakReference(activity), str3, cVar4, cVar3);
                        if (h5Var.c()) {
                            h5Var.h();
                        } else {
                            b5 b5Var = new b5(h5Var, 1);
                            h5Var.f30686c.postDelayed(b5Var, 20000L);
                            h5Var.f30692i = b5Var;
                            h5Var.d();
                        }
                    } else {
                        cVar3.invoke("Ads are not available right now. Check your privacy choices and try again.");
                    }
                }
                return rVar;
            case 6:
                h5 h5Var2 = (h5) obj5;
                kotlin.jvm.internal.x xVar = (kotlin.jvm.internal.x) obj;
                d5 d5Var = (d5) obj3;
                Log.d("MChostAds", "rewarded_dismissed id=" + ((String) obj4));
                i5 i5Var3 = h5Var2.f30685b;
                i5Var3.f30726e = false;
                ((sw) obj2).f12952c.f14653a = null;
                i5Var3.f30730i = SystemClock.elapsedRealtime() + 5000;
                if (!xVar.f26132a) {
                    h5Var2.f30686c.postDelayed(new pc.b(i10, xVar, d5Var), 700L);
                }
                h5Var2.d();
                return rVar;
            case 7:
                u8.m mVar = (u8.m) obj4;
                h5 h5Var3 = (h5) obj5;
                sw swVar = (sw) obj2;
                String str4 = (String) obj;
                d5 d5Var2 = (d5) obj3;
                a8.g gVar2 = ff.f.f21752a;
                ff.b bVar = ff.b.f21739b;
                ff.d dVar = ff.d.f21750f;
                String str5 = (String) mVar.f33376d;
                kotlin.jvm.internal.m.e(str5, "getDomain(...)");
                int i11 = mVar.f33374b;
                if (!str5.equals(MobileAds.ERROR_DOMAIN)) {
                    aVar = ff.a.f21737f;
                } else if (i11 == 0) {
                    aVar = ff.a.f21733b;
                } else if (i11 == 1) {
                    aVar = ff.a.D;
                } else if (i11 == 2) {
                    aVar = ff.a.E;
                } else if (i11 != 3) {
                    aVar = i11 != 4 ? ff.a.f21737f : ff.a.G;
                } else {
                    aVar = ff.a.F;
                }
                ff.f.a(bVar, dVar, aVar);
                h5Var3.f30685b.f30726e = false;
                swVar.f12952c.f14653a = null;
                Log.w("MChostAds", "rewarded_show_failed id=" + str4 + " code=" + i11);
                d5Var2.f30595d.invoke("The ad could not be shown. Please try again.");
                h5Var3.d();
                return rVar;
            default:
                ug.e0.D((zg.d) obj5, null, null, new v.c((ze.u) obj4, (ze.l) obj3, (l0.t0) obj2, null, 16), 3);
                ((l0.t0) obj).setValue(null);
                return rVar;
        }
    }

    public /* synthetic */ h3(List list, String str, kg.c cVar, kg.c cVar2, l0.t0 t0Var) {
        this.f599a = 3;
        this.f601c = list;
        this.f603e = str;
        this.f600b = cVar;
        this.f604f = cVar2;
        this.f602d = t0Var;
    }

    public /* synthetic */ h3(kg.c cVar, zg.d dVar, l0.t0 t0Var, kg.a aVar, l0.t0 t0Var2) {
        this.f599a = 0;
        this.f600b = cVar;
        this.f601c = dVar;
        this.f602d = t0Var;
        this.f604f = aVar;
        this.f603e = t0Var2;
    }

    public /* synthetic */ h3(kg.f fVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f599a = 2;
        this.f600b = fVar;
        this.f602d = t0Var;
        this.f603e = t0Var2;
        this.f601c = t0Var3;
        this.f604f = t0Var4;
    }

    public /* synthetic */ h3(l0.t0 t0Var, l0.t0 t0Var2, ze.l lVar, ze.u uVar, zg.d dVar) {
        this.f599a = 8;
        this.f601c = dVar;
        this.f600b = uVar;
        this.f604f = lVar;
        this.f602d = t0Var;
        this.f603e = t0Var2;
    }

    public /* synthetic */ h3(h5 h5Var, Activity activity, kg.c cVar, String str, kg.c cVar2) {
        this.f599a = 5;
        this.f601c = h5Var;
        this.f602d = activity;
        this.f600b = cVar;
        this.f603e = str;
        this.f604f = cVar2;
    }
}
