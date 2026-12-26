package t1;

import af.x2;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import cf.pc;
import com.unity3d.services.UnityAdsConstants;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 implements d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c1.d f32567a = new c1.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10.0f, 10.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class[] f32568b = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final x0.o A(x0.o oVar, String str) {
        return y1.l.a(oVar, false, new f6.w(str, 7));
    }

    public static void B(View view) {
        try {
            if (!g2.O) {
                g2.O = true;
                if (Build.VERSION.SDK_INT < 28) {
                    g2.M = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    g2.N = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    g2.M = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    g2.N = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = g2.M;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = g2.N;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = g2.N;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = g2.M;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            g2.P = true;
        }
    }

    public static final boolean f(y1.n nVar) {
        Object obj = nVar.h().f36422a.get(y1.q.f36448i);
        if (obj == null) {
            obj = null;
        }
        return obj == null;
    }

    public static final String m(int i4) {
        if (i4 == 0) {
            return "android.widget.Button";
        }
        if (i4 == 1) {
            return "android.widget.CheckBox";
        }
        if (i4 == 3) {
            return "android.widget.RadioButton";
        }
        if (i4 == 5) {
            return "android.widget.ImageView";
        }
        if (i4 == 6) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public static final boolean n(Object obj) {
        if (obj instanceof v0.o) {
            v0.o oVar = (v0.o) obj;
            if (oVar.c() == l0.o0.f26390c || oVar.c() == l0.o0.f26392e || oVar.c() == l0.o0.f26391d) {
                Object value = oVar.getValue();
                if (value == null) {
                    return true;
                }
                return n(value);
            }
        } else {
            if ((obj instanceof vf.a) && (obj instanceof Serializable)) {
                return false;
            }
            for (int i4 = 0; i4 < 7; i4++) {
                if (f32568b[i4].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final int o(float f10) {
        return ((int) (f10 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Math.ceil(f10) : Math.floor(f10))) * (-1);
    }

    public static final float p(float[] fArr, int i4, float[] fArr2, int i10) {
        int i11 = i4 * 4;
        return (fArr[i11 + 3] * fArr2[12 + i10]) + (fArr[i11 + 2] * fArr2[8 + i10]) + (fArr[i11 + 1] * fArr2[4 + i10]) + (fArr[i11] * fArr2[i10]);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cc A[EDGE_INSN: B:43:0x00cc->B:46:0x00e2 BREAK  A[LOOP:1: B:40:0x00c1->B:44:0x00cf]] */
    public static final void q(Region region, y1.n nVar, LinkedHashMap linkedHashMap, y1.n nVar2, Region region2) {
        c1.d dVar;
        androidx.compose.ui.node.a aVar;
        s1.m mVarI;
        int i4 = nVar.f36432g;
        androidx.compose.ui.node.a aVar2 = nVar2.f36428c;
        int i10 = nVar2.f36432g;
        boolean z2 = (aVar2.D() && aVar2.C()) ? false : true;
        if (!region.isEmpty() || i10 == i4) {
            if (!z2 || nVar2.f36430e) {
                s1.m mVar = nVar2.f36426a;
                y1.j jVar = nVar2.f36429d;
                if (jVar.f36423b && (mVarI = pc.i(aVar2)) != null) {
                    mVar = mVarI;
                }
                x0.n nVar3 = ((x0.n) mVar).f35301a;
                Object obj = jVar.f36422a.get(y1.i.f36399b);
                if (obj == null) {
                    obj = null;
                }
                boolean z8 = obj != null;
                if (!nVar3.f35301a.I) {
                    dVar = c1.d.f2941e;
                    break;
                }
                if (z8) {
                    s1.w0 w0VarZ = s1.f.z(nVar3, 8);
                    if (!w0VarZ.E0().I) {
                        dVar = c1.d.f2941e;
                        break;
                    }
                    q1.r rVarF = q1.v0.f(w0VarZ);
                    c1.b bVar = w0VarZ.R;
                    if (bVar == null) {
                        bVar = new c1.b();
                        bVar.f2932a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        bVar.f2933b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        bVar.f2934c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        bVar.f2935d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        w0VarZ.R = bVar;
                    }
                    long jU0 = w0VarZ.u0(w0VarZ.D0());
                    bVar.f2932a = -c1.f.d(jU0);
                    bVar.f2933b = -c1.f.b(jU0);
                    bVar.f2934c = c1.f.d(jU0) + w0VarZ.a0();
                    bVar.f2935d = c1.f.b(jU0) + w0VarZ.X();
                    while (true) {
                        if (w0VarZ == rVarF) {
                            dVar = new c1.d(bVar.f2932a, bVar.f2933b, bVar.f2934c, bVar.f2935d);
                            break;
                        }
                        w0VarZ.Q0(bVar, false, true);
                        if (bVar.b()) {
                            dVar = c1.d.f2941e;
                            break;
                        } else {
                            w0VarZ = w0VarZ.G;
                            kotlin.jvm.internal.m.c(w0VarZ);
                        }
                    }
                } else {
                    s1.w0 w0VarZ2 = s1.f.z(nVar3, 8);
                    dVar = q1.v0.f(w0VarZ2).y(w0VarZ2, true);
                }
                int iQ = x2.q(dVar.f2942a);
                int iQ2 = x2.q(dVar.f2943b);
                int iQ3 = x2.q(dVar.f2944c);
                int iQ4 = x2.q(dVar.f2945d);
                region2.set(iQ, iQ2, iQ3, iQ4);
                if (i10 == i4) {
                    i10 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (nVar2.f36430e) {
                        y1.n nVarI = nVar2.i();
                        c1.d dVarE = (nVarI == null || (aVar = nVarI.f36428c) == null || !aVar.D()) ? f32567a : nVarI.e();
                        linkedHashMap.put(Integer.valueOf(i10), new z1(nVar2, new Rect(x2.q(dVarE.f2942a), x2.q(dVarE.f2943b), x2.q(dVarE.f2944c), x2.q(dVarE.f2945d))));
                        return;
                    } else {
                        if (i10 == -1) {
                            linkedHashMap.put(Integer.valueOf(i10), new z1(nVar2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                linkedHashMap.put(Integer.valueOf(i10), new z1(nVar2, region2.getBounds()));
                List listG = nVar2.g(false, true);
                for (int size = listG.size() - 1; -1 < size; size--) {
                    q(region, nVar, linkedHashMap, (y1.n) listG.get(size), region2);
                }
                if (u(nVar2)) {
                    region.op(iQ, iQ2, iQ3, iQ4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final x0.o r(x0.o oVar, x0.o oVar2) {
        m1 m1Var = new m1();
        return oVar.j(m1Var).j(oVar2).j(m1Var.f32610c);
    }

    public static final boolean s(float[] fArr, float[] fArr2) {
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        float f18 = fArr[8];
        float f19 = fArr[9];
        float f20 = fArr[10];
        float f21 = fArr[11];
        float f22 = fArr[12];
        float f23 = fArr[13];
        float f24 = fArr[14];
        float f25 = fArr[15];
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f10 * f17) - (f13 * f14);
        float f29 = (f11 * f16) - (f12 * f15);
        float f30 = (f11 * f17) - (f13 * f15);
        float f31 = (f12 * f17) - (f13 * f16);
        float f32 = (f18 * f23) - (f19 * f22);
        float f33 = (f18 * f24) - (f20 * f22);
        float f34 = (f18 * f25) - (f21 * f22);
        float f35 = (f19 * f24) - (f20 * f23);
        float f36 = (f19 * f25) - (f21 * f23);
        float f37 = (f20 * f25) - (f21 * f24);
        float f38 = (f31 * f32) + (((f29 * f34) + ((f28 * f35) + ((f26 * f37) - (f27 * f36)))) - (f30 * f33));
        if (f38 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return false;
        }
        float f39 = 1.0f / f38;
        fArr2[0] = ((f17 * f35) + ((f15 * f37) - (f16 * f36))) * f39;
        fArr2[1] = (((f12 * f36) + ((-f11) * f37)) - (f13 * f35)) * f39;
        fArr2[2] = ((f25 * f29) + ((f23 * f31) - (f24 * f30))) * f39;
        fArr2[3] = (((f20 * f30) + ((-f19) * f31)) - (f21 * f29)) * f39;
        float f40 = -f14;
        fArr2[4] = (((f16 * f34) + (f40 * f37)) - (f17 * f33)) * f39;
        fArr2[5] = ((f13 * f33) + ((f37 * f10) - (f12 * f34))) * f39;
        float f41 = -f22;
        fArr2[6] = (((f24 * f28) + (f41 * f31)) - (f25 * f27)) * f39;
        fArr2[7] = ((f21 * f27) + ((f31 * f18) - (f20 * f28))) * f39;
        fArr2[8] = ((f17 * f32) + ((f14 * f36) - (f15 * f34))) * f39;
        fArr2[9] = (((f34 * f11) + ((-f10) * f36)) - (f13 * f32)) * f39;
        fArr2[10] = ((f25 * f26) + ((f22 * f30) - (f23 * f28))) * f39;
        fArr2[11] = (((f28 * f19) + ((-f18) * f30)) - (f21 * f26)) * f39;
        fArr2[12] = (((f15 * f33) + (f40 * f35)) - (f16 * f32)) * f39;
        fArr2[13] = ((f12 * f32) + ((f10 * f35) - (f11 * f33))) * f39;
        fArr2[14] = (((f23 * f27) + (f41 * f29)) - (f24 * f26)) * f39;
        fArr2[15] = ((f20 * f26) + ((f18 * f29) - (f19 * f27))) * f39;
        return true;
    }

    public static final boolean t(androidx.compose.ui.node.a aVar, androidx.compose.ui.node.a aVar2) {
        androidx.compose.ui.node.a aVarR = aVar2.r();
        if (aVarR == null) {
            return false;
        }
        return aVarR.equals(aVar) || t(aVar, aVarR);
    }

    public static final boolean u(y1.n nVar) {
        y1.j jVar = nVar.f36429d;
        if (jVar.f36423b) {
            return true;
        }
        Set setKeySet = jVar.f36422a.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            if (((y1.t) it.next()).f36469c) {
                return true;
            }
        }
        return false;
    }

    public static final boolean v(d1.g0 g0Var, float f10, float f11) {
        c1.d dVar = new c1.d(f10 - 0.005f, f11 - 0.005f, f10 + 0.005f, f11 + 0.005f);
        d1.i iVarH = d1.h0.h();
        iVarH.a(dVar);
        d1.i iVarH2 = d1.h0.h();
        iVarH2.d(g0Var, iVarH, 1);
        boolean zIsEmpty = iVarH2.f19316a.isEmpty();
        iVarH2.e();
        iVarH.e();
        return !zIsEmpty;
    }

    public static final boolean w(float f10, float f11, long j, float f12, float f13) {
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fB = c1.a.b(j);
        float fC = c1.a.c(j);
        return ((f15 * f15) / (fC * fC)) + ((f14 * f14) / (fB * fB)) <= 1.0f;
    }

    public static final void x(float[] fArr, float[] fArr2) {
        float fP = p(fArr2, 0, fArr, 0);
        float fP2 = p(fArr2, 0, fArr, 1);
        float fP3 = p(fArr2, 0, fArr, 2);
        float fP4 = p(fArr2, 0, fArr, 3);
        float fP5 = p(fArr2, 1, fArr, 0);
        float fP6 = p(fArr2, 1, fArr, 1);
        float fP7 = p(fArr2, 1, fArr, 2);
        float fP8 = p(fArr2, 1, fArr, 3);
        float fP9 = p(fArr2, 2, fArr, 0);
        float fP10 = p(fArr2, 2, fArr, 1);
        float fP11 = p(fArr2, 2, fArr, 2);
        float fP12 = p(fArr2, 2, fArr, 3);
        float fP13 = p(fArr2, 3, fArr, 0);
        float fP14 = p(fArr2, 3, fArr, 1);
        float fP15 = p(fArr2, 3, fArr, 2);
        float fP16 = p(fArr2, 3, fArr, 3);
        fArr[0] = fP;
        fArr[1] = fP2;
        fArr[2] = fP3;
        fArr[3] = fP4;
        fArr[4] = fP5;
        fArr[5] = fP6;
        fArr[6] = fP7;
        fArr[7] = fP8;
        fArr[8] = fP9;
        fArr[9] = fP10;
        fArr[10] = fP11;
        fArr[11] = fP12;
        fArr[12] = fP13;
        fArr[13] = fP14;
        fArr[14] = fP15;
        fArr[15] = fP16;
    }

    public static final p2.h y(t0 t0Var, int i4) {
        Object next;
        Iterator<T> it = t0Var.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((androidx.compose.ui.node.a) ((Map.Entry) next).getKey()).f1212b != i4);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (p2.h) entry.getValue();
        }
        return null;
    }

    public static final String z(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }
}
