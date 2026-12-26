package cf;

import android.content.Context;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.hardware.Camera;
import android.os.CancellationSignal;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.cr0;
import com.google.common.util.concurrent.ListenableFuture;
import com.mcdroid.data.db.AppDatabase_Impl;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class th {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f4944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4947d;

    public static pg.g A(Collection collection) {
        kotlin.jvm.internal.m.f(collection, "<this>");
        return new pg.g(0, collection.size() - 1, 1);
    }

    public static int B(List list) {
        kotlin.jvm.internal.m.f(list, "<this>");
        return list.size() - 1;
    }

    public static final h1.f C() {
        h1.f fVar = f4946c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Policy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        long j = d1.u.f19344b;
        d1.o0 o0Var = new d1.o0(j);
        h1.g gVar = new h1.g(0);
        gVar.j(21.0f, 5.0f);
        gVar.i(-9.0f, -4.0f);
        gVar.h(3.0f, 5.0f);
        gVar.o(6.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        gVar.e(2.3f, -0.56f, 4.33f, -1.9f, 5.88f, -3.71f);
        gVar.i(-3.12f, -3.12f);
        gVar.e(-1.94f, 1.29f, -4.58f, 1.07f, -6.29f, -0.64f);
        gVar.e(-1.95f, -1.95f, -1.95f, -5.12f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -7.07f);
        gVar.e(1.95f, -1.95f, 5.12f, -1.95f, 7.07f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVar.e(1.71f, 1.71f, 1.92f, 4.35f, 0.64f, 6.29f);
        gVar.i(2.9f, 2.9f);
        gVar.d(20.29f, 15.69f, 21.0f, 13.38f, 21.0f, 11.0f);
        gVar.n(5.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        d1.o0 o0Var2 = new d1.o0(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(12.0f, 12.0f));
        arrayList.add(new h1.w(-3.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        arrayList.add(new h1.s(3.0f, 3.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, true, 6.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        arrayList.add(new h1.s(3.0f, 3.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, true, -6.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        h1.e.a(eVar, arrayList, o0Var2);
        h1.f fVarB = eVar.b();
        f4946c = fVarB;
        return fVarB;
    }

    public static u0 D(x7 x7Var) {
        int i4 = x7Var.f5252c;
        int i10 = x7Var.f5251b;
        int iOrdinal = x7Var.f5250a.ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            return new u0(y0.G, com.google.android.recaptcha.internal.a.i(i10, i4, "This pack needs about ", " MB of server memory; this phone gives ", " MB. It may start slowly or run out of memory."), false);
        }
        if (iOrdinal == 2) {
            return new u0(y0.G, com.google.android.recaptcha.internal.a.i(i10, i4, "This pack needs about ", " MB of server memory; this phone can give only ", " MB."), true);
        }
        throw new bb.m(false);
    }

    public static List E(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        kotlin.jvm.internal.m.e(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static List F(Object... elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        return elements.length > 0 ? wf.l.r(elements) : wf.t.f35060a;
    }

    public static ArrayList G(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new wf.j(objArr, true));
    }

    public static final List H(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : E(list.get(0));
        }
        return wf.t.f35060a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object I(AppDatabase_Impl appDatabase_Impl, kg.c cVar, ag.c cVar2) throws Throwable {
        e5.b bVar;
        if (cVar2 instanceof e5.b) {
            bVar = (e5.b) cVar2;
            int i4 = bVar.f20669d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f20669d = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new e5.b(cVar2);
            }
        } else {
            bVar = new e5.b(cVar2);
        }
        Object objY = bVar.f20668c;
        Object obj = bg.a.f2840a;
        int i10 = bVar.f20669d;
        ag.c cVar3 = null;
        if (i10 == 0) {
            n5.y(objY);
            if (appDatabase_Impl.inCompatibilityMode()) {
                af.i1 i1Var = new af.i1(appDatabase_Impl, cVar, cVar3, 9);
                bVar.f20669d = 1;
                Object objR = s5.r.r(bVar, appDatabase_Impl, i1Var);
                if (objR != obj) {
                    return objR;
                }
            } else if (appDatabase_Impl.inCompatibilityMode() && appDatabase_Impl.isOpenInternal$room_runtime() && appDatabase_Impl.inTransaction()) {
                e5.c cVar4 = new e5.c(appDatabase_Impl, cVar3, cVar, 1);
                bVar.f20669d = 2;
                Object objUseConnection = appDatabase_Impl.useConnection(false, cVar4, bVar);
                if (objUseConnection != obj) {
                    return objUseConnection;
                }
            } else {
                bVar.f20666a = appDatabase_Impl;
                bVar.f20667b = cVar;
                bVar.f20669d = 3;
                objY = y(appDatabase_Impl, true, bVar);
                if (objY != obj) {
                }
            }
        }
        if (i10 == 1) {
            n5.y(objY);
            return objY;
        }
        if (i10 == 2) {
            n5.y(objY);
            return objY;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objY);
            return objY;
        }
        cVar = bVar.f20667b;
        appDatabase_Impl = bVar.f20666a;
        n5.y(objY);
        e5.a aVar = new e5.a((ag.c) null, appDatabase_Impl, cVar);
        bVar.f20666a = null;
        bVar.f20667b = null;
        bVar.f20669d = 4;
        Object objP = ug.e0.P((ag.h) objY, aVar, bVar);
        return objP == obj ? obj : objP;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object J(ag.c cVar, androidx.room.m0 m0Var, kg.c cVar2, boolean z2, boolean z8) throws Throwable {
        e5.e eVar;
        androidx.room.m0 m0Var2;
        kg.c cVar3;
        boolean z10;
        boolean z11;
        if (cVar instanceof e5.e) {
            eVar = (e5.e) cVar;
            int i4 = eVar.f20686f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                eVar.f20686f = i4 - Integer.MIN_VALUE;
            } else {
                eVar = new e5.e(cVar);
            }
        } else {
            eVar = new e5.e(cVar);
        }
        e5.e eVar2 = eVar;
        Object obj = eVar2.f20685e;
        bg.a aVar = bg.a.f2840a;
        int i10 = eVar2.f20686f;
        if (i10 == 0) {
            n5.y(obj);
            if (m0Var.inCompatibilityMode() && m0Var.isOpenInternal$room_runtime() && m0Var.inTransaction()) {
                e5.g gVar = new e5.g(null, m0Var, cVar2, z8, z2);
                eVar2.f20686f = 1;
                Object objUseConnection = m0Var.useConnection(z2, gVar, eVar2);
                if (objUseConnection != aVar) {
                    return objUseConnection;
                }
            } else {
                eVar2.f20681a = m0Var;
                eVar2.f20682b = cVar2;
                eVar2.f20683c = z2;
                eVar2.f20684d = z8;
                eVar2.f20686f = 2;
                ag.h hVarY = y(m0Var, z8, eVar2);
                if (hVarY != aVar) {
                    m0Var2 = m0Var;
                    cVar3 = cVar2;
                    obj = hVarY;
                    z10 = z8;
                    z11 = z2;
                }
            }
        }
        if (i10 == 1) {
            n5.y(obj);
            return obj;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        boolean z12 = eVar2.f20684d;
        boolean z13 = eVar2.f20683c;
        kg.c cVar4 = eVar2.f20682b;
        androidx.room.m0 m0Var3 = eVar2.f20681a;
        n5.y(obj);
        z10 = z12;
        z11 = z13;
        cVar3 = cVar4;
        m0Var2 = m0Var3;
        e5.d dVar = new e5.d(null, m0Var2, cVar3, z11, z10);
        eVar2.f20681a = null;
        eVar2.f20682b = null;
        eVar2.f20686f = 3;
        Object objP = ug.e0.P((ag.h) obj, dVar, eVar2);
        return objP == aVar ? aVar : objP;
    }

    public static final Cursor K(androidx.room.m0 db2, h5.e eVar, boolean z2) {
        kotlin.jvm.internal.m.f(db2, "db");
        Cursor cursorQuery = db2.query(eVar, (CancellationSignal) null);
        if (z2 && (cursorQuery instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorQuery;
            int count = abstractWindowedCursor.getCount();
            if ((abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) {
                try {
                    MatrixCursor matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        Object[] objArr = new Object[cursorQuery.getColumnCount()];
                        int columnCount = cursorQuery.getColumnCount();
                        for (int i4 = 0; i4 < columnCount; i4++) {
                            int type = cursorQuery.getType(i4);
                            if (type == 0) {
                                objArr[i4] = null;
                            } else if (type == 1) {
                                objArr[i4] = Long.valueOf(cursorQuery.getLong(i4));
                            } else if (type == 2) {
                                objArr[i4] = Double.valueOf(cursorQuery.getDouble(i4));
                            } else if (type == 3) {
                                objArr[i4] = cursorQuery.getString(i4);
                            } else {
                                if (type != 4) {
                                    throw new IllegalStateException();
                                }
                                objArr[i4] = cursorQuery.getBlob(i4);
                            }
                        }
                        matrixCursor.addRow(objArr);
                    }
                    cursorQuery.close();
                    return matrixCursor;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(cursorQuery, th2);
                        throw th3;
                    }
                }
            }
        }
        return cursorQuery;
    }

    public static File L(File file, String str) throws sc {
        sj.p(str);
        Iterator it = sg.k.G0(str, new char[]{'/'}, 6).iterator();
        File file2 = file;
        while (it.hasNext()) {
            File file3 = new File(file2, (String) it.next());
            if (Files.isSymbolicLink(file3.toPath())) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            file2 = file3;
        }
        if (file2.getCanonicalFile().toPath().startsWith(file.getCanonicalFile().toPath())) {
            return file2;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static void M() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void N() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static final long O(int i4, tg.c unit) {
        kotlin.jvm.internal.m.f(unit, "unit");
        return unit.compareTo(tg.c.SECONDS) <= 0 ? v(ii.h(i4, unit, tg.c.NANOSECONDS)) : P(i4, unit);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0085 A[PHI: r6
      0x0085: PHI (r6v2 long) = (r6v0 long), (r6v1 long), (r6v1 long), (r6v1 long), (r6v1 long) binds: [B:31:0x0083, B:47:0x00b1, B:50:0x00b7, B:42:0x009d, B:36:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    public static final long P(long j, tg.c unit) {
        long j10;
        kotlin.jvm.internal.m.f(unit, "unit");
        tg.c cVar = tg.c.NANOSECONDS;
        long jH = ii.h(4611686018426999999L, cVar, unit);
        if ((-jH) <= j && j <= jH) {
            return v(ii.h(j, unit, cVar));
        }
        tg.c cVar2 = tg.c.MILLISECONDS;
        if (unit.compareTo(cVar2) < 0) {
            return u(l3.o(ii.g(j, unit, cVar2), -4611686018427387903L, 4611686018427387903L));
        }
        long jSignum = Long.signum(j);
        if (j < -9223372036854775807L) {
            j = -9223372036854775807L;
        }
        long jAbs = Math.abs(j);
        kotlin.jvm.internal.m.f(unit, "unit");
        int iOrdinal = unit.ordinal();
        if (iOrdinal == 2) {
            j10 = 1;
        } else if (iOrdinal == 3) {
            j10 = 1000;
        } else if (iOrdinal == 4) {
            j10 = 60000;
        } else if (iOrdinal == 5) {
            j10 = 3600000;
        } else {
            if (iOrdinal != 6) {
                throw new IllegalStateException(("Wrong unit for millisMultiplier: " + unit).toString());
            }
            j10 = 86400000;
        }
        long j11 = 0;
        if (jAbs == 0) {
            jAbs = j11;
        } else {
            j11 = 4611686018427387903L;
            if (jAbs == 1) {
                if (j10 > 4611686018427387903L) {
                    jAbs = j11;
                } else {
                    jAbs = j10;
                }
            } else if (j10 != 1) {
                int iNumberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(jAbs)) - Long.numberOfLeadingZeros(j10);
                if (iNumberOfLeadingZeros < 63) {
                    jAbs *= j10;
                } else if (iNumberOfLeadingZeros > 63) {
                    jAbs = j11;
                } else {
                    jAbs *= j10;
                    if (jAbs > 4611686018427387903L) {
                        jAbs = j11;
                    }
                }
            } else if (jAbs > 4611686018427387903L) {
                jAbs = j11;
            }
        }
        return u(jAbs * jSignum);
    }

    public static String Q(int i4) {
        if (i4 == 1) {
            return "Text";
        }
        if (i4 == 2) {
            return "Ascii";
        }
        if (i4 == 3) {
            return "Number";
        }
        if (i4 == 4) {
            return "Phone";
        }
        if (i4 == 5) {
            return "Uri";
        }
        if (i4 == 6) {
            return "Email";
        }
        if (i4 == 7) {
            return "Password";
        }
        if (i4 == 8) {
            return "NumberPassword";
        }
        return i4 == 9 ? "Decimal" : "Invalid";
    }

    public static int R(int i4) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i4) * (-862048943)), 15)) * 461845907);
    }

    public static f9.d S(Context context) throws a8.n {
        try {
            return f9.d.c(context, f9.d.f21671b, ModuleDescriptor.MODULE_ID);
        } catch (Exception e10) {
            throw new a8.n(e10);
        }
    }

    public static final void a(y.k kVar, Object obj, int i4, Object obj2, l0.o oVar, int i10) throws Throwable {
        int i11;
        oVar.X(1439843069);
        if ((i10 & 14) == 0) {
            i11 = (oVar.g(kVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 112) == 0) {
            i11 |= oVar.g(obj) ? 32 : 16;
        }
        if ((i10 & 896) == 0) {
            i11 |= oVar.e(i4) ? 256 : 128;
        }
        if ((i10 & 7168) == 0) {
            i11 |= oVar.g(obj2) ? 2048 : 1024;
        }
        if ((i11 & 5851) == 1170 && oVar.E()) {
            oVar.Q();
        } else {
            ((u0.c) obj).e(obj2, t0.f.b(oVar, 980966366, new y.j(i4, obj2, kVar)), oVar, 568);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new x.q(kVar, obj, i4, obj2, i10);
        }
    }

    public static final long b(long j, long j10) {
        if (j != 4611686018427387903L && j != -4611686018427387903L) {
            return (j10 == 4611686018427387903L || j10 == -4611686018427387903L) ? j10 : l3.o(j + j10, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j10 || j10 >= 4611686018427387903L) && (j10 ^ j) < 0) {
            return 9223372036854759646L;
        }
        return j;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0419 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static cf.sh c(java.io.File r26, java.lang.String r27, java.lang.String r28, cf.q7 r29, java.lang.String r30, int r31, cf.z3 r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.th.c(java.io.File, java.lang.String, java.lang.String, cf.q7, java.lang.String, int, cf.z3):cf.sh");
    }

    public static final Object d(ListenableFuture listenableFuture, ag.c cVar) throws Throwable {
        try {
            if (listenableFuture.isDone()) {
                return r2.g.h(listenableFuture);
            }
            ug.m mVar = new ug.m(1, hj.l(cVar));
            listenableFuture.a(new cr0(24, listenableFuture, mVar), r2.l.f31265a);
            mVar.u(new b0.d(listenableFuture, 17));
            Object objR = mVar.r();
            bg.a aVar = bg.a.f2840a;
            return objR;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause != null) {
                throw cause;
            }
            vf.b bVar = new vf.b();
            kotlin.jvm.internal.m.j(bVar, kotlin.jvm.internal.m.class.getName());
            throw bVar;
        }
    }

    public static String e(int i4, int i10, String str) {
        if (i4 < 0) {
            return ii.s("%s (%s) must not be negative", str, Integer.valueOf(i4));
        }
        if (i10 >= 0) {
            return ii.s("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i4), Integer.valueOf(i10));
        }
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("negative size: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static int f(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        kotlin.jvm.internal.m.f(arrayList, "<this>");
        int size2 = arrayList.size();
        int i4 = 0;
        if (size < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.i(0, size, "fromIndex (", ") is greater than toIndex (", ")."));
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.i(size, size2, "toIndex (", ") is greater than size (", ")."));
        }
        int i10 = size - 1;
        while (i4 <= i10) {
            int i11 = (i4 + i10) >>> 1;
            int i12 = jg.i((Comparable) arrayList.get(i11), comparable);
            if (i12 < 0) {
                i4 = i11 + 1;
            } else {
                if (i12 <= 0) {
                    return i11;
                }
                i10 = i11 - 1;
            }
        }
        return -(i4 + 1);
    }

    public static xf.b g(List builder) {
        kotlin.jvm.internal.m.f(builder, "builder");
        xf.b bVar = (xf.b) builder;
        bVar.h();
        bVar.f36022c = true;
        return bVar.f36021b > 0 ? bVar : xf.b.f36019d;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    public static x7 h(int i4, q7 q7Var, String str, int i10, Integer num) {
        boolean z2;
        vf.g gVar;
        w7 w7Var;
        Integer numA0;
        if (str != null) {
            List listG0 = sg.k.G0(str, new char[]{'.'}, 6);
            if (kotlin.jvm.internal.m.a(wf.m.n0(0, listG0), UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION)) {
                String str2 = (String) wf.m.n0(1, listG0);
                z2 = ((str2 == null || (numA0 = sg.r.a0(str2)) == null) ? 99 : numA0.intValue()) <= 12;
            }
        }
        if (z2) {
            gVar = new vf.g(Integer.valueOf(CommonGatewayClient.CODE_400), 5);
        } else {
            gVar = (q7Var == q7.f4674c || q7Var == q7.f4675d) ? new vf.g(448, 5) : new vf.g(512, 7);
        }
        int iIntValue = ((Number) gVar.f34445a).intValue();
        int iIntValue2 = ((Number) gVar.f34446b).intValue();
        if (i4 < 0) {
            i4 = 0;
        }
        int iMax = Math.max((iIntValue2 * i4) + iIntValue, num != null ? (num.intValue() * 6) / 10 : 0);
        if (iMax <= i10) {
            w7Var = w7.f5164a;
        } else {
            w7Var = iMax <= i10 * 2 ? w7.f5165b : w7.f5166c;
        }
        return new x7(w7Var, iMax, i10);
    }

    public static void i(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    public static void j(boolean z2, String str, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(ii.s(str, obj));
        }
    }

    public static void k(int i4, int i10) {
        String strS;
        if (i4 < 0 || i4 >= i10) {
            if (i4 < 0) {
                strS = ii.s("%s (%s) must not be negative", "index", Integer.valueOf(i4));
            } else {
                if (i10 < 0) {
                    StringBuilder sb2 = new StringBuilder(26);
                    sb2.append("negative size: ");
                    sb2.append(i10);
                    throw new IllegalArgumentException(sb2.toString());
                }
                strS = ii.s("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i4), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strS);
        }
    }

    public static void l(ListenableFuture listenableFuture, Object obj, String str) {
        if (listenableFuture == null) {
            throw new NullPointerException(ii.s(str, obj));
        }
    }

    public static void m(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void n(int i4, int i10) {
        if (i4 < 0 || i4 > i10) {
            throw new IndexOutOfBoundsException(e(i4, i10, "index"));
        }
    }

    public static void o(int i4, int i10, int i11) {
        String strE;
        if (i4 < 0 || i10 < i4 || i10 > i11) {
            if (i4 < 0 || i4 > i11) {
                strE = e(i4, i11, "start index");
            } else {
                strE = (i10 < 0 || i10 > i11) ? e(i10, i11, "end index") : ii.s("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strE);
        }
    }

    public static void p(String str, boolean z2) {
        if (!z2) {
            throw new IllegalStateException(str);
        }
    }

    public static int q(File root) {
        kotlin.jvm.internal.m.f(root, "root");
        File[] fileArrListFiles = new File(root, "mods").listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        int i4 = 0;
        for (File file : fileArrListFiles) {
            if (file.isFile() && hg.l.v(file).equalsIgnoreCase("jar")) {
                i4++;
            }
        }
        return i4;
    }

    public static xf.b r() {
        return new xf.b(10);
    }

    public static void s(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            bb.b bVar = (bb.b) obj;
            bb.i iVar = new bb.i(bVar);
            for (bb.u uVar : bVar.f2234b) {
                boolean z2 = bVar.f2237e == 0;
                bb.j jVar = new bb.j(uVar, !z2);
                if (!map.containsKey(jVar)) {
                    map.put(jVar, new HashSet());
                }
                Set set = (Set) map.get(jVar);
                if (!set.isEmpty() && z2) {
                    throw new IllegalArgumentException("Multiple components provide " + uVar + ".");
                }
                set.add(iVar);
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            for (bb.i iVar2 : (Set) it.next()) {
                for (bb.k kVar : iVar2.f2252a.f2235c) {
                    if (kVar.f2259c == 0) {
                        Set<bb.i> set2 = (Set) map.get(new bb.j(kVar.f2257a, kVar.f2258b == 2));
                        if (set2 != null) {
                            for (bb.i iVar3 : set2) {
                                iVar2.f2253b.add(iVar3);
                                iVar3.f2254c.add(iVar2);
                            }
                        }
                    }
                }
            }
        }
        HashSet<bb.i> hashSet = new HashSet();
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        for (bb.i iVar4 : hashSet) {
            if (iVar4.f2254c.isEmpty()) {
                hashSet2.add(iVar4);
            }
        }
        while (!hashSet2.isEmpty()) {
            bb.i iVar5 = (bb.i) hashSet2.iterator().next();
            hashSet2.remove(iVar5);
            i4++;
            for (bb.i iVar6 : iVar5.f2253b) {
                iVar6.f2254c.remove(iVar5);
                if (iVar6.f2254c.isEmpty()) {
                    hashSet2.add(iVar6);
                }
            }
        }
        if (i4 == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (bb.i iVar7 : hashSet) {
            if (!iVar7.f2254c.isEmpty() && !iVar7.f2253b.isEmpty()) {
                arrayList2.add(iVar7.f2252a);
            }
        }
        throw new bb.l("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()), 0);
    }

    public static final void t(g5.a connection) {
        kotlin.jvm.internal.m.f(connection, "connection");
        xf.b bVarR = r();
        g5.c cVarJ0 = connection.j0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cVarJ0.c0()) {
            try {
                bVarR.add(cVarJ0.S(0));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    t5.e(cVarJ0, th2);
                    throw th3;
                }
            }
        }
        t5.e(cVarJ0, null);
        ListIterator listIterator = g(bVarR).listIterator(0);
        while (true) {
            s1.q qVar = (s1.q) listIterator;
            if (!qVar.hasNext()) {
                return;
            }
            String str = (String) qVar.next();
            if (sg.r.Y(str, "room_fts_content_sync_", false)) {
                sj.f(connection, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static final long u(long j) {
        long j10 = (j << 1) + 1;
        tg.a.f33001b.getClass();
        int i4 = tg.b.f33005a;
        return j10;
    }

    public static final long v(long j) {
        tg.g gVar = tg.a.f33001b;
        long j10 = j << 1;
        int i4 = tg.b.f33005a;
        return j10;
    }

    public static int w(int i4) {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            Log.w("cf.th", "No cameras!");
            return -1;
        }
        boolean z2 = i4 >= 0;
        if (!z2) {
            i4 = 0;
            while (i4 < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i4, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i4++;
            }
        }
        if (i4 < numberOfCameras) {
            return i4;
        }
        return z2 ? -1 : 0;
    }

    public static final h1.f x() {
        h1.f fVar = f4944a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.CloudUpload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(19.35f, 10.04f);
        gVarG.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        gVarG.d(9.11f, 4.0f, 6.6f, 5.64f, 5.35f, 8.04f);
        gVarG.d(2.34f, 8.36f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10.91f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        gVarG.g(13.0f);
        gVarG.e(2.76f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.0f, -2.24f, 5.0f, -5.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        gVarG.c();
        gVarG.j(14.0f, 13.0f);
        gVarG.o(4.0f);
        gVarG.g(-4.0f);
        gVarG.o(-4.0f);
        gVarG.f(7.0f);
        gVarG.i(5.0f, -5.0f);
        gVarG.i(5.0f, 5.0f);
        gVarG.g(-3.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4944a = fVarB;
        return fVarB;
    }

    public static final ag.h y(androidx.room.m0 m0Var, boolean z2, cg.c cVar) {
        androidx.room.y0 y0Var = (androidx.room.y0) cVar.getContext().get(androidx.room.y0.f1765b);
        ag.h hVar = y0Var != null ? y0Var.f1766a : null;
        if (m0Var.inCompatibilityMode()) {
            if (hVar != null) {
                return m0Var.getQueryContext().plus(hVar);
            }
            return z2 ? m0Var.getTransactionContext$room_runtime() : m0Var.getQueryContext();
        }
        ag.h queryContext = m0Var.getQueryContext();
        if (hVar == null) {
            hVar = ag.i.f965a;
        }
        return queryContext.plus(hVar);
    }

    public static final h1.f z() {
        h1.f fVar = f4945b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Image", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(21.0f, 19.0f);
        gVar.n(5.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVar.f(5.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 0.9f, -2.0f, 2.0f);
        gVar.o(14.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVar.g(14.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.c();
        gVar.j(8.5f, 13.5f);
        gVar.i(2.5f, 3.01f);
        gVar.h(14.5f, 12.0f);
        gVar.i(4.5f, 6.0f);
        gVar.f(5.0f);
        gVar.i(3.5f, -4.5f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4945b = fVarB;
        return fVarB;
    }
}
