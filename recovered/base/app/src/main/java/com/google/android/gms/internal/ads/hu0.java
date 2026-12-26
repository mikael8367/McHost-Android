package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hu0 extends uh implements v7.s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final iu0 f8793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cu0 f8794b;

    public hu0(iu0 iu0Var, cu0 cu0Var) {
        super("com.google.android.gms.ads.internal.client.IAdPreloader");
        this.f8793a = iu0Var;
        this.f8794b = cu0Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) throws Throwable {
        int i10 = 0;
        v7.p0 n0Var = null;
        v2Var = null;
        v2Var = null;
        v7.v2 v2Var = null;
        v7.q0 q0Var = null;
        switch (i4) {
            case 1:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(v7.v2.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallback");
                    n0Var = iInterfaceQueryLocalInterface instanceof v7.p0 ? (v7.p0) iInterfaceQueryLocalInterface : new v7.n0(strongBinder, "com.google.android.gms.ads.internal.client.IAdPreloadCallback", 0);
                }
                vh.f(parcel);
                w2(arrayListCreateTypedArrayList, n0Var);
                parcel2.writeNoException();
                return true;
            case 2:
                String string = parcel.readString();
                vh.f(parcel);
                boolean zI4 = i4(string);
                parcel2.writeNoException();
                parcel2.writeInt(zI4 ? 1 : 0);
                return true;
            case 3:
                String string2 = parcel.readString();
                vh.f(parcel);
                jw jwVarJ4 = j4(string2);
                parcel2.writeNoException();
                vh.e(parcel2, jwVarJ4);
                return true;
            case 4:
                String string3 = parcel.readString();
                vh.f(parcel);
                boolean zK4 = k4(string3);
                parcel2.writeNoException();
                parcel2.writeInt(zK4 ? 1 : 0);
                return true;
            case 5:
                String string4 = parcel.readString();
                vh.f(parcel);
                zi ziVarL4 = l4(string4);
                parcel2.writeNoException();
                vh.e(parcel2, ziVarL4);
                return true;
            case 6:
                String string5 = parcel.readString();
                vh.f(parcel);
                boolean zM4 = m4(string5);
                parcel2.writeNoException();
                parcel2.writeInt(zM4 ? 1 : 0);
                return true;
            case 7:
                String string6 = parcel.readString();
                vh.f(parcel);
                v7.k0 k0VarN4 = n4(string6);
                parcel2.writeNoException();
                vh.e(parcel2, k0VarN4);
                return true;
            case 8:
                is.i4(parcel.readStrongBinder());
                vh.f(parcel);
                parcel2.writeNoException();
                return true;
            case 9:
                String string7 = parcel.readString();
                v7.v2 v2Var2 = (v7.v2) vh.b(parcel, v7.v2.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallbackV2");
                    q0Var = iInterfaceQueryLocalInterface2 instanceof v7.q0 ? (v7.q0) iInterfaceQueryLocalInterface2 : new v7.q0(strongBinder2, "com.google.android.gms.ads.internal.client.IAdPreloadCallbackV2", 0);
                }
                vh.f(parcel);
                boolean zO4 = o4(string7, v2Var2, q0Var);
                parcel2.writeNoException();
                parcel2.writeInt(zO4 ? 1 : 0);
                return true;
            case 10:
                int i11 = parcel.readInt();
                String string8 = parcel.readString();
                vh.f(parcel);
                boolean zP4 = p4(i11, string8);
                parcel2.writeNoException();
                parcel2.writeInt(zP4 ? 1 : 0);
                return true;
            case 11:
                String string9 = parcel.readString();
                vh.f(parcel);
                v7.k0 k0Var = (v7.k0) this.f8794b.b(v7.k0.class, string9, p7.a.INTERSTITIAL);
                parcel2.writeNoException();
                vh.e(parcel2, k0Var);
                return true;
            case 12:
                String string10 = parcel.readString();
                vh.f(parcel);
                zi ziVar = (zi) this.f8794b.b(zi.class, string10, p7.a.APP_OPEN_AD);
                parcel2.writeNoException();
                vh.e(parcel2, ziVar);
                return true;
            case 13:
                String string11 = parcel.readString();
                vh.f(parcel);
                jw jwVar = (jw) this.f8794b.b(jw.class, string11, p7.a.REWARDED);
                parcel2.writeNoException();
                vh.e(parcel2, jwVar);
                return true;
            case 14:
                int i12 = parcel.readInt();
                String string12 = parcel.readString();
                vh.f(parcel);
                p7.a aVarA = p7.a.a(i12);
                if (aVarA != null) {
                    cu0 cu0Var = this.f8794b;
                    HashMap map = cu0Var.f6999a;
                    synchronized (map) {
                        try {
                            if (map.containsKey(aVarA)) {
                                du0 du0Var = (du0) ((Map) map.get(aVarA)).get(string12);
                                fl0 fl0Var = cu0Var.f7001c;
                                cu0Var.f7005g.getClass();
                                fl0Var.s("pgc", System.currentTimeMillis(), string12, du0Var == null ? null : du0Var.r(), aVarA, du0Var == null ? -1 : du0Var.s(), du0Var != null ? du0Var.t() : -1, 1);
                                if (du0Var != null) {
                                    v2Var = (v7.v2) du0Var.f7385e.get();
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    break;
                }
                parcel2.writeNoException();
                vh.d(parcel2, v2Var);
                return true;
            case 15:
                int i13 = parcel.readInt();
                vh.f(parcel);
                cu0 cu0Var2 = this.f8794b;
                cu0Var2.getClass();
                HashMap map2 = new HashMap();
                HashMap map3 = cu0Var2.f6999a;
                p7.a aVarA2 = p7.a.a(i13);
                synchronized (map3) {
                    if (aVarA2 != null) {
                        try {
                            if (map3.containsKey(aVarA2)) {
                                for (du0 du0Var2 : ((Map) map3.get(aVarA2)).values()) {
                                    map2.put(du0Var2.f7391l, (v7.v2) du0Var2.f7385e.get());
                                }
                                fl0 fl0Var2 = cu0Var2.f7001c;
                                cu0Var2.f7005g.getClass();
                                fl0Var2.s("pgcs", System.currentTimeMillis(), null, null, aVarA2, -1, -1, map2.size());
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                Bundle bundle = new Bundle();
                for (Map.Entry entry : map2.entrySet()) {
                    String str = (String) entry.getKey();
                    v7.v2 v2Var3 = (v7.v2) entry.getValue();
                    Parcel parcelObtain = Parcel.obtain();
                    v2Var3.writeToParcel(parcelObtain, 0);
                    byte[] bArrMarshall = parcelObtain.marshall();
                    parcelObtain.recycle();
                    bundle.putByteArray(str, bArrMarshall);
                }
                parcel2.writeNoException();
                vh.d(parcel2, bundle);
                return true;
            case 16:
                int i14 = parcel.readInt();
                String string13 = parcel.readString();
                vh.f(parcel);
                p7.a aVarA3 = p7.a.a(i14);
                if (aVarA3 != null) {
                    cu0 cu0Var3 = this.f8794b;
                    HashMap map4 = cu0Var3.f6999a;
                    synchronized (map4) {
                        try {
                            if (map4.containsKey(aVarA3)) {
                                du0 du0Var3 = (du0) ((Map) map4.get(aVarA3)).get(string13);
                                int iT = du0Var3 != null ? du0Var3.t() : 0;
                                fl0 fl0Var3 = cu0Var3.f7001c;
                                cu0Var3.f7005g.getClass();
                                fl0Var3.s("pnav", System.currentTimeMillis(), string13, du0Var3 != null ? du0Var3.r() : null, aVarA3, du0Var3 != null ? du0Var3.s() : -1, iT, 1);
                                i10 = iT;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    break;
                }
                parcel2.writeNoException();
                parcel2.writeInt(i10);
                return true;
            case 17:
                int i15 = parcel.readInt();
                String string14 = parcel.readString();
                vh.f(parcel);
                p7.a aVarA4 = p7.a.a(i15);
                if (aVarA4 != null) {
                    cu0 cu0Var4 = this.f8794b;
                    HashMap map5 = cu0Var4.f6999a;
                    synchronized (map5) {
                        try {
                            if (map5.containsKey(aVarA4)) {
                                du0 du0Var4 = (du0) ((Map) map5.get(aVarA4)).remove(string14);
                                if (du0Var4 != null) {
                                    du0Var4.f7387g.set(false);
                                    du0Var4.f7395p.set(false);
                                    au0 au0Var = cu0Var4.f7007i;
                                    if (au0Var != null) {
                                        au0Var.e(du0Var4);
                                    }
                                    int iT2 = du0Var4.t();
                                    Queue queue = du0Var4.j;
                                    synchronized (queue) {
                                        queue.clear();
                                        break;
                                    }
                                    fl0 fl0Var4 = cu0Var4.f7001c;
                                    cu0Var4.f7005g.getClass();
                                    fl0Var4.s("pd", System.currentTimeMillis(), string14, du0Var4.r(), aVarA4, du0Var4.s(), iT2, 1);
                                    i10 = 1;
                                }
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    break;
                }
                parcel2.writeNoException();
                parcel2.writeInt(i10);
                return true;
            case 18:
                int i16 = parcel.readInt();
                vh.f(parcel);
                v(i16);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    public final boolean i4(String str) {
        boolean zE;
        iu0 iu0Var = this.f8793a;
        synchronized (iu0Var) {
            zE = iu0Var.e(str, p7.a.REWARDED);
        }
        return zE;
    }

    public final jw j4(String str) {
        jw jwVar;
        iu0 iu0Var = this.f8793a;
        synchronized (iu0Var) {
            jwVar = (jw) iu0Var.f(jw.class, str, p7.a.REWARDED);
        }
        return jwVar;
    }

    public final boolean k4(String str) {
        boolean zE;
        iu0 iu0Var = this.f8793a;
        synchronized (iu0Var) {
            zE = iu0Var.e(str, p7.a.APP_OPEN_AD);
        }
        return zE;
    }

    public final zi l4(String str) {
        zi ziVar;
        iu0 iu0Var = this.f8793a;
        synchronized (iu0Var) {
            ziVar = (zi) iu0Var.f(zi.class, str, p7.a.APP_OPEN_AD);
        }
        return ziVar;
    }

    public final boolean m4(String str) {
        boolean zE;
        iu0 iu0Var = this.f8793a;
        synchronized (iu0Var) {
            zE = iu0Var.e(str, p7.a.INTERSTITIAL);
        }
        return zE;
    }

    public final v7.k0 n4(String str) {
        v7.k0 k0Var;
        iu0 iu0Var = this.f8793a;
        synchronized (iu0Var) {
            k0Var = (v7.k0) iu0Var.f(v7.k0.class, str, p7.a.INTERSTITIAL);
        }
        return k0Var;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x021e */
    /* JADX WARN: Code duplicated, block: B:64:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:74:0x0110  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean o4(java.lang.String r19, v7.v2 r20, v7.q0 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.hu0.o4(java.lang.String, v7.v2, v7.q0):boolean");
    }

    public final boolean p4(int i4, String str) {
        ku0 ku0Var;
        p7.a aVarA = p7.a.a(i4);
        if (aVarA == null) {
            return false;
        }
        cu0 cu0Var = this.f8794b;
        cu0Var.f7005g.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = cu0Var.f6999a;
        synchronized (map) {
            try {
                if (!map.containsKey(aVarA)) {
                    return false;
                }
                du0 du0Var = (du0) ((Map) map.get(aVarA)).get(str);
                String strO = du0Var == null ? null : du0Var.o();
                boolean z2 = strO != null && aVarA.equals(du0Var.q());
                Long lValueOf = z2 ? Long.valueOf(System.currentTimeMillis()) : null;
                if (du0Var == null) {
                    ku0Var = null;
                } else {
                    ju0 ju0Var = new ju0(du0Var.r(), aVarA);
                    ju0Var.f9495c = str;
                    ku0Var = new ku0(ju0Var);
                }
                cu0Var.f7001c.n(du0Var == null ? 0 : du0Var.s(), du0Var != null ? du0Var.t() : 0, jCurrentTimeMillis, lValueOf, strO, ku0Var, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
                return z2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // v7.s0
    public final void v(int i4) {
        cu0 cu0Var = this.f8794b;
        cu0Var.getClass();
        p7.a aVarA = p7.a.a(i4);
        if (aVarA == null) {
            return;
        }
        HashMap map = cu0Var.f6999a;
        synchronized (map) {
            try {
                if (map.containsKey(aVarA)) {
                    Map map2 = (Map) map.get(aVarA);
                    int size = map2.size();
                    if (size == 0) {
                        return;
                    }
                    v61 v61VarN = v61.n(map2.values());
                    map2.clear();
                    int size2 = v61VarN.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        du0 du0Var = (du0) v61VarN.get(i10);
                        if (du0Var != null) {
                            du0Var.f7387g.set(false);
                            du0Var.f7395p.set(false);
                            au0 au0Var = cu0Var.f7007i;
                            if (au0Var != null) {
                                au0Var.e(du0Var);
                            }
                            Queue queue = du0Var.j;
                            synchronized (queue) {
                                queue.clear();
                            }
                            String strValueOf = String.valueOf(du0Var.f7391l);
                            int i11 = z7.z.f37050b;
                            a8.m.e("Destroyed ad preloader for preloadId: ".concat(strValueOf));
                        }
                    }
                    String strConcat = "Destroyed all ad preloaders for ad format: ".concat(aVarA.toString());
                    int i12 = z7.z.f37050b;
                    a8.m.e(strConcat);
                    fl0 fl0Var = cu0Var.f7001c;
                    cu0Var.f7005g.getClass();
                    fl0Var.s("pda", System.currentTimeMillis(), null, null, aVarA, -1, -1, size);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003d A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:4:0x0005, B:33:0x008c, B:35:0x009f, B:38:0x00bb, B:40:0x00bf, B:41:0x00c6, B:42:0x00ce, B:44:0x00e0, B:45:0x00e1, B:47:0x00ed, B:48:0x00f1, B:52:0x0122, B:53:0x0123, B:7:0x0012, B:9:0x0016, B:21:0x0035, B:24:0x0039, B:26:0x003d, B:32:0x007f, B:28:0x0055, B:31:0x0061, B:43:0x00cf, B:10:0x0017, B:12:0x001b, B:18:0x0032, B:17:0x002b), top: B:60:0x0005, inners: #0, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x009f A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:4:0x0005, B:33:0x008c, B:35:0x009f, B:38:0x00bb, B:40:0x00bf, B:41:0x00c6, B:42:0x00ce, B:44:0x00e0, B:45:0x00e1, B:47:0x00ed, B:48:0x00f1, B:52:0x0122, B:53:0x0123, B:7:0x0012, B:9:0x0016, B:21:0x0035, B:24:0x0039, B:26:0x003d, B:32:0x007f, B:28:0x0055, B:31:0x0061, B:43:0x00cf, B:10:0x0017, B:12:0x001b, B:18:0x0032, B:17:0x002b), top: B:60:0x0005, inners: #0, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e1, code lost:
    
        r3 = 0;
        r11 = a8.f.f287b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00eb, code lost:
    
        if (r4.containsKey(r10) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ed, code lost:
    
        r3 = r4.get(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f1, code lost:
    
        r4.put(r10, java.lang.Integer.valueOf(((java.lang.Integer) r3).intValue() + 1));
        r9 = new com.google.android.gms.internal.ads.ku0(new com.google.android.gms.internal.ads.ju0(r9, r10));
        r14 = r8.f34177d;
        r2.f9164h.getClass();
        r13.j(r14, java.lang.System.currentTimeMillis(), r9, com.unity3d.services.UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011c, code lost:
    
        r3 = r19;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // v7.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w2(java.util.ArrayList r21, v7.p0 r22) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.hu0.w2(java.util.ArrayList, v7.p0):void");
    }

    @Override // v7.s0
    public final void z0(is isVar) {
    }
}
