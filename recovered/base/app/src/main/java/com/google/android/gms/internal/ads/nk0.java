package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nk0 implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final es0 f10915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m70 f10916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vt0 f10917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wt0 f10918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f10919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f10920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s50 f10921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final jk0 f10922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final aj0 f10923i;
    public final Context j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final qs0 f10924k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ib f10925l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final qe0 f10926m;

    public nk0(Context context, es0 es0Var, jk0 jk0Var, m70 m70Var, vt0 vt0Var, wt0 wt0Var, s50 s50Var, jy jyVar, ScheduledExecutorService scheduledExecutorService, aj0 aj0Var, qs0 qs0Var, ib ibVar, qe0 qe0Var) {
        this.j = context;
        this.f10915a = es0Var;
        this.f10922h = jk0Var;
        this.f10916b = m70Var;
        this.f10917c = vt0Var;
        this.f10918d = wt0Var;
        this.f10921g = s50Var;
        this.f10919e = jyVar;
        this.f10920f = scheduledExecutorService;
        this.f10923i = aj0Var;
        this.f10924k = qs0Var;
        this.f10925l = ibVar;
        this.f10926m = qe0Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    public static String a(nq0 nq0Var) {
        ul ulVar = yl.O6;
        v7.r rVar = v7.r.f34166e;
        String strM = "No fill.";
        String str = true != ((Boolean) rVar.f34169c.a(ulVar)).booleanValue() ? "No ad config." : "No fill.";
        jq0 jq0Var = (jq0) nq0Var.f10971b.f8822c;
        int i4 = jq0Var.f9471f;
        if (i4 == 0) {
            strM = str;
        } else if (i4 < 200 || i4 >= 300) {
            strM = (i4 < 300 || i4 >= 400) ? s.f0.m(i4, "Received error HTTP response code: ", new StringBuilder(String.valueOf(i4).length() + 35)) : "No location header to follow redirect or too many redirects.";
        } else {
            if (((Boolean) rVar.f34169c.a(yl.N6)).booleanValue()) {
                strM = str;
            }
        }
        ob1 ob1Var = jq0Var.j;
        return ob1Var != null ? ob1Var.f11289b : strM;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) {
        ListenableFuture listenableFutureQ;
        int i4;
        Bundle bundle;
        nk0 nk0Var = this;
        nq0 nq0Var = (nq0) obj;
        ul ulVar = yl.V2;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && (bundle = (Bundle) nq0Var.f10971b.f8824e) != null) {
            qe0 qe0Var = nk0Var.f10926m;
            synchronized (qe0Var) {
                qe0Var.f12035e.putAll(bundle);
            }
        }
        if (((Boolean) rVar.f34169c.a(yl.W2)).booleanValue()) {
            hc.u(u7.k.C.f33316k, nk0Var.f10926m, "rendering-start");
        }
        String strA = a(nq0Var);
        aj0 aj0Var = nk0Var.f10923i;
        hx hxVar = nq0Var.f10971b;
        jq0 jq0Var = (jq0) hxVar.f8822c;
        aj0Var.f6245d = jq0Var;
        if (((Boolean) rVar.f34169c.a(yl.P9)).booleanValue() && (i4 = jq0Var.f9471f) != 0 && (i4 < 200 || i4 >= 300)) {
            return r41.z(new mk0(3, strA));
        }
        String str = jq0Var.f9481q;
        if (!((Boolean) rVar.f34169c.a(yl.K4)).booleanValue() || TextUtils.isEmpty(str)) {
            for (hq0 hq0Var : (List) hxVar.f8821b) {
                aj0Var.b(hq0Var, aj0Var.f6242a.size());
                Iterator it = hq0Var.f8729a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        aj0Var.c(hq0Var, 0L, s80.M(1, null, null), false);
                        break;
                    }
                    vi0 vi0VarA = nk0Var.f10921g.a(hq0Var.f8731b, (String) it.next());
                    if (vi0VarA != null && vi0VarA.b(nq0Var, hq0Var)) {
                        break;
                    }
                }
            }
        } else {
            List list = (List) hxVar.f8821b;
            synchronized (aj0Var) {
                Map map = aj0Var.f6243b;
                if (map.containsKey(str)) {
                    v7.g3 g3Var = (v7.g3) map.get(str);
                    List list2 = aj0Var.f6242a;
                    int iIndexOf = list2.indexOf(g3Var);
                    try {
                        list2.remove(iIndexOf);
                    } catch (IndexOutOfBoundsException e10) {
                        u7.k.C.f33314h.d("AdapterResponseInfoCollector.replaceAdapterResponseInfoEntry", e10);
                    }
                    aj0Var.f6243b.remove(str);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        aj0Var.b((hq0) it2.next(), iIndexOf);
                        iIndexOf++;
                    }
                }
            }
        }
        m70 m70Var = nk0Var.f10916b;
        a40 a40Var = new a40(nq0Var, nk0Var.f10918d, nk0Var.f10917c);
        Executor executor = nk0Var.f10919e;
        m70Var.r1(a40Var, executor);
        if (jq0Var.f9482r > 1) {
            ib ibVar = nk0Var.f10925l;
            synchronized (ibVar) {
                try {
                    if (!((AtomicBoolean) ibVar.f8980i).getAndSet(true)) {
                        List list3 = (List) nq0Var.f10971b.f8821b;
                        if (list3.isEmpty()) {
                            ((za1) ibVar.f8979h).f(new mk0(3, a(nq0Var)));
                        } else {
                            ibVar.f8981k = nq0Var;
                            jk0 jk0Var = (jk0) ibVar.f8977f;
                            ibVar.j = new ck0(nq0Var, jk0Var, (za1) ibVar.f8979h);
                            jk0Var.a(list3);
                            for (hq0 hq0VarA = ((ck0) ibVar.j).a(); hq0VarA != null; hq0VarA = ((ck0) ibVar.j).a()) {
                                ibVar.d(hq0VarA);
                            }
                        }
                    }
                    listenableFutureQ = (za1) ibVar.f8979h;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            String strA2 = a(nq0Var);
            es0 es0Var = nk0Var.f10915a;
            cs0 cs0Var = cs0.RENDER_CONFIG_INIT;
            Objects.requireNonNull(es0Var);
            listenableFutureQ = new fj(es0Var, cs0Var, null, es0.f7709d, Collections.EMPTY_LIST, r41.z(new mk0(3, strA2))).q();
            jk0 jk0Var2 = nk0Var.f10922h;
            synchronized (jk0Var2) {
                jk0Var2.f9412a.getClass();
                jk0Var2.f9420i = SystemClock.elapsedRealtime();
            }
            int i10 = 0;
            for (hq0 hq0Var2 : (List) hxVar.f8821b) {
                for (String str2 : hq0Var2.f8729a) {
                    vi0 vi0VarA2 = nk0Var.f10921g.a(hq0Var2.f8731b, str2);
                    if (vi0VarA2 != null && vi0VarA2.b(nq0Var, hq0Var2)) {
                        fj fjVarA = es0Var.a(listenableFutureQ, cs0.RENDER_CONFIG_WATERFALL);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 15 + String.valueOf(str2).length());
                        sb2.append("render-config-");
                        sb2.append(i10);
                        sb2.append("-");
                        sb2.append(str2);
                        String string = sb2.toString();
                        ListenableFuture listenableFuture = (ListenableFuture) fjVarA.f8022b;
                        List list4 = (List) fjVarA.f8024d;
                        ListenableFuture listenableFuture2 = (ListenableFuture) fjVarA.f8025e;
                        es0 es0Var2 = (es0) fjVarA.f8026f;
                        Object obj2 = fjVarA.f8023c;
                        Objects.requireNonNull(es0Var2);
                        listenableFutureQ = new fj(es0Var2, obj2, string, listenableFuture, list4, r41.Q(listenableFuture2, Throwable.class, new zr(nk0Var, hq0Var2, nq0Var, vi0VarA2, 4), es0Var2.f7710a)).q();
                        break;
                    }
                    nk0Var = this;
                }
                i10++;
                nk0Var = this;
            }
            listenableFutureQ.a(new g40(jk0Var2, 20), executor);
        }
        return listenableFutureQ;
    }
}
