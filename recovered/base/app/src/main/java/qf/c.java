package qf;

import android.content.Context;
import com.fatfrog.mchost.R;
import java.time.ZoneId;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f30551a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f30552b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Context f30553c;

    public static String b(Object[] objArr, int i4, String fallback) {
        Object objI;
        kotlin.jvm.internal.m.f(fallback, "fallback");
        try {
            String strF = f(i4, fallback);
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objI = String.format(strF, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        if (vf.i.b(objI) != null) {
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr.length);
            objI = String.format(fallback, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
        }
        return (String) objI;
    }

    public static String c(int i4, int i10, String str, Object... objArr) {
        Object objI;
        try {
            Context context = f30553c;
            kotlin.jvm.internal.m.c(context);
            objI = context.getResources().getQuantityString(i4, i10, Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        if (vf.i.b(objI) != null) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objI = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        }
        return (String) objI;
    }

    public static r5 d(String str) {
        Object objI;
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        kotlin.jvm.internal.m.e(zoneIdSystemDefault, "systemDefault(...)");
        try {
            if (str == null) {
                str = "{}";
            }
            objI = new JSONObject(str);
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        Object jSONObject = new JSONObject();
        if (objI instanceof vf.h) {
            objI = jSONObject;
        }
        return new r5((JSONObject) objI, zoneIdSystemDefault);
    }

    public static String f(int i4, String fallback) {
        Object objI;
        kotlin.jvm.internal.m.f(fallback, "fallback");
        Context context = f30553c;
        if (context == null) {
            return fallback;
        }
        try {
            objI = context.getString(i4);
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        String str = (String) objI;
        return str == null ? fallback : str;
    }

    public static String g(a phase) {
        Object objI;
        Object objI2;
        kotlin.jvm.internal.m.f(phase, "phase");
        int iOrdinal = phase.ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            Context context = f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.adw_verifying);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                String str = (String) (objI instanceof vf.h ? null : objI);
                if (str != null) {
                    return str;
                }
            }
            return "Verifying the ad. The address for playing over the internet will be here in a moment…";
        }
        if (iOrdinal != 2) {
            throw new bb.m(false);
        }
        Context context2 = f30553c;
        if (context2 != null) {
            try {
                objI2 = context2.getString(R.string.adw_failed);
            } catch (Throwable th3) {
                objI2 = cf.n5.i(th3);
            }
            String str2 = (String) (objI2 instanceof vf.h ? null : objI2);
            if (str2 != null) {
                return str2;
            }
        }
        return "The ad could not be verified, so there is no address for playing over the internet. Try the ad again, or play at home over Wi-Fi. Otherwise the server will save and stop by itself in a few minutes.";
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x017d -> B:52:0x0184). Please report as a decompilation issue!!! */
    public Object a(ug.h0 h0Var, long j, kg.a aVar, kg.a aVar2, kg.a aVar3, kg.c cVar, df.c0 c0Var, cg.c cVar2) {
        b bVar;
        ug.h0 h0Var2;
        kg.a aVar4;
        kg.a aVar5;
        kg.c cVar3;
        kg.e eVar;
        b bVar2;
        long jLongValue;
        a aVar6;
        Boolean bool;
        long j10;
        kg.a aVar7;
        b bVar3;
        kg.e eVar2;
        kg.c cVar4;
        long j11;
        Boolean bool2;
        a aVar8;
        bg.a aVar9;
        ug.h0 h0Var3;
        kg.a aVar10;
        kg.a aVar11;
        kg.a aVar12;
        a aVar13;
        long j12;
        long j13;
        if (cVar2 instanceof b) {
            bVar = (b) cVar2;
            int i4 = bVar.I;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.I = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar2);
            }
        } else {
            bVar = new b(this, cVar2);
        }
        Object obj = bVar.G;
        bg.a aVar14 = bg.a.f2840a;
        int i10 = bVar.I;
        if (i10 == 0) {
            cf.n5.y(obj);
            h0Var2 = h0Var;
            aVar4 = aVar2;
            aVar5 = aVar3;
            cVar3 = cVar;
            eVar = c0Var;
            bVar2 = bVar;
            jLongValue = ((Number) aVar3.invoke()).longValue();
            aVar6 = null;
            bool = null;
            j10 = j;
            aVar7 = aVar;
            if (bool == null || !h0Var2.isCompleted()) {
                b bVar4 = bVar2;
                cVar4 = cVar3;
                long j14 = jLongValue;
                eVar2 = eVar;
                bVar3 = bVar4;
                j11 = j14;
            } else {
                bVar2.f30519a = h0Var2;
                bVar2.f30520b = aVar7;
                bVar2.f30521c = aVar4;
                bVar2.f30522d = aVar5;
                bVar2.f30523e = cVar3;
                bVar2.f30524f = eVar;
                bVar2.C = null;
                bVar2.D = aVar6;
                bVar2.E = j10;
                bVar2.F = jLongValue;
                bVar2.I = 1;
                Object objAwait = h0Var2.await(bVar2);
                if (objAwait == aVar14) {
                    return aVar14;
                }
                h0Var3 = h0Var2;
                obj = objAwait;
                a aVar15 = aVar6;
                aVar10 = aVar7;
                bVar = bVar2;
                cVar4 = cVar3;
                aVar13 = aVar15;
                long j15 = jLongValue;
                aVar11 = aVar4;
                aVar12 = aVar5;
                j12 = j10;
                j13 = j15;
                ug.h0 h0Var4 = h0Var3;
                bool = (Boolean) obj;
                h0Var2 = h0Var4;
                kg.a aVar16 = aVar11;
                bVar3 = bVar;
                aVar7 = aVar10;
                aVar6 = aVar13;
                kg.a aVar17 = aVar12;
                eVar2 = eVar;
                j11 = j13;
                j10 = j12;
                aVar5 = aVar17;
                aVar4 = aVar16;
            }
            bool2 = Boolean.TRUE;
            if (kotlin.jvm.internal.m.a(bool, bool2)) {
            }
            cVar4.invoke(a.f30489a);
            return bool2;
        }
        if (i10 == 1) {
            j13 = bVar.F;
            j12 = bVar.E;
            aVar13 = bVar.D;
            eVar = bVar.f30524f;
            cVar4 = bVar.f30523e;
            aVar12 = bVar.f30522d;
            aVar11 = bVar.f30521c;
            aVar10 = bVar.f30520b;
            h0Var3 = bVar.f30519a;
            cf.n5.y(obj);
            ug.h0 h0Var5 = h0Var3;
            bool = (Boolean) obj;
            h0Var2 = h0Var5;
            kg.a aVar18 = aVar11;
            bVar3 = bVar;
            aVar7 = aVar10;
            aVar6 = aVar13;
            kg.a aVar19 = aVar12;
            eVar2 = eVar;
            j11 = j13;
            j10 = j12;
            aVar5 = aVar19;
            aVar4 = aVar18;
            bool2 = Boolean.TRUE;
            if (!kotlin.jvm.internal.m.a(bool, bool2) || ((Boolean) aVar7.invoke()).booleanValue()) {
                cVar4.invoke(a.f30489a);
                return bool2;
            }
            long jLongValue2 = ((Number) aVar5.invoke()).longValue() - j11;
            if (jLongValue2 >= j10 || !((Boolean) aVar4.invoke()).booleanValue()) {
                return Boolean.FALSE;
            }
            if (kotlin.jvm.internal.m.a(bool, bool2)) {
                aVar8 = a.f30489a;
            } else {
                aVar8 = (kotlin.jvm.internal.m.a(bool, Boolean.FALSE) || jLongValue2 >= 60000) ? a.f30491c : a.f30490b;
            }
            if (aVar8 != aVar6) {
                cVar4.invoke(aVar8);
                aVar6 = aVar8;
            }
            bg.a aVar20 = aVar14;
            Long l10 = new Long(1000L);
            bVar3.f30519a = h0Var2;
            bVar3.f30520b = aVar7;
            bVar3.f30521c = aVar4;
            bVar3.f30522d = aVar5;
            bVar3.f30523e = cVar4;
            bVar3.f30524f = eVar2;
            bVar3.C = bool;
            bVar3.D = aVar6;
            bVar3.E = j10;
            bVar3.F = j11;
            bVar3.I = 2;
            Object objInvoke = eVar2.invoke(l10, bVar3);
            aVar9 = aVar20;
            if (objInvoke == aVar9) {
                return aVar9;
            }
            long j16 = j11;
            cVar3 = cVar4;
            eVar = eVar2;
            bVar2 = bVar3;
            jLongValue = j16;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j17 = bVar.F;
            long j18 = bVar.E;
            a aVar21 = bVar.D;
            Boolean bool3 = bVar.C;
            kg.e eVar3 = bVar.f30524f;
            kg.c cVar5 = bVar.f30523e;
            kg.a aVar22 = bVar.f30522d;
            kg.a aVar23 = bVar.f30521c;
            kg.a aVar24 = bVar.f30520b;
            ug.h0 h0Var6 = bVar.f30519a;
            cf.n5.y(obj);
            h0Var2 = h0Var6;
            aVar5 = aVar22;
            aVar9 = aVar14;
            bVar2 = bVar;
            aVar7 = aVar24;
            aVar4 = aVar23;
            aVar6 = aVar21;
            j10 = j18;
            bool = bool3;
            jLongValue = j17;
            eVar = eVar3;
            cVar3 = cVar5;
        }
        aVar14 = aVar9;
        if (bool == null) {
        }
        b bVar5 = bVar2;
        cVar4 = cVar3;
        long j19 = jLongValue;
        eVar2 = eVar;
        bVar3 = bVar5;
        j11 = j19;
        bool2 = Boolean.TRUE;
        if (kotlin.jvm.internal.m.a(bool, bool2)) {
        }
        cVar4.invoke(a.f30489a);
        return bool2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088 A[PHI: r8 r9 r12
      0x0088: PHI (r8v4 boolean) = (r8v0 boolean), (r8v2 boolean), (r8v9 boolean) binds: [B:22:0x0059, B:31:0x0085, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r9v2 boolean) = (r9v0 boolean), (r9v1 boolean), (r9v5 boolean) binds: [B:22:0x0059, B:31:0x0085, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r12v2 kg.c) = (r12v6 kg.c), (r12v7 kg.c), (r12v5 kg.c) binds: [B:22:0x0059, B:31:0x0085, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
    
        if (r12.invoke(r0) == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Enum e(boolean r8, boolean r9, af.i1 r10, af.i1 r11, df.q2 r12, cg.c r13) {
        /*
            r7 = this;
            boolean r0 = r13 instanceof qf.s4
            if (r0 == 0) goto L13
            r0 = r13
            qf.s4 r0 = (qf.s4) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            qf.s4 r0 = new qf.s4
            r0.<init>(r7, r13)
        L18:
            java.lang.Object r13 = r0.f31008e
            bg.a r1 = bg.a.f2840a
            int r2 = r0.C
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L51
            if (r2 == r5) goto L45
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            cf.n5.y(r13)
            goto L99
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            boolean r8 = r0.f31005b
            boolean r9 = r0.f31004a
            kg.c r10 = r0.f31007d
            cf.n5.y(r13)
            r12 = r9
            r9 = r8
            r8 = r12
            r12 = r10
            goto L88
        L45:
            boolean r9 = r0.f31005b
            boolean r8 = r0.f31004a
            kg.c r12 = r0.f31007d
            af.i1 r11 = r0.f31006c
            cf.n5.y(r13)
            goto L6c
        L51:
            cf.n5.y(r13)
            if (r8 != 0) goto L59
            qf.r4 r8 = qf.r4.f30990c
            return r8
        L59:
            if (r9 == 0) goto L88
            r0.f31006c = r11
            r0.f31007d = r12
            r0.f31004a = r8
            r0.f31005b = r9
            r0.C = r5
            java.lang.Object r13 = r10.invoke(r0)
            if (r13 != r1) goto L6c
            goto L98
        L6c:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r10 = r13.booleanValue()
            if (r10 != 0) goto L77
            qf.r4 r8 = qf.r4.f30989b
            return r8
        L77:
            r0.f31006c = r6
            r0.f31007d = r12
            r0.f31004a = r8
            r0.f31005b = r9
            r0.C = r4
            java.lang.Object r10 = r11.invoke(r0)
            if (r10 != r1) goto L88
            goto L98
        L88:
            r0.f31006c = r6
            r0.f31007d = r6
            r0.f31004a = r8
            r0.f31005b = r9
            r0.C = r3
            java.lang.Object r8 = r12.invoke(r0)
            if (r8 != r1) goto L99
        L98:
            return r1
        L99:
            qf.r4 r8 = qf.r4.f30988a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.c.e(boolean, boolean, af.i1, af.i1, df.q2, cg.c):java.lang.Enum");
    }
}
