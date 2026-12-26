package t1;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.fatfrog.mchost.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import lf.p3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0.e0 f32616a = new l0.e0(l0.f32600b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0.i2 f32617b = new l0.i2(l0.f32601c);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l0.i2 f32618c = new l0.i2(l0.f32602d);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0.i2 f32619d = new l0.i2(l0.f32603e);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l0.i2 f32620e = new l0.i2(l0.f32604f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l0.i2 f32621f = new l0.i2(l0.C);

    public static final void a(s sVar, kg.e eVar, l0.o oVar, int i4) throws Throwable {
        boolean z2;
        boolean z8;
        oVar.X(1396852028);
        Context context = sVar.getContext();
        oVar.W(-492369756);
        Object objM = oVar.M();
        Object obj = l0.k.f26310a;
        if (objM == obj) {
            objM = l0.p.M(new Configuration(context.getResources().getConfiguration()), l0.o0.f26392e);
            oVar.i0(objM);
        }
        oVar.s(false);
        l0.t0 t0Var = (l0.t0) objM;
        oVar.W(-230243351);
        boolean zG = oVar.g(t0Var);
        Object objM2 = oVar.M();
        int i10 = 4;
        if (zG || objM2 == obj) {
            objM2 = new d0.n(t0Var, i10);
            oVar.i0(objM2);
        }
        oVar.s(false);
        sVar.setConfigurationChangeObserver((kg.c) objM2);
        oVar.W(-492369756);
        Object objM3 = oVar.M();
        if (objM3 == obj) {
            objM3 = new r0(context);
            oVar.i0(objM3);
        }
        oVar.s(false);
        r0 r0Var = (r0) objM3;
        m viewTreeOwners = sVar.getViewTreeOwners();
        if (viewTreeOwners == null) {
            throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
        }
        f5.h hVar = viewTreeOwners.f32607b;
        oVar.W(-492369756);
        Object objM4 = oVar.M();
        if (objM4 == obj) {
            Object parent = sVar.getParent();
            kotlin.jvm.internal.m.d(parent, "null cannot be cast to non-null type android.view.View");
            View view = (View) parent;
            Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
            LinkedHashMap linkedHashMap = null;
            String strValueOf = tag instanceof String ? (String) tag : null;
            if (strValueOf == null) {
                strValueOf = String.valueOf(view.getId());
            }
            String str = u0.j.class.getSimpleName() + ':' + strValueOf;
            f5.f savedStateRegistry = hVar.getSavedStateRegistry();
            Bundle bundleA = savedStateRegistry.a(str);
            if (bundleA != null) {
                linkedHashMap = new LinkedHashMap();
                for (String str2 : bundleA.keySet()) {
                    ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str2);
                    kotlin.jvm.internal.m.d(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                    linkedHashMap.put(str2, parcelableArrayList);
                }
            }
            o oVar2 = o.f32625d;
            l0.i2 i2Var = u0.l.f33224a;
            u0.k kVar = new u0.k(linkedHashMap, oVar2);
            try {
                savedStateRegistry.c(str, new androidx.lifecycle.p0(kVar, 4));
                z8 = true;
            } catch (IllegalArgumentException unused) {
                z8 = false;
            }
            Object f1Var = new f1(kVar, new g1(z8, savedStateRegistry, str));
            oVar.i0(f1Var);
            objM4 = f1Var;
            z2 = false;
        } else {
            z2 = false;
        }
        oVar.s(z2);
        f1 f1Var2 = (f1) objM4;
        l0.p.e(vf.r.f34459a, new b0.d(f1Var2, 28), oVar);
        Configuration configuration = (Configuration) t0Var.getValue();
        Object objC = t.f.c(-485908294, -492369756, oVar);
        if (objC == obj) {
            objC = new x1.c();
            oVar.i0(objC);
        }
        oVar.s(false);
        x1.c cVar = (x1.c) objC;
        oVar.W(-492369756);
        Object objM5 = oVar.M();
        Object obj2 = objM5;
        if (objM5 == obj) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            oVar.i0(configuration2);
            obj2 = configuration2;
        }
        oVar.s(false);
        Configuration configuration3 = (Configuration) obj2;
        oVar.W(-492369756);
        Object objM6 = oVar.M();
        if (objM6 == obj) {
            objM6 = new m0(configuration3, cVar);
            oVar.i0(objM6);
        }
        oVar.s(false);
        l0.p.e(cVar, new p3(21, context, (m0) objM6), oVar);
        oVar.s(false);
        l0.p.c(new l0.h1[]{f32616a.a((Configuration) t0Var.getValue()), f32617b.a(context), f32619d.a(viewTreeOwners.f32606a), f32620e.a(hVar), u0.l.f33224a.a(f1Var2), f32621f.a(sVar.getView()), f32618c.a(cVar)}, t0.f.b(oVar, 1471621628, new d0.m0(sVar, r0Var, eVar, 7)), oVar, 56);
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f0.a0(sVar, i4, 14, eVar);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final l0.i2 c() {
        return f32617b;
    }
}
