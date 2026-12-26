package r4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.lifecycle.g1;
import cf.j5;
import cf.th;
import d0.j1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import xg.h1;
import xg.r0;
import xg.s0;
import xg.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    public int A;
    public final ArrayList B;
    public final w0 C;
    public final r0 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f31273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f31274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f31275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Parcelable[] f31276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final wf.k f31278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h1 f31279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h1 f31280i;
    public final s0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f31281k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f31282l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f31283m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedHashMap f31284n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.lifecycle.v f31285o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p f31286p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f31287q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.lifecycle.o f31288r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f5.c f31289s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d.b0 f31290t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f31291u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final k0 f31292v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinkedHashMap f31293w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public kotlin.jvm.internal.n f31294x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public d0.g0 f31295y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final LinkedHashMap f31296z;

    public a0(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f31272a = context;
        for (Object obj : rg.l.E(b.f31298c, context)) {
            if (((Context) obj) instanceof Activity) {
                this.f31273b = (Activity) obj;
                this.f31278g = new wf.k();
                wf.t tVar = wf.t.f35060a;
                this.f31279h = xg.k.c(tVar);
                h1 h1VarC = xg.k.c(tVar);
                this.f31280i = h1VarC;
                this.j = new s0(h1VarC);
                this.f31281k = new LinkedHashMap();
                this.f31282l = new LinkedHashMap();
                this.f31283m = new LinkedHashMap();
                this.f31284n = new LinkedHashMap();
                this.f31287q = new CopyOnWriteArrayList();
                this.f31288r = androidx.lifecycle.o.f1479b;
                this.f31289s = new f5.c(this, 1);
                this.f31290t = new d.b0(this, 2);
                this.f31291u = true;
                k0 k0Var = new k0();
                this.f31292v = k0Var;
                this.f31293w = new LinkedHashMap();
                this.f31296z = new LinkedHashMap();
                k0Var.a(new z(k0Var));
                k0Var.a(new c(this.f31272a));
                this.B = new ArrayList();
                j5.z(new o(this, 0));
                wg.a aVar = wg.a.f35065a;
                w0 w0VarB = xg.k.b(1, 0, 2);
                this.C = w0VarB;
                this.D = new r0(w0VarB);
            }
        }
        obj = null;
        this.f31273b = (Activity) obj;
        this.f31278g = new wf.k();
        wf.t tVar2 = wf.t.f35060a;
        this.f31279h = xg.k.c(tVar2);
        h1 h1VarC2 = xg.k.c(tVar2);
        this.f31280i = h1VarC2;
        this.j = new s0(h1VarC2);
        this.f31281k = new LinkedHashMap();
        this.f31282l = new LinkedHashMap();
        this.f31283m = new LinkedHashMap();
        this.f31284n = new LinkedHashMap();
        this.f31287q = new CopyOnWriteArrayList();
        this.f31288r = androidx.lifecycle.o.f1479b;
        this.f31289s = new f5.c(this, 1);
        this.f31290t = new d.b0(this, 2);
        this.f31291u = true;
        k0 k0Var2 = new k0();
        this.f31292v = k0Var2;
        this.f31293w = new LinkedHashMap();
        this.f31296z = new LinkedHashMap();
        k0Var2.a(new z(k0Var2));
        k0Var2.a(new c(this.f31272a));
        this.B = new ArrayList();
        j5.z(new o(this, 0));
        wg.a aVar2 = wg.a.f35065a;
        w0 w0VarB2 = xg.k.b(1, 0, 2);
        this.C = w0VarB2;
        this.D = new r0(w0VarB2);
    }

    public static void k(a0 a0Var, String route, d0 d0Var, int i4) {
        Object obj = null;
        if ((i4 & 2) != 0) {
            d0Var = null;
        }
        a0Var.getClass();
        kotlin.jvm.internal.m.f(route, "route");
        int i10 = v.D;
        Uri uri = Uri.parse("android-app://androidx.navigation/".concat(route));
        kotlin.jvm.internal.m.b(uri);
        ze.f fVar = new ze.f(13, uri, obj, obj);
        x xVar = a0Var.f31274c;
        if (xVar == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + fVar + ". Navigation graph has not been set for NavController " + a0Var + '.').toString());
        }
        u uVarF = xVar.f(fVar);
        if (uVarF == null) {
            throw new IllegalArgumentException("Navigation destination that matches request " + fVar + " cannot be found in the navigation graph " + a0Var.f31274c);
        }
        v vVar = uVarF.f31383a;
        Bundle bundleD = vVar.d(uVarF.f31384b);
        if (bundleD == null) {
            bundleD = new Bundle();
        }
        Intent intent = new Intent();
        intent.setDataAndType(uri, null);
        intent.setAction(null);
        bundleD.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        a0Var.j(vVar, bundleD, d0Var);
    }

    public static /* synthetic */ void o(a0 a0Var, k kVar) {
        a0Var.n(kVar, false, new wf.k());
    }

    public final void a(v vVar, Bundle bundle, k kVar, List list) {
        Object objPrevious;
        Object objPrevious2;
        v vVar2 = kVar.f31339b;
        boolean z2 = vVar2 instanceof d;
        int i4 = 0;
        boolean z8 = true;
        wf.k kVar2 = this.f31278g;
        if (!z2) {
            while (!kVar2.isEmpty() && (((k) kVar2.last()).f31339b instanceof d) && m(((k) kVar2.last()).f31339b.f31393f, true, false)) {
            }
        }
        wf.k<k> kVar3 = new wf.k();
        boolean z10 = vVar instanceof x;
        Context context = this.f31272a;
        Object obj = null;
        if (z10) {
            v vVar3 = vVar2;
            do {
                kotlin.jvm.internal.m.c(vVar3);
                vVar3 = vVar3.f31389b;
                if (vVar3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!kotlin.jvm.internal.m.a(((k) objPrevious2).f31339b, vVar3));
                    k kVarK = (k) objPrevious2;
                    if (kVarK == null) {
                        kVarK = kj.e.k(context, vVar3, bundle, g(), this.f31286p);
                    }
                    kVar3.addFirst(kVarK);
                    if (!kVar2.isEmpty() && ((k) kVar2.last()).f31339b == vVar3) {
                        o(this, (k) kVar2.last());
                    }
                }
                if (vVar3 == null) {
                    break;
                }
            } while (vVar3 != vVar);
        }
        v vVar4 = kVar3.isEmpty() ? vVar2 : ((k) kVar3.first()).f31339b;
        while (vVar4 != null && d(vVar4.f31393f) != vVar4) {
            vVar4 = vVar4.f31389b;
            if (vVar4 != null) {
                Bundle bundle2 = (bundle == null || bundle.isEmpty() != z8) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!kotlin.jvm.internal.m.a(((k) objPrevious).f31339b, vVar4));
                k kVarK2 = (k) objPrevious;
                if (kVarK2 == null) {
                    kVarK2 = kj.e.k(context, vVar4, vVar4.d(bundle2), g(), this.f31286p);
                }
                kVar3.addFirst(kVarK2);
            }
            z8 = true;
        }
        if (!kVar3.isEmpty()) {
            vVar2 = ((k) kVar3.first()).f31339b;
        }
        while (!kVar2.isEmpty() && (((k) kVar2.last()).f31339b instanceof x)) {
            v vVar5 = ((k) kVar2.last()).f31339b;
            kotlin.jvm.internal.m.d(vVar5, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((x) vVar5).g(vVar2.f31393f, false) != null) {
                break;
            } else {
                o(this, (k) kVar2.last());
            }
        }
        k kVar4 = (k) (kVar2.isEmpty() ? null : kVar2.f35057b[kVar2.f35056a]);
        if (kVar4 == null) {
            kVar4 = (k) (kVar3.isEmpty() ? null : kVar3.f35057b[kVar3.f35056a]);
        }
        if (!kotlin.jvm.internal.m.a(kVar4 != null ? kVar4.f31339b : null, this.f31274c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                v vVar6 = ((k) objPrevious3).f31339b;
                x xVar = this.f31274c;
                kotlin.jvm.internal.m.c(xVar);
                if (kotlin.jvm.internal.m.a(vVar6, xVar)) {
                    obj = objPrevious3;
                    break;
                }
            }
            k kVarK3 = (k) obj;
            if (kVarK3 == null) {
                x xVar2 = this.f31274c;
                kotlin.jvm.internal.m.c(xVar2);
                x xVar3 = this.f31274c;
                kotlin.jvm.internal.m.c(xVar3);
                kVarK3 = kj.e.k(context, xVar2, xVar3.d(bundle), g(), this.f31286p);
            }
            kVar3.addFirst(kVarK3);
        }
        for (k kVar5 : kVar3) {
            Object obj2 = this.f31293w.get(this.f31292v.b(kVar5.f31339b.f31388a));
            if (obj2 == null) {
                throw new IllegalStateException(l.c.n(new StringBuilder("NavigatorBackStack for "), vVar.f31388a, " should already be created").toString());
            }
            ((m) obj2).a(kVar5);
        }
        kVar2.addAll(kVar3);
        kVar2.addLast(kVar);
        ArrayList arrayListB0 = wf.m.B0(kVar3, kVar);
        int size = arrayListB0.size();
        while (i4 < size) {
            Object obj3 = arrayListB0.get(i4);
            i4++;
            k kVar6 = (k) obj3;
            x xVar4 = kVar6.f31339b.f31389b;
            if (xVar4 != null) {
                h(kVar6, e(xVar4.f31393f));
            }
        }
    }

    public final boolean b() {
        wf.k kVar;
        while (true) {
            kVar = this.f31278g;
            if (kVar.isEmpty() || !(((k) kVar.last()).f31339b instanceof x)) {
                break;
            }
            o(this, (k) kVar.last());
        }
        k kVar2 = (k) kVar.h();
        ArrayList arrayList = this.B;
        if (kVar2 != null) {
            arrayList.add(kVar2);
        }
        this.A++;
        s();
        int i4 = this.A - 1;
        this.A = i4;
        if (i4 == 0) {
            ArrayList arrayListP0 = wf.m.P0(arrayList);
            arrayList.clear();
            int size = arrayListP0.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayListP0.get(i10);
                i10++;
                k kVar3 = (k) obj;
                Iterator it = this.f31287q.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    v vVar = kVar3.f31339b;
                    kVar3.a();
                    throw null;
                }
                this.C.e(kVar3);
            }
            ArrayList arrayListP1 = wf.m.P0(kVar);
            h1 h1Var = this.f31279h;
            h1Var.getClass();
            h1Var.k(null, arrayListP1);
            ArrayList arrayListP = p();
            h1 h1Var2 = this.f31280i;
            h1Var2.getClass();
            h1Var2.k(null, arrayListP);
        }
        return kVar2 != null;
    }

    public final boolean c(ArrayList arrayList, v vVar, boolean z2, boolean z8) {
        a0 a0Var;
        boolean z10;
        kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x();
        wf.k kVar = new wf.k();
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                a0Var = this;
                z10 = z8;
                break;
            }
            int i10 = i4 + 1;
            j0 j0Var = (j0) arrayList.get(i4);
            kotlin.jvm.internal.x xVar2 = new kotlin.jvm.internal.x();
            k kVar2 = (k) this.f31278g.last();
            a0Var = this;
            z10 = z8;
            a0Var.f31295y = new d0.g0(xVar2, xVar, a0Var, z10, kVar);
            j0Var.e(kVar2, z10);
            a0Var.f31295y = null;
            if (!xVar2.f26132a) {
                break;
            }
            z8 = z10;
            i4 = i10;
        }
        if (z10) {
            LinkedHashMap linkedHashMap = a0Var.f31283m;
            if (!z2) {
                rg.g gVar = new rg.g(new rg.b(rg.l.E(b.f31300e, vVar), new n(this, 0)));
                while (gVar.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((v) gVar.next()).f31393f);
                    l lVar = (l) (kVar.isEmpty() ? null : kVar.f35057b[kVar.f35056a]);
                    linkedHashMap.put(numValueOf, lVar != null ? lVar.f31346a : null);
                }
            }
            if (!kVar.isEmpty()) {
                l lVar2 = (l) kVar.first();
                int i11 = lVar2.f31347b;
                String str = lVar2.f31346a;
                rg.g gVar2 = new rg.g(new rg.b(rg.l.E(b.f31301f, d(i11)), new n(this, 1)));
                while (gVar2.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(((v) gVar2.next()).f31393f), str);
                }
                if (linkedHashMap.values().contains(str)) {
                    a0Var.f31284n.put(str, kVar);
                }
            }
        }
        t();
        return xVar.f26132a;
    }

    public final v d(int i4) {
        v vVar;
        x xVar;
        x xVar2 = this.f31274c;
        if (xVar2 == null) {
            return null;
        }
        if (xVar2.f31393f == i4) {
            return xVar2;
        }
        k kVar = (k) this.f31278g.h();
        if (kVar == null || (vVar = kVar.f31339b) == null) {
            vVar = this.f31274c;
            kotlin.jvm.internal.m.c(vVar);
        }
        if (vVar.f31393f == i4) {
            return vVar;
        }
        if (vVar instanceof x) {
            xVar = (x) vVar;
        } else {
            xVar = vVar.f31389b;
            kotlin.jvm.internal.m.c(xVar);
        }
        return xVar.g(i4, true);
    }

    public final k e(int i4) {
        Object objPrevious;
        wf.k kVar = this.f31278g;
        ListIterator<E> listIterator = kVar.listIterator(kVar.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((k) objPrevious).f31339b.f31393f != i4);
        k kVar2 = (k) objPrevious;
        if (kVar2 != null) {
            return kVar2;
        }
        StringBuilder sbD = x8.b.d("No destination with ID ", i4, " is on the NavController's back stack. The current destination is ");
        sbD.append(f());
        throw new IllegalArgumentException(sbD.toString().toString());
    }

    public final v f() {
        k kVar = (k) this.f31278g.h();
        if (kVar != null) {
            return kVar.f31339b;
        }
        return null;
    }

    public final androidx.lifecycle.o g() {
        return this.f31285o == null ? androidx.lifecycle.o.f1480c : this.f31288r;
    }

    public final void h(k kVar, k kVar2) {
        this.f31281k.put(kVar, kVar2);
        LinkedHashMap linkedHashMap = this.f31282l;
        if (linkedHashMap.get(kVar2) == null) {
            linkedHashMap.put(kVar2, new AtomicInteger(0));
        }
        Object obj = linkedHashMap.get(kVar2);
        kotlin.jvm.internal.m.c(obj);
        ((AtomicInteger) obj).incrementAndGet();
    }

    public final void i(String route, kg.c cVar) {
        kotlin.jvm.internal.m.f(route, "route");
        k(this, route, g.g(cVar), 4);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:137:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:138:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f7 A[LOOP:1: B:140:0x02f1->B:142:0x02f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x0115 A[EDGE_INSN: B:173:0x0115->B:62:0x0115 BREAK  A[LOOP:7: B:15:0x004d->B:60:0x010a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:60:0x010a A[LOOP:7: B:15:0x004d->B:60:0x010a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x017d  */
    /* JADX WARN: Code duplicated, block: B:83:0x017f  */
    public final void j(v vVar, Bundle bundle, d0 d0Var) {
        LinkedHashMap linkedHashMap;
        int i4;
        int i10;
        boolean zM;
        Bundle bundleD;
        kotlin.jvm.internal.x xVar;
        boolean z2;
        int i11;
        v vVar2;
        int iNextIndex;
        int iNextIndex2;
        Iterator it;
        Object objPrevious;
        boolean zC;
        ListIterator listIterator;
        Object objA;
        Object objA2;
        boolean z8;
        LinkedHashMap linkedHashMap2 = this.f31293w;
        Iterator it2 = linkedHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((m) it2.next()).f31353d = true;
        }
        kotlin.jvm.internal.x xVar2 = new kotlin.jvm.internal.x();
        wf.k kVar = this.f31278g;
        k0 k0Var = this.f31292v;
        if (d0Var != null) {
            boolean z10 = d0Var.f31313e;
            boolean z11 = d0Var.f31312d;
            String str = d0Var.f31316h;
            if (str != null) {
                if (kVar.isEmpty()) {
                    linkedHashMap = linkedHashMap2;
                } else {
                    ArrayList arrayList = new ArrayList();
                    ListIterator listIterator2 = kVar.listIterator(kVar.a());
                    while (true) {
                        if (!listIterator2.hasPrevious()) {
                            linkedHashMap = linkedHashMap2;
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator2.previous();
                        k kVar2 = (k) objPrevious;
                        v vVar3 = kVar2.f31339b;
                        Bundle bundleA = kVar2.a();
                        vVar3.getClass();
                        if (kotlin.jvm.internal.m.a(vVar3.C, str)) {
                            linkedHashMap = linkedHashMap2;
                            listIterator = listIterator2;
                        } else {
                            u uVarE = vVar3.e(str);
                            linkedHashMap = linkedHashMap2;
                            if (vVar3.equals(uVarE != null ? uVarE.f31383a : null)) {
                                Bundle bundle2 = uVarE.f31384b;
                                if (bundleA == null || bundle2 == null) {
                                    listIterator = listIterator2;
                                } else {
                                    Set<String> setKeySet = bundle2.keySet();
                                    listIterator = listIterator2;
                                    kotlin.jvm.internal.m.e(setKeySet, "matchingArgs.keySet()");
                                    Iterator it3 = setKeySet.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            String key = (String) it3.next();
                                            if (bundleA.containsKey(key)) {
                                                Iterator it4 = it3;
                                                f fVar = (f) uVarE.f31383a.f31392e.get(key);
                                                h0 h0Var = fVar != null ? fVar.f31324a : null;
                                                u uVar = uVarE;
                                                if (h0Var != null) {
                                                    kotlin.jvm.internal.m.e(key, "key");
                                                    objA = h0Var.a(bundle2, key);
                                                } else {
                                                    objA = null;
                                                }
                                                if (h0Var != null) {
                                                    kotlin.jvm.internal.m.e(key, "key");
                                                    objA2 = h0Var.a(bundleA, key);
                                                } else {
                                                    objA2 = null;
                                                }
                                                if (kotlin.jvm.internal.m.a(objA, objA2)) {
                                                    it3 = it4;
                                                    uVarE = uVar;
                                                    bundle2 = bundle2;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                listIterator = listIterator2;
                            }
                            z8 = false;
                            if (z11 || !z8) {
                                arrayList.add(k0Var.b(kVar2.f31339b.f31388a));
                            }
                            if (z8) {
                                break;
                            }
                            linkedHashMap2 = linkedHashMap;
                            listIterator2 = listIterator;
                        }
                        z8 = true;
                        if (z11) {
                            arrayList.add(k0Var.b(kVar2.f31339b.f31388a));
                        } else {
                            arrayList.add(k0Var.b(kVar2.f31339b.f31388a));
                        }
                        if (z8) {
                            break;
                            break;
                        } else {
                            linkedHashMap2 = linkedHashMap;
                            listIterator2 = listIterator;
                        }
                    }
                    k kVar3 = (k) objPrevious;
                    v vVar4 = kVar3 != null ? kVar3.f31339b : null;
                    if (vVar4 == null) {
                        Log.i("NavController", "Ignoring popBackStack to route " + str + " as it was not found on the current back stack");
                    } else {
                        zC = c(arrayList, vVar4, z11, z10);
                    }
                    zM = zC;
                    i10 = -1;
                }
                zC = false;
                zM = zC;
                i10 = -1;
            } else {
                linkedHashMap = linkedHashMap2;
                int i12 = d0Var.f31311c;
                i4 = -1;
                if (i12 != -1) {
                    zM = m(i12, z11, z10);
                    i10 = -1;
                }
            }
            bundleD = vVar.d(bundle);
            if (d0Var != null || !d0Var.f31310b) {
                if (d0Var == null && d0Var.f31309a) {
                    k kVar4 = (k) kVar.h();
                    if (vVar instanceof x) {
                        int i13 = x.I;
                        i11 = g.a((x) vVar).f31393f;
                    } else {
                        i11 = vVar.f31393f;
                    }
                    if (kVar4 == null || (vVar2 = kVar4.f31339b) == null || i11 != vVar2.f31393f) {
                        xVar = xVar2;
                        z2 = false;
                    } else {
                        wf.k<k> kVar5 = new wf.k();
                        ListIterator listIterator3 = kVar.listIterator(kVar.a());
                        while (true) {
                            if (listIterator3.hasPrevious()) {
                                if (((k) listIterator3.previous()).f31339b == vVar) {
                                    iNextIndex = listIterator3.nextIndex();
                                    break;
                                }
                            } else {
                                iNextIndex = i10;
                                break;
                            }
                        }
                        while (th.B(kVar) >= iNextIndex) {
                            k kVar6 = (k) kVar.removeLast();
                            r(kVar6);
                            k kVar7 = new k(kVar6.f31338a, kVar6.f31339b, kVar6.f31339b.d(bundle), kVar6.f31341d, kVar6.f31342e, kVar6.f31343f, kVar6.C);
                            kVar7.f31341d = kVar6.f31341d;
                            kVar7.b(kVar6.G);
                            kVar5.addFirst(kVar7);
                            xVar2 = xVar2;
                        }
                        xVar = xVar2;
                        for (k kVar8 : kVar5) {
                            x xVar3 = kVar8.f31339b.f31389b;
                            if (xVar3 != null) {
                                h(kVar8, e(xVar3.f31393f));
                            }
                            kVar.addLast(kVar8);
                        }
                        for (k kVar9 : kVar5) {
                            j0 j0VarB = k0Var.b(kVar9.f31339b.f31388a);
                            v vVar5 = kVar9.f31339b;
                            if (vVar5 == null) {
                                vVar5 = null;
                            }
                            if (vVar5 != null) {
                                g.g(b.E);
                                j0VarB.c(vVar5);
                                m mVarB = j0VarB.b();
                                ReentrantLock reentrantLock = mVarB.f31350a;
                                reentrantLock.lock();
                                try {
                                    ArrayList arrayListP0 = wf.m.P0((Collection) mVarB.f31354e.f36175a.getValue());
                                    ListIterator listIterator4 = arrayListP0.listIterator(arrayListP0.size());
                                    while (true) {
                                        if (listIterator4.hasPrevious()) {
                                            if (kotlin.jvm.internal.m.a(((k) listIterator4.previous()).f31343f, kVar9.f31343f)) {
                                                iNextIndex2 = listIterator4.nextIndex();
                                                break;
                                            }
                                        } else {
                                            iNextIndex2 = i10;
                                            break;
                                        }
                                    }
                                    arrayListP0.set(iNextIndex2, kVar9);
                                    h1 h1Var = mVarB.f31351b;
                                    h1Var.getClass();
                                    h1Var.k(null, arrayListP0);
                                    reentrantLock.unlock();
                                } catch (Throwable th2) {
                                    reentrantLock.unlock();
                                    throw th2;
                                }
                            }
                        }
                        z2 = true;
                    }
                } else {
                    xVar = xVar2;
                    z2 = false;
                }
                if (z2) {
                    xVar2 = xVar;
                } else {
                    k kVarK = kj.e.k(this.f31272a, vVar, bundleD, g(), this.f31286p);
                    j0 j0VarB2 = k0Var.b(vVar.f31388a);
                    List listE = th.E(kVarK);
                    xVar2 = xVar;
                    this.f31294x = new d0.x(xVar2, this, vVar, bundleD, 2);
                    j0VarB2.d(listE, d0Var);
                    this.f31294x = null;
                }
            } else if (this.f31283m.containsKey(Integer.valueOf(vVar.f31393f))) {
                xVar2.f26132a = q(vVar.f31393f, bundleD, d0Var);
                z2 = false;
            } else {
                if (d0Var == null) {
                    xVar = xVar2;
                    z2 = false;
                } else {
                    xVar = xVar2;
                    z2 = false;
                }
                if (z2) {
                    k kVarK2 = kj.e.k(this.f31272a, vVar, bundleD, g(), this.f31286p);
                    j0 j0VarB3 = k0Var.b(vVar.f31388a);
                    List listE2 = th.E(kVarK2);
                    xVar2 = xVar;
                    this.f31294x = new d0.x(xVar2, this, vVar, bundleD, 2);
                    j0VarB3.d(listE2, d0Var);
                    this.f31294x = null;
                } else {
                    xVar2 = xVar;
                }
            }
            t();
            it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                ((m) it.next()).f31353d = false;
            }
            if (zM && !xVar2.f26132a && !z2) {
                s();
                return;
            }
            b();
        }
        linkedHashMap = linkedHashMap2;
        i4 = -1;
        i10 = i4;
        zM = false;
        bundleD = vVar.d(bundle);
        if (d0Var != null) {
            if (d0Var == null) {
                xVar = xVar2;
                z2 = false;
            } else {
                xVar = xVar2;
                z2 = false;
            }
            if (z2) {
                k kVarK3 = kj.e.k(this.f31272a, vVar, bundleD, g(), this.f31286p);
                j0 j0VarB4 = k0Var.b(vVar.f31388a);
                List listE3 = th.E(kVarK3);
                xVar2 = xVar;
                this.f31294x = new d0.x(xVar2, this, vVar, bundleD, 2);
                j0VarB4.d(listE3, d0Var);
                this.f31294x = null;
            } else {
                xVar2 = xVar;
            }
        } else {
            if (d0Var == null) {
                xVar = xVar2;
                z2 = false;
            } else {
                xVar = xVar2;
                z2 = false;
            }
            if (z2) {
                k kVarK4 = kj.e.k(this.f31272a, vVar, bundleD, g(), this.f31286p);
                j0 j0VarB5 = k0Var.b(vVar.f31388a);
                List listE4 = th.E(kVarK4);
                xVar2 = xVar;
                this.f31294x = new d0.x(xVar2, this, vVar, bundleD, 2);
                j0VarB5.d(listE4, d0Var);
                this.f31294x = null;
            } else {
                xVar2 = xVar;
            }
        }
        t();
        it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((m) it.next()).f31353d = false;
        }
        if (zM) {
        }
        b();
    }

    public final void l() {
        if (this.f31278g.isEmpty()) {
            return;
        }
        v vVarF = f();
        kotlin.jvm.internal.m.c(vVarF);
        if (m(vVarF.f31393f, true, false)) {
            b();
        }
    }

    public final boolean m(int i4, boolean z2, boolean z8) {
        v vVar;
        wf.k kVar = this.f31278g;
        if (kVar.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = wf.m.C0(kVar).iterator();
        do {
            if (!it.hasNext()) {
                vVar = null;
                break;
            }
            vVar = ((k) it.next()).f31339b;
            j0 j0VarB = this.f31292v.b(vVar.f31388a);
            if (z2 || vVar.f31393f != i4) {
                arrayList.add(j0VarB);
            }
        } while (vVar.f31393f != i4);
        if (vVar != null) {
            return c(arrayList, vVar, z2, z8);
        }
        int i10 = v.D;
        Log.i("NavController", "Ignoring popBackStack to destination " + g.b(this.f31272a, i4) + " as it was not found on the current back stack");
        return false;
    }

    public final void n(k kVar, boolean z2, wf.k kVar2) {
        p pVar;
        s0 s0Var;
        Set set;
        wf.k kVar3 = this.f31278g;
        k kVar4 = (k) kVar3.last();
        if (!kotlin.jvm.internal.m.a(kVar4, kVar)) {
            throw new IllegalStateException(("Attempted to pop " + kVar.f31339b + ", which is not the top of the back stack (" + kVar4.f31339b + ')').toString());
        }
        kVar3.removeLast();
        m mVar = (m) this.f31293w.get(this.f31292v.b(kVar4.f31339b.f31388a));
        boolean z8 = true;
        if ((mVar == null || (s0Var = mVar.f31355f) == null || (set = (Set) s0Var.f36175a.getValue()) == null || !set.contains(kVar4)) && !this.f31282l.containsKey(kVar4)) {
            z8 = false;
        }
        androidx.lifecycle.o oVar = kVar4.D.f1519d;
        androidx.lifecycle.o oVar2 = androidx.lifecycle.o.f1480c;
        if (oVar.compareTo(oVar2) >= 0) {
            if (z2) {
                kVar4.b(oVar2);
                kVar2.addFirst(new l(kVar4));
            }
            if (z8) {
                kVar4.b(oVar2);
            } else {
                kVar4.b(androidx.lifecycle.o.f1478a);
                r(kVar4);
            }
        }
        if (z2 || z8 || (pVar = this.f31286p) == null) {
            return;
        }
        String backStackEntryId = kVar4.f31343f;
        kotlin.jvm.internal.m.f(backStackEntryId, "backStackEntryId");
        g1 g1Var = (g1) pVar.f31363a.remove(backStackEntryId);
        if (g1Var != null) {
            g1Var.a();
        }
    }

    public final ArrayList p() {
        androidx.lifecycle.o oVar;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f31293w.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            oVar = androidx.lifecycle.o.f1481d;
            if (!zHasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((m) it.next()).f31355f.f36175a.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                k kVar = (k) obj;
                if (!arrayList.contains(kVar) && kVar.G.compareTo(oVar) < 0) {
                    arrayList2.add(obj);
                }
            }
            wf.r.Y(arrayList2, arrayList);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f31278g) {
            k kVar2 = (k) obj2;
            if (!arrayList.contains(kVar2) && kVar2.G.compareTo(oVar) >= 0) {
                arrayList3.add(obj2);
            }
        }
        wf.r.Y(arrayList3, arrayList);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList.get(i4);
            i4++;
            if (!(((k) obj3).f31339b instanceof x)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean q(int i4, Bundle bundle, d0 d0Var) {
        v vVar;
        k kVar;
        v vVar2;
        x xVar;
        v vVarG;
        Integer numValueOf = Integer.valueOf(i4);
        LinkedHashMap linkedHashMap = this.f31283m;
        int i10 = 0;
        if (!linkedHashMap.containsKey(numValueOf)) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i4));
        Collection collectionValues = linkedHashMap.values();
        f6.w wVar = new f6.w(str, 6);
        kotlin.jvm.internal.m.f(collectionValues, "<this>");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((Boolean) wVar.invoke(it.next())).booleanValue()) {
                it.remove();
            }
        }
        wf.k<l> kVar2 = (wf.k) kotlin.jvm.internal.f0.b(this.f31284n).remove(str);
        ArrayList arrayList = new ArrayList();
        k kVar3 = (k) this.f31278g.h();
        if ((kVar3 == null || (vVar = kVar3.f31339b) == null) && (vVar = this.f31274c) == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        if (kVar2 != null) {
            for (l lVar : kVar2) {
                int i11 = lVar.f31347b;
                if (vVar.f31393f == i11) {
                    vVarG = vVar;
                } else {
                    if (vVar instanceof x) {
                        xVar = (x) vVar;
                    } else {
                        xVar = vVar.f31389b;
                        kotlin.jvm.internal.m.c(xVar);
                    }
                    vVarG = xVar.g(i11, true);
                }
                Context context = this.f31272a;
                if (vVarG == null) {
                    int i12 = v.D;
                    throw new IllegalStateException(("Restore State failed: destination " + g.b(context, lVar.f31347b) + " cannot be found from the current destination " + vVar).toString());
                }
                arrayList.add(lVar.a(context, vVarG, g(), this.f31286p));
                vVar = vVarG;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList.get(i13);
            i13++;
            if (!(((k) obj).f31339b instanceof x)) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        int i14 = 0;
        while (true) {
            String str2 = null;
            if (i14 >= size2) {
                break;
            }
            Object obj2 = arrayList3.get(i14);
            i14++;
            k kVar4 = (k) obj2;
            List list = (List) wf.m.u0(arrayList2);
            if (list != null && (kVar = (k) wf.m.t0(list)) != null && (vVar2 = kVar.f31339b) != null) {
                str2 = vVar2.f31388a;
            }
            if (kotlin.jvm.internal.m.a(str2, kVar4.f31339b.f31388a)) {
                list.add(kVar4);
            } else {
                arrayList2.add(th.G(kVar4));
            }
        }
        kotlin.jvm.internal.x xVar2 = new kotlin.jvm.internal.x();
        int size3 = arrayList2.size();
        while (i10 < size3) {
            Object obj3 = arrayList2.get(i10);
            i10++;
            List list2 = (List) obj3;
            j0 j0VarB = this.f31292v.b(((k) wf.m.k0(list2)).f31339b.f31388a);
            this.f31294x = new j1(xVar2, arrayList, new kotlin.jvm.internal.a0(), this, bundle, 3);
            j0VarB.d(list2, d0Var);
            this.f31294x = null;
        }
        return xVar2.f26132a;
    }

    public final void r(k child) {
        kotlin.jvm.internal.m.f(child, "child");
        k kVar = (k) this.f31281k.remove(child);
        if (kVar == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f31282l;
        AtomicInteger atomicInteger = (AtomicInteger) linkedHashMap.get(kVar);
        Integer numValueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            m mVar = (m) this.f31293w.get(this.f31292v.b(kVar.f31339b.f31388a));
            if (mVar != null) {
                mVar.b(kVar);
            }
            linkedHashMap.remove(kVar);
        }
    }

    public final void s() {
        AtomicInteger atomicInteger;
        s0 s0Var;
        Set set;
        ArrayList arrayListP0 = wf.m.P0(this.f31278g);
        if (arrayListP0.isEmpty()) {
            return;
        }
        v vVar = ((k) wf.m.t0(arrayListP0)).f31339b;
        ArrayList arrayList = new ArrayList();
        if (vVar instanceof d) {
            Iterator it = wf.m.C0(arrayListP0).iterator();
            while (it.hasNext()) {
                v vVar2 = ((k) it.next()).f31339b;
                arrayList.add(vVar2);
                if (!(vVar2 instanceof d) && !(vVar2 instanceof x)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (k kVar : wf.m.C0(arrayListP0)) {
            androidx.lifecycle.o oVar = kVar.G;
            v vVar3 = kVar.f31339b;
            androidx.lifecycle.o oVar2 = androidx.lifecycle.o.f1482e;
            androidx.lifecycle.o oVar3 = androidx.lifecycle.o.f1481d;
            if (vVar != null && vVar3.f31393f == vVar.f31393f) {
                if (oVar != oVar2) {
                    m mVar = (m) this.f31293w.get(this.f31292v.b(vVar3.f31388a));
                    if (kotlin.jvm.internal.m.a((mVar == null || (s0Var = mVar.f31355f) == null || (set = (Set) s0Var.f36175a.getValue()) == null) ? null : Boolean.valueOf(set.contains(kVar)), Boolean.TRUE) || ((atomicInteger = (AtomicInteger) this.f31282l.get(kVar)) != null && atomicInteger.get() == 0)) {
                        map.put(kVar, oVar3);
                    } else {
                        map.put(kVar, oVar2);
                    }
                }
                v vVar4 = (v) wf.m.m0(arrayList);
                if (vVar4 != null && vVar4.f31393f == vVar3.f31393f) {
                    wf.r.a0(arrayList);
                }
                vVar = vVar.f31389b;
            } else if (arrayList.isEmpty() || vVar3.f31393f != ((v) wf.m.k0(arrayList)).f31393f) {
                kVar.b(androidx.lifecycle.o.f1480c);
            } else {
                v vVar5 = (v) wf.r.a0(arrayList);
                if (oVar == oVar2) {
                    kVar.b(oVar3);
                } else if (oVar != oVar3) {
                    map.put(kVar, oVar3);
                }
                x xVar = vVar5.f31389b;
                if (xVar != null && !arrayList.contains(xVar)) {
                    arrayList.add(xVar);
                }
            }
        }
        int size = arrayListP0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListP0.get(i4);
            i4++;
            k kVar2 = (k) obj;
            androidx.lifecycle.o oVar4 = (androidx.lifecycle.o) map.get(kVar2);
            if (oVar4 != null) {
                kVar2.b(oVar4);
            } else {
                kVar2.c();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kg.a, kotlin.jvm.internal.k] */
    public final void t() {
        int i4;
        boolean z2 = false;
        if (this.f31291u) {
            wf.k kVar = this.f31278g;
            if (kVar == null || !kVar.isEmpty()) {
                Iterator it = kVar.iterator();
                i4 = 0;
                while (it.hasNext()) {
                    if (!(((k) it.next()).f31339b instanceof x) && (i4 = i4 + 1) < 0) {
                        th.M();
                        throw null;
                    }
                }
            } else {
                i4 = 0;
            }
            if (i4 > 1) {
                z2 = true;
            }
        }
        d.b0 b0Var = this.f31290t;
        b0Var.f18942a = z2;
        ?? r7 = b0Var.f18944c;
        if (r7 != 0) {
            r7.invoke();
        }
    }
}
