package com.google.android.gms.internal.ads;

import android.content.Context;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zw implements bx {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final List f15795l = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jr1 f15796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f15797b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f15800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ax f15802g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f15798c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f15799d = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f15803h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f15804i = new HashSet();
    public boolean j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f15805k = false;

    public zw(Context context, a8.a aVar, ax axVar, String str) {
        w8.z.i(axVar, "SafeBrowsing config is not present.");
        this.f15800e = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f15797b = new LinkedHashMap();
        this.f15802g = axVar;
        Iterator it = axVar.f6364e.iterator();
        while (it.hasNext()) {
            this.f15804i.add(((String) it.next()).toLowerCase(Locale.ENGLISH));
        }
        this.f15804i.remove("cookie".toLowerCase(Locale.ENGLISH));
        jr1 jr1VarC = ks1.C();
        jr1VarC.c();
        ((ks1) jr1VarC.f6964b).N(9);
        if (str != null) {
            jr1VarC.c();
            ((ks1) jr1VarC.f6964b).D(str);
            jr1VarC.c();
            ((ks1) jr1VarC.f6964b).E(str);
        }
        lr1 lr1VarZ = mr1.z();
        String str2 = this.f15802g.f6360a;
        if (str2 != null) {
            lr1VarZ.c();
            ((mr1) lr1VarZ.f6964b).A(str2);
        }
        mr1 mr1Var = (mr1) lr1VarZ.e();
        jr1VarC.c();
        ((ks1) jr1VarC.f6964b).F(mr1Var);
        es1 es1VarZ = fs1.z();
        boolean zD = d9.b.a(this.f15800e).d();
        es1VarZ.c();
        ((fs1) es1VarZ.f6964b).C(zD);
        String str3 = aVar.f274a;
        if (str3 != null) {
            es1VarZ.c();
            ((fs1) es1VarZ.f6964b).A(str3);
        }
        v8.f fVar = v8.f.f34210b;
        Context context2 = this.f15800e;
        fVar.getClass();
        long jA = v8.f.a(context2);
        if (jA > 0) {
            es1VarZ.c();
            ((fs1) es1VarZ.f6964b).B(jA);
        }
        fs1 fs1Var = (fs1) es1VarZ.e();
        jr1VarC.c();
        ((ks1) jr1VarC.f6964b).K(fs1Var);
        this.f15796a = jr1VarC;
    }

    public final void a(String str) {
        synchronized (this.f15803h) {
            try {
                if (str == null) {
                    jr1 jr1Var = this.f15796a;
                    jr1Var.c();
                    ((ks1) jr1Var.f6964b).I();
                } else {
                    jr1 jr1Var2 = this.f15796a;
                    jr1Var2.c();
                    ((ks1) jr1Var2.f6964b).H(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(String str, Map map, int i4) {
        int iA;
        synchronized (this.f15803h) {
            if (i4 == 3) {
                try {
                    this.f15805k = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            LinkedHashMap linkedHashMap = this.f15797b;
            if (linkedHashMap.containsKey(str)) {
                if (i4 == 3 && (iA = xm1.a(3)) != 0) {
                    cs1 cs1Var = (cs1) linkedHashMap.get(str);
                    cs1Var.c();
                    ((ds1) cs1Var.f6964b).G(iA);
                }
                return;
            }
            cs1 cs1VarB = ds1.B();
            int iA2 = xm1.a(i4);
            if (iA2 != 0) {
                cs1VarB.c();
                ((ds1) cs1VarB.f6964b).G(iA2);
            }
            int size = linkedHashMap.size();
            cs1VarB.c();
            ((ds1) cs1VarB.f6964b).C(size);
            cs1VarB.c();
            ((ds1) cs1VarB.f6964b).D(str);
            sr1 sr1VarZ = ur1.z();
            if (!this.f15804i.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = entry.getKey() != null ? (String) entry.getKey() : "";
                    String str3 = entry.getValue() != null ? (String) entry.getValue() : "";
                    if (this.f15804i.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        qr1 qr1VarZ = rr1.z();
                        oo1 oo1Var = str2.isEmpty() ? qo1.f12119b : new oo1(str2.getBytes(StandardCharsets.UTF_8));
                        qr1VarZ.c();
                        ((rr1) qr1VarZ.f6964b).A(oo1Var);
                        oo1 oo1Var2 = str3.isEmpty() ? qo1.f12119b : new oo1(str3.getBytes(StandardCharsets.UTF_8));
                        qr1VarZ.c();
                        ((rr1) qr1VarZ.f6964b).B(oo1Var2);
                        rr1 rr1Var = (rr1) qr1VarZ.e();
                        sr1VarZ.c();
                        ((ur1) sr1VarZ.f6964b).A(rr1Var);
                    }
                }
            }
            ur1 ur1Var = (ur1) sr1VarZ.e();
            cs1VarB.c();
            ((ds1) cs1VarB.f6964b).E(ur1Var);
            linkedHashMap.put(str, cs1VarB);
        }
    }
}
