package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class py0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zg.d f11782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tk0 f11783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dh.b f11784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dh.b f11785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dh.b f11786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public vx0 f11788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w3.g f11790i;
    public final de0 j;

    public py0(w3.g adQualityDataStore, fl0 fl0Var, de0 dataPinger, ap0 ap0Var) {
        kotlin.jvm.internal.m.f(adQualityDataStore, "adQualityDataStore");
        kotlin.jvm.internal.m.f(dataPinger, "dataPinger");
        this.j = dataPinger;
        this.f11782a = ug.e0.b(new ug.b1((ExecutorService) fl0Var.f8039b));
        this.f11783b = new tk0(10);
        this.f11784c = new dh.b();
        this.f11785d = new dh.b();
        this.f11786e = new dh.b();
        this.f11790i = adQualityDataStore;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.google.android.gms.internal.ads.py0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlinx.coroutines.sync.Mutex] */
    public static final Object d(py0 py0Var, cg.c cVar) throws Throwable {
        my0 my0Var;
        Mutex mutex;
        yx0 yx0Var;
        py0Var.getClass();
        if (cVar instanceof my0) {
            my0Var = (my0) cVar;
            int i4 = my0Var.f10718d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                my0Var.f10718d = i4 - Integer.MIN_VALUE;
            } else {
                my0Var = new my0(py0Var, cVar);
            }
        } else {
            my0Var = new my0(py0Var, cVar);
        }
        Object objQ = my0Var.f10716b;
        bg.a aVar = bg.a.f2840a;
        ?? r7 = my0Var.f10718d;
        try {
            if (r7 == 0) {
                cf.n5.y(objQ);
                dh.b bVar = py0Var.f11786e;
                my0Var.f10715a = bVar;
                my0Var.f10718d = 1;
                if (bVar.I(my0Var) != aVar) {
                    mutex = bVar;
                }
            }
            if (r7 == 1) {
                Mutex mutex2 = my0Var.f10715a;
                cf.n5.y(objQ);
                mutex = mutex2;
            } else {
                if (r7 != 2) {
                    if (r7 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(objQ);
                    return objQ;
                }
                Mutex mutex3 = my0Var.f10715a;
                cf.n5.y(objQ);
                r7 = mutex3;
            }
            yx0Var = (yx0) objQ;
            r7.Q(null);
            if (yx0Var != null || yx0Var.z() == 0) {
                return vf.r.f34459a;
            }
            for (Map.Entry entry : yx0Var.A().entrySet()) {
                vx0 vx0Var = (vx0) ((wx0) entry.getValue()).q();
                Object value = entry.getValue();
                kotlin.jvm.internal.m.e(value, "<get-value>(...)");
                wx0 wx0Var = (wx0) value;
                lp1 lp1VarL = wx0Var.L();
                Long l10 = lp1VarL != null ? (Long) wf.m.u0(lp1VarL) : null;
                boolean z2 = false;
                boolean z8 = wx0Var.M() > wx0Var.N() && !wx0Var.F();
                if (l10 != null) {
                    if (wx0Var.J() - l10.longValue() > 5000) {
                        z2 = true;
                    }
                }
                if (z8 || z2) {
                    vx0Var.c();
                    ((wx0) vx0Var.f6964b).V(true);
                }
                py0Var.j.a((wx0) vx0Var.e());
            }
            my0Var.f10715a = null;
            my0Var.f10718d = 3;
            Object objA = py0Var.a(my0Var);
            return objA == aVar ? aVar : objA;
            xg.g data = py0Var.f11790i.getData();
            my0Var.f10715a = mutex;
            my0Var.f10718d = 2;
            objQ = xg.k.q(data, my0Var);
            r7 = mutex;
            if (objQ != aVar) {
                yx0Var = (yx0) objQ;
                r7.Q(null);
                if (yx0Var != null) {
                }
                return vf.r.f34459a;
            }
        } catch (Throwable th2) {
            r7.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(py0 py0Var, String str, cg.c cVar) {
        jy0 jy0Var;
        String str2;
        dh.b bVar;
        long j;
        py0Var.getClass();
        if (cVar instanceof jy0) {
            jy0Var = (jy0) cVar;
            int i4 = jy0Var.f9545e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jy0Var.f9545e = i4 - Integer.MIN_VALUE;
            } else {
                jy0Var = new jy0(py0Var, cVar);
            }
        } else {
            jy0Var = new jy0(py0Var, cVar);
        }
        Object obj = jy0Var.f9543c;
        bg.a aVar = bg.a.f2840a;
        int i10 = jy0Var.f9545e;
        if (i10 == 0) {
            cf.n5.y(obj);
            dh.b bVar2 = py0Var.f11784c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            jy0Var.f9546f = str;
            jy0Var.f9541a = bVar2;
            jy0Var.f9542b = jCurrentTimeMillis;
            jy0Var.f9545e = 1;
            if (bVar2.I(jy0Var) == aVar) {
                return aVar;
            }
            str2 = str;
            bVar = bVar2;
            j = jCurrentTimeMillis;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = jy0Var.f9542b;
            bVar = jy0Var.f9541a;
            str2 = jy0Var.f9546f;
            cf.n5.y(obj);
        }
        try {
            boolean z2 = py0Var.f11787f;
            vf.r rVar = vf.r.f34459a;
            if (z2) {
                return rVar;
            }
            py0Var.f11787f = true;
            vx0 vx0Var = (vx0) wx0.Q().q();
            py0Var.f11788g = vx0Var;
            vx0Var.c();
            ((wx0) vx0Var.f6964b).R(str2);
            vx0Var.c();
            ((wx0) vx0Var.f6964b).X(j);
            return rVar;
        } finally {
            bVar.Q(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0085 A[Catch: all -> 0x00ad, TRY_LEAVE, TryCatch #1 {all -> 0x00ad, blocks: (B:34:0x0081, B:36:0x0085, B:44:0x00a7, B:45:0x00ac), top: B:53:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a7 A[Catch: all -> 0x00ad, TRY_ENTER, TryCatch #1 {all -> 0x00ad, blocks: (B:34:0x0081, B:36:0x0085, B:44:0x00a7, B:45:0x00ac), top: B:53:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object f(py0 py0Var, cg.c cVar) throws Throwable {
        hy0 hy0Var;
        dh.b bVar;
        dh.b bVar2;
        long j;
        vx0 vx0Var;
        Object objC;
        py0Var.getClass();
        if (cVar instanceof hy0) {
            hy0Var = (hy0) cVar;
            int i4 = hy0Var.f8843e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                hy0Var.f8843e = i4 - Integer.MIN_VALUE;
            } else {
                hy0Var = new hy0(py0Var, cVar);
            }
        } else {
            hy0Var = new hy0(py0Var, cVar);
        }
        Object obj = hy0Var.f8841c;
        Object obj2 = bg.a.f2840a;
        int i10 = hy0Var.f8843e;
        try {
            if (i10 == 0) {
                cf.n5.y(obj);
                bVar = py0Var.f11785d;
                hy0Var.f8839a = bVar;
                hy0Var.f8843e = 1;
                if (bVar.I(hy0Var) != obj2) {
                }
                return obj2;
            }
            if (i10 == 1) {
                bVar = hy0Var.f8839a;
                cf.n5.y(obj);
            } else {
                if (i10 == 2) {
                    j = hy0Var.f8840b;
                    bVar2 = hy0Var.f8839a;
                    cf.n5.y(obj);
                    try {
                        vx0Var = py0Var.f11788g;
                        if (vx0Var != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        vx0Var.c();
                        ((wx0) vx0Var.f6964b).a0(j);
                        bVar2.Q(null);
                        hy0Var.f8839a = null;
                        hy0Var.f8843e = 3;
                        if (py0Var.b(j, hy0Var) != obj2) {
                        }
                        return obj2;
                    } catch (Throwable th2) {
                        bVar2.Q(null);
                        throw th2;
                    }
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                    return obj;
                }
                cf.n5.y(obj);
            }
            hy0Var.f8843e = 4;
            objC = py0Var.c(hy0Var);
            if (objC != obj2) {
                return obj2;
            }
            return objC;
            if (py0Var.f11789h) {
                vf.r rVar = vf.r.f34459a;
                bVar.Q(null);
                return rVar;
            }
            py0Var.f11789h = true;
            bVar.Q(null);
            bVar2 = py0Var.f11784c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            hy0Var.f8839a = bVar2;
            hy0Var.f8840b = jCurrentTimeMillis;
            hy0Var.f8843e = 2;
            if (bVar2.I(hy0Var) != obj2) {
                j = jCurrentTimeMillis;
                vx0Var = py0Var.f11788g;
                if (vx0Var != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                vx0Var.c();
                ((wx0) vx0Var.f6964b).a0(j);
                bVar2.Q(null);
                hy0Var.f8839a = null;
                hy0Var.f8843e = 3;
                if (py0Var.b(j, hy0Var) != obj2) {
                    hy0Var.f8843e = 4;
                    objC = py0Var.c(hy0Var);
                    if (objC != obj2) {
                        return objC;
                    }
                }
            }
            return obj2;
        } catch (Throwable th3) {
            bVar.Q(null);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[Catch: all -> 0x00d9, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085 A[Catch: all -> 0x00d9, TRY_ENTER, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e8 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f6 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x011a A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x012e A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0132 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x013a A[Catch: all -> 0x00d9, TRY_LEAVE, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0148 A[Catch: all -> 0x00d9, TRY_ENTER, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x014c A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0150 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:27:0x0073, B:30:0x0079, B:33:0x0085, B:35:0x0089, B:37:0x00ad, B:39:0x00bd, B:41:0x00c1, B:42:0x00d5, B:43:0x00d8, B:46:0x00dc, B:47:0x00df, B:48:0x00e0, B:49:0x00e3, B:50:0x00e4, B:52:0x00e8, B:54:0x00f2, B:56:0x00f6, B:58:0x011a, B:59:0x012e, B:60:0x0131, B:61:0x0132, B:62:0x0135, B:63:0x0136, B:65:0x013a, B:68:0x0148, B:69:0x014b, B:70:0x014c, B:71:0x014f, B:72:0x0150, B:73:0x0153), top: B:82:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object g(py0 py0Var, cg.c cVar) {
        oy0 oy0Var;
        dh.b bVar;
        dh.b bVar2;
        long j;
        vx0 vx0Var;
        vx0 vx0Var2;
        vx0 vx0Var3;
        vx0 vx0Var4;
        long jLongValue;
        vx0 vx0Var5;
        vx0 vx0Var6;
        long jLongValue2;
        vx0 vx0Var7;
        vx0 vx0Var8;
        py0Var.getClass();
        if (cVar instanceof oy0) {
            oy0Var = (oy0) cVar;
            int i4 = oy0Var.f11429e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                oy0Var.f11429e = i4 - Integer.MIN_VALUE;
            } else {
                oy0Var = new oy0(py0Var, cVar);
            }
        } else {
            oy0Var = new oy0(py0Var, cVar);
        }
        Object obj = oy0Var.f11427c;
        bg.a aVar = bg.a.f2840a;
        int i10 = oy0Var.f11429e;
        vf.r rVar = vf.r.f34459a;
        try {
            if (i10 == 0) {
                cf.n5.y(obj);
                bVar = py0Var.f11785d;
                oy0Var.f11425a = bVar;
                oy0Var.f11429e = 1;
                if (bVar.I(oy0Var) != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                bVar = oy0Var.f11425a;
                cf.n5.y(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = oy0Var.f11426b;
                bVar2 = oy0Var.f11425a;
                cf.n5.y(obj);
            }
            try {
                vx0Var = py0Var.f11788g;
                if (vx0Var != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                if (((wx0) vx0Var.f6964b).P() > 0) {
                    vx0Var6 = py0Var.f11788g;
                    if (vx0Var6 != null) {
                        kotlin.jvm.internal.m.l("adQualityDataBuilder");
                        throw null;
                    }
                    List listUnmodifiableList = Collections.unmodifiableList(((wx0) vx0Var6.f6964b).O());
                    kotlin.jvm.internal.m.e(listUnmodifiableList, "getAdClickTimestampsMsList(...)");
                    Object objT0 = wf.m.t0(listUnmodifiableList);
                    kotlin.jvm.internal.m.e(objT0, "last(...)");
                    jLongValue2 = j - ((Number) objT0).longValue();
                    vx0Var7 = py0Var.f11788g;
                    if (vx0Var7 != null) {
                        kotlin.jvm.internal.m.l("adQualityDataBuilder");
                        throw null;
                    }
                    vx0Var7.c();
                    ((wx0) vx0Var7.f6964b).B();
                    if (jLongValue2 < 5000) {
                        vx0Var8 = py0Var.f11788g;
                        if (vx0Var8 != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        int iE = ((wx0) vx0Var8.f6964b).E() + 1;
                        vx0Var8.c();
                        ((wx0) vx0Var8.f6964b).T(iE);
                    }
                }
                vx0Var2 = py0Var.f11788g;
                if (vx0Var2 != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                if (((wx0) vx0Var2.f6964b).M() > 0) {
                    vx0Var4 = py0Var.f11788g;
                    if (vx0Var4 != null) {
                        kotlin.jvm.internal.m.l("adQualityDataBuilder");
                        throw null;
                    }
                    List listUnmodifiableList2 = Collections.unmodifiableList(((wx0) vx0Var4.f6964b).L());
                    kotlin.jvm.internal.m.e(listUnmodifiableList2, "getAppBackgroundTimestampsMsList(...)");
                    Object objT1 = wf.m.t0(listUnmodifiableList2);
                    kotlin.jvm.internal.m.e(objT1, "last(...)");
                    jLongValue = j - ((Number) objT1).longValue();
                    vx0Var5 = py0Var.f11788g;
                    if (vx0Var5 != null) {
                        kotlin.jvm.internal.m.l("adQualityDataBuilder");
                        throw null;
                    }
                    long jH = ((wx0) vx0Var5.f6964b).H() + jLongValue;
                    vx0Var5.c();
                    ((wx0) vx0Var5.f6964b).W(jH);
                }
                vx0Var3 = py0Var.f11788g;
                if (vx0Var3 != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                vx0Var3.c();
                ((wx0) vx0Var3.f6964b).z(j);
                bVar2.Q(null);
                return rVar;
            } catch (Throwable th2) {
                bVar2.Q(null);
                throw th2;
            }
            if (!py0Var.f11789h) {
                bVar.Q(null);
                return rVar;
            }
            py0Var.f11789h = false;
            bVar.Q(null);
            dh.b bVar3 = py0Var.f11784c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            oy0Var.f11425a = bVar3;
            oy0Var.f11426b = jCurrentTimeMillis;
            oy0Var.f11429e = 2;
            if (bVar3.I(oy0Var) != aVar) {
                bVar2 = bVar3;
                j = jCurrentTimeMillis;
                vx0Var = py0Var.f11788g;
                if (vx0Var != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                if (((wx0) vx0Var.f6964b).P() > 0) {
                    vx0Var6 = py0Var.f11788g;
                    if (vx0Var6 != null) {
                        kotlin.jvm.internal.m.l("adQualityDataBuilder");
                        throw null;
                    }
                    List listUnmodifiableList3 = Collections.unmodifiableList(((wx0) vx0Var6.f6964b).O());
                    kotlin.jvm.internal.m.e(listUnmodifiableList3, "getAdClickTimestampsMsList(...)");
                    Object objT2 = wf.m.t0(listUnmodifiableList3);
                    kotlin.jvm.internal.m.e(objT2, "last(...)");
                    jLongValue2 = j - ((Number) objT2).longValue();
                    vx0Var7 = py0Var.f11788g;
                    if (vx0Var7 != null) {
                        kotlin.jvm.internal.m.l("adQualityDataBuilder");
                        throw null;
                    }
                    vx0Var7.c();
                    ((wx0) vx0Var7.f6964b).B();
                    if (jLongValue2 < 5000) {
                        vx0Var8 = py0Var.f11788g;
                        if (vx0Var8 != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        int iE2 = ((wx0) vx0Var8.f6964b).E() + 1;
                        vx0Var8.c();
                        ((wx0) vx0Var8.f6964b).T(iE2);
                    }
                }
                vx0Var2 = py0Var.f11788g;
                if (vx0Var2 != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                if (((wx0) vx0Var2.f6964b).M() > 0) {
                    vx0Var4 = py0Var.f11788g;
                    if (vx0Var4 != null) {
                        kotlin.jvm.internal.m.l("adQualityDataBuilder");
                        throw null;
                    }
                    List listUnmodifiableList4 = Collections.unmodifiableList(((wx0) vx0Var4.f6964b).L());
                    kotlin.jvm.internal.m.e(listUnmodifiableList4, "getAppBackgroundTimestampsMsList(...)");
                    Object objT3 = wf.m.t0(listUnmodifiableList4);
                    kotlin.jvm.internal.m.e(objT3, "last(...)");
                    jLongValue = j - ((Number) objT3).longValue();
                    vx0Var5 = py0Var.f11788g;
                    if (vx0Var5 != null) {
                        kotlin.jvm.internal.m.l("adQualityDataBuilder");
                        throw null;
                    }
                    long jH2 = ((wx0) vx0Var5.f6964b).H() + jLongValue;
                    vx0Var5.c();
                    ((wx0) vx0Var5.f6964b).W(jH2);
                }
                vx0Var3 = py0Var.f11788g;
                if (vx0Var3 != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                vx0Var3.c();
                ((wx0) vx0Var3.f6964b).z(j);
                bVar2.Q(null);
                return rVar;
            }
            return aVar;
        } catch (Throwable th3) {
            bVar.Q(null);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008b A[Catch: all -> 0x00f0, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:55:0x00f2, B:56:0x00f5, B:57:0x00f6, B:58:0x00f9, B:59:0x00fa, B:60:0x00fd, B:61:0x00fe, B:62:0x0101), top: B:69:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0099 A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:55:0x00f2, B:56:0x00f5, B:57:0x00f6, B:58:0x00f9, B:59:0x00fa, B:60:0x00fd, B:61:0x00fe, B:62:0x0101), top: B:69:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0 A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:55:0x00f2, B:56:0x00f5, B:57:0x00f6, B:58:0x00f9, B:59:0x00fa, B:60:0x00fd, B:61:0x00fe, B:62:0x0101), top: B:69:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00be A[Catch: all -> 0x00f0, TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:55:0x00f2, B:56:0x00f5, B:57:0x00f6, B:58:0x00f9, B:59:0x00fa, B:60:0x00fd, B:61:0x00fe, B:62:0x0101), top: B:69:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f2 A[Catch: all -> 0x00f0, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:55:0x00f2, B:56:0x00f5, B:57:0x00f6, B:58:0x00f9, B:59:0x00fa, B:60:0x00fd, B:61:0x00fe, B:62:0x0101), top: B:69:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6 A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:55:0x00f2, B:56:0x00f5, B:57:0x00f6, B:58:0x00f9, B:59:0x00fa, B:60:0x00fd, B:61:0x00fe, B:62:0x0101), top: B:69:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00fa A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:55:0x00f2, B:56:0x00f5, B:57:0x00f6, B:58:0x00f9, B:59:0x00fa, B:60:0x00fd, B:61:0x00fe, B:62:0x0101), top: B:69:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00fe A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:55:0x00f2, B:56:0x00f5, B:57:0x00f6, B:58:0x00f9, B:59:0x00fa, B:60:0x00fd, B:61:0x00fe, B:62:0x0101), top: B:69:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object h(py0 py0Var, cg.c cVar) throws Throwable {
        ly0 ly0Var;
        Mutex mutex;
        long j;
        vx0 vx0Var;
        long jI;
        vx0 vx0Var2;
        vx0 vx0Var3;
        vx0 vx0Var4;
        wx0 wx0Var;
        wx0 wx0Var2;
        Object objK;
        Mutex mutex2 = py0Var.f11784c;
        if (cVar instanceof ly0) {
            ly0Var = (ly0) cVar;
            int i4 = ly0Var.f10388e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ly0Var.f10388e = i4 - Integer.MIN_VALUE;
            } else {
                ly0Var = new ly0(py0Var, cVar);
            }
        } else {
            ly0Var = new ly0(py0Var, cVar);
        }
        Object obj = ly0Var.f10386c;
        Object obj2 = bg.a.f2840a;
        int i10 = ly0Var.f10388e;
        vf.r rVar = vf.r.f34459a;
        try {
            if (i10 == 0) {
                cf.n5.y(obj);
                ly0Var.f10384a = mutex2;
                ly0Var.f10388e = 1;
                if (mutex2.I(ly0Var) != obj2) {
                    mutex = mutex2;
                }
                return obj2;
            }
            if (i10 == 1) {
                mutex = (Mutex) ly0Var.f10384a;
                cf.n5.y(obj);
            } else {
                if (i10 == 2) {
                    j = ly0Var.f10385b;
                    mutex2 = (Mutex) ly0Var.f10384a;
                    cf.n5.y(obj);
                    try {
                        vx0Var = py0Var.f11788g;
                        if (vx0Var != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        jI = j - ((wx0) vx0Var.f6964b).I();
                        vx0Var2 = py0Var.f11788g;
                        if (vx0Var2 != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        long jH = jI - ((wx0) vx0Var2.f6964b).H();
                        vx0Var.c();
                        ((wx0) vx0Var.f6964b).S(jH);
                        vx0Var3 = py0Var.f11788g;
                        if (vx0Var3 != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        vx0Var3.c();
                        ((wx0) vx0Var3.f6964b).Z(j);
                        vx0Var4 = py0Var.f11788g;
                        if (vx0Var4 != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        wx0Var = (wx0) vx0Var4.e();
                        mutex2.Q(null);
                        ly0Var.f10384a = wx0Var;
                        ly0Var.f10388e = 3;
                        if (py0Var.c(ly0Var) != obj2) {
                            wx0Var2 = wx0Var;
                        }
                        return obj2;
                    } catch (Throwable th2) {
                        mutex2.Q(null);
                        throw th2;
                    }
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                    return obj;
                }
                wx0Var2 = (wx0) ly0Var.f10384a;
                cf.n5.y(obj);
            }
            if (py0Var.j.a(wx0Var2)) {
                return rVar;
            }
            String strC = wx0Var2.C();
            kotlin.jvm.internal.m.e(strC, "getGwsQueryId(...)");
            ly0Var.f10384a = null;
            ly0Var.f10388e = 4;
            objK = py0Var.k(strC, ly0Var);
            if (objK != obj2) {
                return obj2;
            }
            return objK;
            if (!py0Var.f11787f) {
                mutex.Q(null);
                return rVar;
            }
            py0Var.f11787f = false;
            mutex.Q(null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ly0Var.f10384a = mutex2;
            ly0Var.f10385b = jCurrentTimeMillis;
            ly0Var.f10388e = 2;
            if (mutex2.I(ly0Var) != obj2) {
                j = jCurrentTimeMillis;
                vx0Var = py0Var.f11788g;
                if (vx0Var != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                jI = j - ((wx0) vx0Var.f6964b).I();
                vx0Var2 = py0Var.f11788g;
                if (vx0Var2 != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                long jH2 = jI - ((wx0) vx0Var2.f6964b).H();
                vx0Var.c();
                ((wx0) vx0Var.f6964b).S(jH2);
                vx0Var3 = py0Var.f11788g;
                if (vx0Var3 != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                vx0Var3.c();
                ((wx0) vx0Var3.f6964b).Z(j);
                vx0Var4 = py0Var.f11788g;
                if (vx0Var4 != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                wx0Var = (wx0) vx0Var4.e();
                mutex2.Q(null);
                ly0Var.f10384a = wx0Var;
                ly0Var.f10388e = 3;
                if (py0Var.c(ly0Var) != obj2) {
                    wx0Var2 = wx0Var;
                    if (py0Var.j.a(wx0Var2)) {
                        return rVar;
                    }
                    String strC2 = wx0Var2.C();
                    kotlin.jvm.internal.m.e(strC2, "getGwsQueryId(...)");
                    ly0Var.f10384a = null;
                    ly0Var.f10388e = 4;
                    objK = py0Var.k(strC2, ly0Var);
                    if (objK != obj2) {
                        return objK;
                    }
                }
            }
            return obj2;
        } catch (Throwable th3) {
            mutex.Q(null);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008b A[Catch: all -> 0x00fe, TRY_ENTER, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:44:0x00cc, B:57:0x0100, B:58:0x0103, B:59:0x0104, B:60:0x0107, B:61:0x0108, B:62:0x010b, B:63:0x010c, B:64:0x010f, B:65:0x0110, B:66:0x0113), top: B:75:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0099 A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:44:0x00cc, B:57:0x0100, B:58:0x0103, B:59:0x0104, B:60:0x0107, B:61:0x0108, B:62:0x010b, B:63:0x010c, B:64:0x010f, B:65:0x0110, B:66:0x0113), top: B:75:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0 A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:44:0x00cc, B:57:0x0100, B:58:0x0103, B:59:0x0104, B:60:0x0107, B:61:0x0108, B:62:0x010b, B:63:0x010c, B:64:0x010f, B:65:0x0110, B:66:0x0113), top: B:75:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00be A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:44:0x00cc, B:57:0x0100, B:58:0x0103, B:59:0x0104, B:60:0x0107, B:61:0x0108, B:62:0x010b, B:63:0x010c, B:64:0x010f, B:65:0x0110, B:66:0x0113), top: B:75:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cc A[Catch: all -> 0x00fe, TRY_LEAVE, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:44:0x00cc, B:57:0x0100, B:58:0x0103, B:59:0x0104, B:60:0x0107, B:61:0x0108, B:62:0x010b, B:63:0x010c, B:64:0x010f, B:65:0x0110, B:66:0x0113), top: B:75:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00df  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0100 A[Catch: all -> 0x00fe, TRY_ENTER, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:44:0x00cc, B:57:0x0100, B:58:0x0103, B:59:0x0104, B:60:0x0107, B:61:0x0108, B:62:0x010b, B:63:0x010c, B:64:0x010f, B:65:0x0110, B:66:0x0113), top: B:75:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0104 A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:44:0x00cc, B:57:0x0100, B:58:0x0103, B:59:0x0104, B:60:0x0107, B:61:0x0108, B:62:0x010b, B:63:0x010c, B:64:0x010f, B:65:0x0110, B:66:0x0113), top: B:75:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0108 A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:44:0x00cc, B:57:0x0100, B:58:0x0103, B:59:0x0104, B:60:0x0107, B:61:0x0108, B:62:0x010b, B:63:0x010c, B:64:0x010f, B:65:0x0110, B:66:0x0113), top: B:75:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x010c A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:44:0x00cc, B:57:0x0100, B:58:0x0103, B:59:0x0104, B:60:0x0107, B:61:0x0108, B:62:0x010b, B:63:0x010c, B:64:0x010f, B:65:0x0110, B:66:0x0113), top: B:75:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0110 A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x0085, B:36:0x008b, B:38:0x0099, B:40:0x00b0, B:42:0x00be, B:44:0x00cc, B:57:0x0100, B:58:0x0103, B:59:0x0104, B:60:0x0107, B:61:0x0108, B:62:0x010b, B:63:0x010c, B:64:0x010f, B:65:0x0110, B:66:0x0113), top: B:75:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object i(py0 py0Var, cg.c cVar) throws Throwable {
        ny0 ny0Var;
        Mutex mutex;
        long j;
        vx0 vx0Var;
        long jI;
        vx0 vx0Var2;
        vx0 vx0Var3;
        vx0 vx0Var4;
        vx0 vx0Var5;
        wx0 wx0Var;
        wx0 wx0Var2;
        Object objK;
        Mutex mutex2 = py0Var.f11784c;
        if (cVar instanceof ny0) {
            ny0Var = (ny0) cVar;
            int i4 = ny0Var.f11054e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ny0Var.f11054e = i4 - Integer.MIN_VALUE;
            } else {
                ny0Var = new ny0(py0Var, cVar);
            }
        } else {
            ny0Var = new ny0(py0Var, cVar);
        }
        Object obj = ny0Var.f11052c;
        Object obj2 = bg.a.f2840a;
        int i10 = ny0Var.f11054e;
        vf.r rVar = vf.r.f34459a;
        try {
            if (i10 == 0) {
                cf.n5.y(obj);
                ny0Var.f11050a = mutex2;
                ny0Var.f11054e = 1;
                if (mutex2.I(ny0Var) != obj2) {
                    mutex = mutex2;
                }
                return obj2;
            }
            if (i10 == 1) {
                mutex = (Mutex) ny0Var.f11050a;
                cf.n5.y(obj);
            } else {
                if (i10 == 2) {
                    j = ny0Var.f11051b;
                    mutex2 = (Mutex) ny0Var.f11050a;
                    cf.n5.y(obj);
                    try {
                        vx0Var = py0Var.f11788g;
                        if (vx0Var != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        jI = j - ((wx0) vx0Var.f6964b).I();
                        vx0Var2 = py0Var.f11788g;
                        if (vx0Var2 != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        long jH = jI - ((wx0) vx0Var2.f6964b).H();
                        vx0Var.c();
                        ((wx0) vx0Var.f6964b).S(jH);
                        vx0Var3 = py0Var.f11788g;
                        if (vx0Var3 != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        vx0Var3.c();
                        ((wx0) vx0Var3.f6964b).Y(j);
                        vx0Var4 = py0Var.f11788g;
                        if (vx0Var4 != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        vx0Var4.c();
                        ((wx0) vx0Var4.f6964b).U();
                        vx0Var5 = py0Var.f11788g;
                        if (vx0Var5 != null) {
                            kotlin.jvm.internal.m.l("adQualityDataBuilder");
                            throw null;
                        }
                        wx0Var = (wx0) vx0Var5.e();
                        mutex2.Q(null);
                        ny0Var.f11050a = wx0Var;
                        ny0Var.f11054e = 3;
                        if (py0Var.c(ny0Var) != obj2) {
                            wx0Var2 = wx0Var;
                        }
                        return obj2;
                    } catch (Throwable th2) {
                        mutex2.Q(null);
                        throw th2;
                    }
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                    return obj;
                }
                wx0Var2 = (wx0) ny0Var.f11050a;
                cf.n5.y(obj);
            }
            if (py0Var.j.a(wx0Var2)) {
                return rVar;
            }
            String strC = wx0Var2.C();
            kotlin.jvm.internal.m.e(strC, "getGwsQueryId(...)");
            ny0Var.f11050a = null;
            ny0Var.f11054e = 4;
            objK = py0Var.k(strC, ny0Var);
            if (objK != obj2) {
                return obj2;
            }
            return objK;
            if (!py0Var.f11787f) {
                mutex.Q(null);
                return rVar;
            }
            py0Var.f11787f = false;
            mutex.Q(null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ny0Var.f11050a = mutex2;
            ny0Var.f11051b = jCurrentTimeMillis;
            ny0Var.f11054e = 2;
            if (mutex2.I(ny0Var) != obj2) {
                j = jCurrentTimeMillis;
                vx0Var = py0Var.f11788g;
                if (vx0Var != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                jI = j - ((wx0) vx0Var.f6964b).I();
                vx0Var2 = py0Var.f11788g;
                if (vx0Var2 != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                long jH2 = jI - ((wx0) vx0Var2.f6964b).H();
                vx0Var.c();
                ((wx0) vx0Var.f6964b).S(jH2);
                vx0Var3 = py0Var.f11788g;
                if (vx0Var3 != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                vx0Var3.c();
                ((wx0) vx0Var3.f6964b).Y(j);
                vx0Var4 = py0Var.f11788g;
                if (vx0Var4 != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                vx0Var4.c();
                ((wx0) vx0Var4.f6964b).U();
                vx0Var5 = py0Var.f11788g;
                if (vx0Var5 != null) {
                    kotlin.jvm.internal.m.l("adQualityDataBuilder");
                    throw null;
                }
                wx0Var = (wx0) vx0Var5.e();
                mutex2.Q(null);
                ny0Var.f11050a = wx0Var;
                ny0Var.f11054e = 3;
                if (py0Var.c(ny0Var) != obj2) {
                    wx0Var2 = wx0Var;
                    if (py0Var.j.a(wx0Var2)) {
                        return rVar;
                    }
                    String strC2 = wx0Var2.C();
                    kotlin.jvm.internal.m.e(strC2, "getGwsQueryId(...)");
                    ny0Var.f11050a = null;
                    ny0Var.f11054e = 4;
                    objK = py0Var.k(strC2, ny0Var);
                    if (objK != obj2) {
                        return objK;
                    }
                }
            }
            return obj2;
        } catch (Throwable th3) {
            mutex.Q(null);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object j(py0 py0Var, cg.c cVar) {
        ky0 ky0Var;
        dh.b bVar;
        long j;
        py0Var.getClass();
        if (cVar instanceof ky0) {
            ky0Var = (ky0) cVar;
            int i4 = ky0Var.f9975e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ky0Var.f9975e = i4 - Integer.MIN_VALUE;
            } else {
                ky0Var = new ky0(py0Var, cVar);
            }
        } else {
            ky0Var = new ky0(py0Var, cVar);
        }
        Object obj = ky0Var.f9973c;
        bg.a aVar = bg.a.f2840a;
        int i10 = ky0Var.f9975e;
        if (i10 == 0) {
            cf.n5.y(obj);
            dh.b bVar2 = py0Var.f11784c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ky0Var.f9972b = bVar2;
            ky0Var.f9971a = jCurrentTimeMillis;
            ky0Var.f9975e = 1;
            if (bVar2.I(ky0Var) == aVar) {
                return aVar;
            }
            bVar = bVar2;
            j = jCurrentTimeMillis;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = ky0Var.f9971a;
            bVar = ky0Var.f9972b;
            cf.n5.y(obj);
        }
        try {
            vx0 vx0Var = py0Var.f11788g;
            if (vx0Var == null) {
                kotlin.jvm.internal.m.l("adQualityDataBuilder");
                throw null;
            }
            vx0Var.c();
            ((wx0) vx0Var.f6964b).A(j);
            bVar.Q(null);
            return vf.r.f34459a;
        } catch (Throwable th2) {
            bVar.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(cg.c cVar) throws Throwable {
        ey0 ey0Var;
        Mutex mutex;
        Mutex mutex2;
        Throwable th2;
        if (cVar instanceof ey0) {
            ey0Var = (ey0) cVar;
            int i4 = ey0Var.f7783d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ey0Var.f7783d = i4 - Integer.MIN_VALUE;
            } else {
                ey0Var = new ey0(this, cVar);
            }
        } else {
            ey0Var = new ey0(this, cVar);
        }
        Object obj = ey0Var.f7781b;
        bg.a aVar = bg.a.f2840a;
        int i10 = ey0Var.f7783d;
        int i11 = 2;
        ag.c cVar2 = null;
        try {
            if (i10 == 0) {
                cf.n5.y(obj);
                mutex = this.f11786e;
                ey0Var.f7780a = mutex;
                ey0Var.f7783d = 1;
                if (mutex.I(ey0Var) != aVar) {
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = ey0Var.f7780a;
                try {
                    cf.n5.y(obj);
                    mutex2.Q(null);
                    return vf.r.f34459a;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            Mutex mutex3 = ey0Var.f7780a;
            cf.n5.y(obj);
            mutex = mutex3;
            w3.g gVar = this.f11790i;
            fy0 fy0Var = new fy0(i11, cVar2, 0);
            ey0Var.f7780a = mutex;
            ey0Var.f7783d = 2;
            Object objA = gVar.a(fy0Var, ey0Var);
            if (objA != aVar) {
                mutex2 = mutex;
                obj = objA;
                mutex2.Q(null);
                return vf.r.f34459a;
            }
            return aVar;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, cg.c cVar) {
        dy0 dy0Var;
        dh.b bVar;
        if (cVar instanceof dy0) {
            dy0Var = (dy0) cVar;
            int i4 = dy0Var.f7463e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dy0Var.f7463e = i4 - Integer.MIN_VALUE;
            } else {
                dy0Var = new dy0(this, cVar);
            }
        } else {
            dy0Var = new dy0(this, cVar);
        }
        Object obj = dy0Var.f7461c;
        bg.a aVar = bg.a.f2840a;
        int i10 = dy0Var.f7463e;
        if (i10 == 0) {
            cf.n5.y(obj);
            dh.b bVar2 = this.f11784c;
            dy0Var.f7460b = bVar2;
            dy0Var.f7459a = j;
            dy0Var.f7463e = 1;
            if (bVar2.I(dy0Var) == aVar) {
                return aVar;
            }
            bVar = bVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = dy0Var.f7459a;
            bVar = dy0Var.f7460b;
            cf.n5.y(obj);
        }
        try {
            vx0 vx0Var = this.f11788g;
            if (vx0Var == null) {
                kotlin.jvm.internal.m.l("adQualityDataBuilder");
                throw null;
            }
            long jI = j - ((wx0) vx0Var.f6964b).I();
            vx0 vx0Var2 = this.f11788g;
            if (vx0Var2 == null) {
                kotlin.jvm.internal.m.l("adQualityDataBuilder");
                throw null;
            }
            long jH = jI - ((wx0) vx0Var2.f6964b).H();
            vx0Var.c();
            ((wx0) vx0Var.f6964b).S(jH);
            bVar.Q(null);
            return vf.r.f34459a;
        } catch (Throwable th2) {
            bVar.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(cg.c cVar) throws Throwable {
        iy0 iy0Var;
        Mutex mutex;
        dh.b bVar;
        wx0 wx0Var;
        Mutex mutex2;
        if (cVar instanceof iy0) {
            iy0Var = (iy0) cVar;
            int i4 = iy0Var.f9204e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                iy0Var.f9204e = i4 - Integer.MIN_VALUE;
            } else {
                iy0Var = new iy0(this, cVar);
            }
        } else {
            iy0Var = new iy0(this, cVar);
        }
        Object objA = iy0Var.f9202c;
        bg.a aVar = bg.a.f2840a;
        int i10 = iy0Var.f9204e;
        ag.c cVar2 = null;
        try {
            if (i10 == 0) {
                cf.n5.y(objA);
                mutex = this.f11784c;
                iy0Var.f9200a = mutex;
                iy0Var.f9204e = 1;
                if (mutex.I(iy0Var) != aVar) {
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) iy0Var.f9200a;
                    try {
                        cf.n5.y(objA);
                        mutex2.Q(null);
                        return vf.r.f34459a;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.Q(null);
                        throw th;
                    }
                }
                bVar = iy0Var.f9201b;
                wx0Var = (wx0) iy0Var.f9200a;
                cf.n5.y(objA);
                try {
                    w3.g gVar = this.f11790i;
                    af.w wVar = new af.w(wx0Var, cVar2, 9);
                    iy0Var.f9200a = bVar;
                    iy0Var.f9201b = null;
                    iy0Var.f9204e = 3;
                    objA = gVar.a(wVar, iy0Var);
                    if (objA != aVar) {
                        mutex2 = bVar;
                        mutex2.Q(null);
                        return vf.r.f34459a;
                    }
                    return aVar;
                } catch (Throwable th3) {
                    th = th3;
                    mutex2 = bVar;
                    mutex2.Q(null);
                    throw th;
                }
            }
            mutex = (Mutex) iy0Var.f9200a;
            cf.n5.y(objA);
            vx0 vx0Var = this.f11788g;
            if (vx0Var == null) {
                kotlin.jvm.internal.m.l("adQualityDataBuilder");
                throw null;
            }
            wx0 wx0Var2 = (wx0) vx0Var.e();
            mutex.Q(null);
            iy0Var.f9200a = wx0Var2;
            bVar = this.f11786e;
            iy0Var.f9201b = bVar;
            iy0Var.f9204e = 2;
            if (bVar.I(iy0Var) != aVar) {
                wx0Var = wx0Var2;
                w3.g gVar2 = this.f11790i;
                af.w wVar2 = new af.w(wx0Var, cVar2, 9);
                iy0Var.f9200a = bVar;
                iy0Var.f9201b = null;
                iy0Var.f9204e = 3;
                objA = gVar2.a(wVar2, iy0Var);
                if (objA != aVar) {
                    mutex2 = bVar;
                    mutex2.Q(null);
                    return vf.r.f34459a;
                }
            }
            return aVar;
        } catch (Throwable th4) {
            mutex.Q(null);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, cg.c cVar) throws Throwable {
        cy0 cy0Var;
        dh.b bVar;
        Throwable th2;
        Mutex mutex;
        if (cVar instanceof cy0) {
            cy0Var = (cy0) cVar;
            int i4 = cy0Var.f7045e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cy0Var.f7045e = i4 - Integer.MIN_VALUE;
            } else {
                cy0Var = new cy0(this, cVar);
            }
        } else {
            cy0Var = new cy0(this, cVar);
        }
        Object obj = cy0Var.f7043c;
        bg.a aVar = bg.a.f2840a;
        int i10 = cy0Var.f7045e;
        ag.c cVar2 = null;
        try {
            if (i10 == 0) {
                cf.n5.y(obj);
                cy0Var.f7041a = str;
                bVar = this.f11786e;
                cy0Var.f7042b = bVar;
                cy0Var.f7045e = 1;
                if (bVar.I(cy0Var) != aVar) {
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = (Mutex) cy0Var.f7041a;
                try {
                    cf.n5.y(obj);
                    mutex.Q(null);
                    return vf.r.f34459a;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex.Q(null);
                    throw th2;
                }
            }
            dh.b bVar2 = cy0Var.f7042b;
            String str2 = (String) cy0Var.f7041a;
            cf.n5.y(obj);
            bVar = bVar2;
            str = str2;
            w3.g gVar = this.f11790i;
            af.w wVar = new af.w(str, cVar2, 8);
            cy0Var.f7041a = bVar;
            cy0Var.f7042b = null;
            cy0Var.f7045e = 2;
            Object objA = gVar.a(wVar, cy0Var);
            if (objA != aVar) {
                dh.b bVar3 = bVar;
                obj = objA;
                mutex = bVar3;
                mutex.Q(null);
                return vf.r.f34459a;
            }
            return aVar;
        } catch (Throwable th4) {
            dh.b bVar4 = bVar;
            th2 = th4;
            mutex = bVar4;
            mutex.Q(null);
            throw th2;
        }
    }
}
