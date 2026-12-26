package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a3 implements ka.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a3 f17034b = new a3(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a3 f17035c = new a3(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a3 f17036d = new a3(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a3 f17037e = new a3(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17038a;

    public /* synthetic */ a3(int i4) {
        this.f17038a = i4;
    }

    @Override // ka.d
    public final Object apply(Object obj) {
        switch (this.f17038a) {
            case 0:
                Context context = (Context) obj;
                String str = b3.f17064b;
                if (str == null) {
                    synchronized (b3.class) {
                        try {
                            str = b3.f17064b;
                            if (str == null) {
                                String strB = gb.b(context, "com.google.android.gms.measurement");
                                b3.f17064b = strB;
                                str = strB;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return str;
            case 1:
                m6 m6Var = ld.f17417i;
                return "";
            case 2:
                ub ubVar = (ub) obj;
                be beVarZ = ce.z();
                if (ubVar == null) {
                    return (ce) beVarZ.f();
                }
                for (wb wbVar : ubVar.x()) {
                    de deVarZ = ee.z();
                    String strT = wbVar.t();
                    deVarZ.c();
                    ((ee) deVarZ.f17106b).A(strT);
                    int iH = wbVar.H();
                    int i4 = iH - 1;
                    if (iH == 0) {
                        throw null;
                    }
                    if (i4 == 0) {
                        long jU = wbVar.u();
                        deVarZ.c();
                        ((ee) deVarZ.f17106b).B(jU);
                    } else if (i4 == 1) {
                        boolean zV = wbVar.v();
                        deVarZ.c();
                        ((ee) deVarZ.f17106b).C(zV);
                    } else if (i4 == 2) {
                        double dW = wbVar.w();
                        deVarZ.c();
                        ((ee) deVarZ.f17106b).D(dW);
                    } else if (i4 == 3) {
                        String strX = wbVar.x();
                        deVarZ.c();
                        ((ee) deVarZ.f17106b).E(strX);
                    } else {
                        if (i4 != 4) {
                            throw new IllegalStateException("No known flag type");
                        }
                        r0 r0VarY = wbVar.y();
                        deVarZ.c();
                        ((ee) deVarZ.f17106b).F(r0VarY);
                    }
                    ee eeVar = (ee) deVarZ.f();
                    beVarZ.c();
                    ((ce) beVarZ.f17106b).F(eeVar);
                }
                String strW = ubVar.w();
                beVarZ.c();
                ((ce) beVarZ.f17106b).D(strW);
                String strT2 = ubVar.t();
                beVarZ.c();
                ((ce) beVarZ.f17106b).B(strT2);
                long jY = ubVar.y();
                beVarZ.c();
                ((ce) beVarZ.f17106b).E(jY);
                if (ubVar.u()) {
                    r0 r0VarV = ubVar.v();
                    beVarZ.c();
                    ((ce) beVarZ.f17106b).C(r0VarV);
                }
                return (ce) beVarZ.f();
            default:
                xb xbVar = (xb) obj;
                if (xbVar.f17795a != 29514) {
                    throw xbVar;
                }
                oc ocVarW = pc.w();
                kc kcVarG = lc.G();
                long jCurrentTimeMillis = System.currentTimeMillis();
                kcVarG.c();
                ((lc) kcVarG.f17106b).I(jCurrentTimeMillis);
                ocVarW.c();
                ((pc) ocVarW.f17106b).x((lc) kcVarG.f());
                return (pc) ocVarW.f();
        }
    }
}
