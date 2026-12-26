package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ba0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f6524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f6525f;

    public ba0(Looper looper, Looper looper2, bc1 bc1Var, fl0 fl0Var) {
        this.f6521b = bc1Var.r(looper, null);
        this.f6522c = bc1Var.r(looper2, null);
        this.f6524e = 0;
        this.f6525f = 0;
        this.f6523d = fl0Var;
    }

    public void a() {
        View view = (View) this.f6521b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((m.q1) this.f6523d) != null) {
                if (((m.q1) this.f6525f) == null) {
                    this.f6525f = new m.q1();
                }
                m.q1 q1Var = (m.q1) this.f6525f;
                q1Var.f27964a = null;
                q1Var.f27967d = false;
                q1Var.f27965b = null;
                q1Var.f27966c = false;
                Field field = e3.e0.f20544a;
                ColorStateList colorStateListC = e3.y.c(view);
                if (colorStateListC != null) {
                    q1Var.f27967d = true;
                    q1Var.f27964a = colorStateListC;
                }
                PorterDuff.Mode modeD = e3.y.d(view);
                if (modeD != null) {
                    q1Var.f27966c = true;
                    q1Var.f27965b = modeD;
                }
                if (q1Var.f27967d || q1Var.f27966c) {
                    m.o.c(background, q1Var, view.getDrawableState());
                    return;
                }
            }
            m.q1 q1Var2 = (m.q1) this.f6524e;
            if (q1Var2 != null) {
                m.o.c(background, q1Var2, view.getDrawableState());
                return;
            }
            m.q1 q1Var3 = (m.q1) this.f6523d;
            if (q1Var3 != null) {
                m.o.c(background, q1Var3, view.getDrawableState());
            }
        }
    }

    public ba0 b(hh.d descriptor) {
        byte b10;
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kh.b bVar = (kh.b) this.f6521b;
        lh.i iVarF = lh.f.f(descriptor, bVar);
        d1.g gVar = (d1.g) this.f6523d;
        com.google.android.gms.common.api.internal.j0 j0Var = (com.google.android.gms.common.api.internal.j0) gVar.f19306c;
        int i4 = j0Var.f6013b + 1;
        j0Var.f6013b = i4;
        Object[] objArr = (Object[]) j0Var.f6014c;
        if (i4 == objArr.length) {
            int i10 = i4 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i10);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
            j0Var.f6014c = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf((int[]) j0Var.f6015d, i10);
            kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(...)");
            j0Var.f6015d = iArrCopyOf;
        }
        ((Object[]) j0Var.f6014c)[i4] = descriptor;
        gVar.e(iVarF.f27847a);
        String str = (String) gVar.f19309f;
        int i11 = gVar.f19305b;
        while (true) {
            int iP = gVar.p(i11);
            b10 = 10;
            if (iP == -1) {
                gVar.f19305b = iP;
                break;
            }
            char cCharAt = str.charAt(iP);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                gVar.f19305b = iP;
                b10 = lh.f.b(cCharAt);
                break;
            }
            i11 = iP + 1;
        }
        if (b10 == 4) {
            d1.g.k(gVar, "Unexpected leading comma", 0, 6);
            throw null;
        }
        int iOrdinal = iVarF.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new ba0(bVar, iVarF, gVar, descriptor);
        }
        return (((lh.i) this.f6522c) == iVarF && bVar.f26080a.f12519b) ? this : new ba0(bVar, iVarF, gVar, descriptor);
    }

    /* JADX WARN: Code duplicated, block: B:99:0x01ef A[EDGE_INSN: B:99:0x01ef->B:100:0x01f0 BREAK  A[LOOP:0: B:83:0x0190->B:108:?]] */
    public int c(hh.d descriptor) {
        kh.b json = (kh.b) this.f6521b;
        ru0 ru0Var = json.f26080a;
        d1.g gVar = (d1.g) this.f6523d;
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        lh.i iVar = (lh.i) this.f6522c;
        int iOrdinal = iVar.ordinal();
        int i4 = 0;
        zC = false;
        boolean zC = false;
        int iIntValue = -1;
        if (iOrdinal == 0) {
            lh.e eVar = (lh.e) this.f6525f;
            ru0 ru0Var2 = (ru0) this.f6524e;
            boolean zC2 = gVar.C();
            if (gVar.b()) {
                ru0Var2.getClass();
                String name = gVar.d();
                gVar.e(':');
                kotlin.jvm.internal.m.f(descriptor, "<this>");
                kotlin.jvm.internal.m.f(json, "json");
                kotlin.jvm.internal.m.f(name, "name");
                ru0 ru0Var3 = json.f26080a;
                ru0Var3.getClass();
                lh.f.e(descriptor, json);
                int iD = descriptor.d(name);
                iIntValue = -3;
                if (iD == -3 && ru0Var3.f12520c) {
                    r8.i iVar2 = json.f26082c;
                    af.c0 c0Var = new af.c0(26, descriptor, json);
                    iVar2.getClass();
                    iVar2.getClass();
                    kotlin.jvm.internal.m.f(descriptor, "descriptor");
                    Map map = (Map) ((ConcurrentHashMap) iVar2.f31512a).get(descriptor);
                    lh.g gVar2 = lh.f.f27839a;
                    Object obj = map != null ? map.get(gVar2) : null;
                    Object objInvoke = obj != null ? obj : null;
                    if (objInvoke == null) {
                        objInvoke = c0Var.invoke();
                        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) iVar2.f31512a;
                        Object obj2 = concurrentHashMap.get(descriptor);
                        Object obj3 = obj2;
                        if (obj2 == null) {
                            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(descriptor, concurrentHashMap2);
                            obj3 = concurrentHashMap2;
                        }
                        ((Map) obj3).put(gVar2, objInvoke);
                    }
                    Integer num = (Integer) ((Map) objInvoke).get(name);
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                } else {
                    iIntValue = iD;
                }
                if (iIntValue == -3) {
                    gVar.j(a4.a.f('\'', "Encountered an unknown key '", name), sg.k.v0(((String) gVar.f19309f).subSequence(0, gVar.f19305b).toString(), 6, name), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
                if (eVar != null) {
                    jh.d dVar = eVar.f27837a;
                    if (iIntValue < 64) {
                        dVar.f25085c |= 1 << iIntValue;
                    } else {
                        int i10 = (iIntValue >>> 6) - 1;
                        long[] jArr = dVar.f25086d;
                        jArr[i10] = jArr[i10] | (1 << (iIntValue & 63));
                    }
                }
            } else if (!zC2) {
                if (eVar == null) {
                    iIntValue = -1;
                    break;
                }
                jh.d dVar2 = eVar.f27837a;
                androidx.room.i0 i0Var = dVar2.f25084b;
                hh.d dVar3 = dVar2.f25083a;
                int iE = dVar3.e();
                while (true) {
                    long j = dVar2.f25085c;
                    long j10 = -1;
                    if (j == -1) {
                        if (iE <= 64) {
                            iIntValue = -1;
                            break;
                        }
                        long[] jArr2 = dVar2.f25086d;
                        int length = jArr2.length;
                        loop1: while (true) {
                            if (i4 >= length) {
                                iIntValue = -1;
                                break;
                            }
                            int i11 = i4 + 1;
                            int i12 = i11 * 64;
                            long j11 = jArr2[i4];
                            while (true) {
                                if (j11 != j10) {
                                    int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j11);
                                    j11 |= 1 << iNumberOfTrailingZeros;
                                    iIntValue = iNumberOfTrailingZeros + i12;
                                    if (((Boolean) i0Var.invoke(dVar3, Integer.valueOf(iIntValue))).booleanValue()) {
                                        jArr2[i4] = j11;
                                        break;
                                    }
                                    j10 = -1;
                                } else {
                                    jArr2[i4] = j11;
                                    i4 = i11;
                                    j10 = -1;
                                }
                            }
                        }
                    } else {
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j);
                        dVar2.f25085c |= 1 << iNumberOfTrailingZeros2;
                        if (((Boolean) i0Var.invoke(dVar3, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                            iIntValue = iNumberOfTrailingZeros2;
                            break;
                        }
                    }
                }
            } else {
                ru0Var.getClass();
                lh.f.c(gVar, "object");
                throw null;
            }
        } else if (iOrdinal != 2) {
            boolean zC3 = gVar.C();
            if (gVar.b()) {
                int i13 = this.f6520a;
                if (i13 != -1 && !zC3) {
                    d1.g.k(gVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                iIntValue = i13 + 1;
                this.f6520a = iIntValue;
            } else if (zC3) {
                ru0Var.getClass();
                lh.f.c(gVar, "array");
                throw null;
            }
        } else {
            int i14 = this.f6520a;
            boolean z2 = i14 % 2 != 0;
            if (!z2) {
                gVar.e(':');
            } else if (i14 != -1) {
                zC = gVar.C();
            }
            if (gVar.b()) {
                if (z2) {
                    if (this.f6520a == -1) {
                        int i15 = gVar.f19305b;
                        if (zC) {
                            d1.g.k(gVar, "Unexpected leading comma", i15, 4);
                            throw null;
                        }
                    } else {
                        int i16 = gVar.f19305b;
                        if (!zC) {
                            d1.g.k(gVar, "Expected comma after the key-value pair", i16, 4);
                            throw null;
                        }
                    }
                }
                iIntValue = this.f6520a + 1;
                this.f6520a = iIntValue;
            } else if (zC) {
                ru0Var.getClass();
                lh.f.c(gVar, "object");
                throw null;
            }
        }
        if (iVar != lh.i.MAP) {
            com.google.android.gms.common.api.internal.j0 j0Var = (com.google.android.gms.common.api.internal.j0) gVar.f19306c;
            ((int[]) j0Var.f6015d)[j0Var.f6013b] = iIntValue;
        }
        return iIntValue;
    }

    public int d() {
        d1.g gVar = (d1.g) this.f6523d;
        long jF = gVar.f();
        int i4 = (int) jF;
        if (jF == i4) {
            return i4;
        }
        d1.g.k(gVar, "Failed to parse int for input '" + jF + '\'', 0, 6);
        throw null;
    }

    public int e(hh.d descriptor, int i4) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        return d();
    }

    public long f() {
        return ((d1.g) this.f6523d).f();
    }

    public long g(hh.d descriptor, int i4) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        return f();
    }

    public boolean h() {
        lh.e eVar = (lh.e) this.f6525f;
        if (!(eVar != null ? eVar.f27838b : false)) {
            d1.g gVar = (d1.g) this.f6523d;
            int iP = gVar.p(gVar.B());
            String str = (String) gVar.f19309f;
            int length = str.length() - iP;
            boolean z2 = false;
            if (length >= 4 && iP != -1) {
                for (int i4 = 0; i4 < 4; i4++) {
                    if ("null".charAt(i4) == str.charAt(iP + i4)) {
                    }
                }
                if (length <= 4 || lh.f.b(str.charAt(iP + 4)) != 0) {
                    z2 = true;
                    gVar.f19305b = iP + 4;
                }
            }
            if (!z2) {
                return true;
            }
        }
        return false;
    }

    public Object i(hh.d descriptor, int i4, fh.a deserializer, Object obj) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kotlin.jvm.internal.m.f(deserializer, "deserializer");
        if (deserializer.i().c() || h()) {
            return k(deserializer);
        }
        return null;
    }

    public Object j(hh.d descriptor, int i4, fh.a deserializer, Object obj) {
        com.google.android.gms.common.api.internal.j0 j0Var = (com.google.android.gms.common.api.internal.j0) ((d1.g) this.f6523d).f19306c;
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kotlin.jvm.internal.m.f(deserializer, "deserializer");
        boolean z2 = ((lh.i) this.f6522c) == lh.i.MAP && (i4 & 1) == 0;
        if (z2) {
            int[] iArr = (int[]) j0Var.f6015d;
            int i10 = j0Var.f6013b;
            if (iArr[i10] == -2) {
                ((Object[]) j0Var.f6014c)[i10] = lh.g.f27840a;
            }
        }
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kotlin.jvm.internal.m.f(deserializer, "deserializer");
        Object objK = k(deserializer);
        if (z2) {
            int[] iArr2 = (int[]) j0Var.f6015d;
            int i11 = j0Var.f6013b;
            if (iArr2[i11] != -2) {
                int i12 = i11 + 1;
                j0Var.f6013b = i12;
                Object[] objArr = (Object[]) j0Var.f6014c;
                if (i12 == objArr.length) {
                    int i13 = i12 * 2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i13);
                    kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
                    j0Var.f6014c = objArrCopyOf;
                    int[] iArrCopyOf = Arrays.copyOf((int[]) j0Var.f6015d, i13);
                    kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(...)");
                    j0Var.f6015d = iArrCopyOf;
                }
            }
            Object[] objArr2 = (Object[]) j0Var.f6014c;
            int i14 = j0Var.f6013b;
            objArr2[i14] = objK;
            ((int[]) j0Var.f6015d)[i14] = -2;
        }
        return objK;
    }

    public Object k(fh.a deserializer) {
        kotlin.jvm.internal.m.f(deserializer, "deserializer");
        try {
            return deserializer.a(this);
        } catch (fh.b e10) {
            String message = e10.getMessage();
            kotlin.jvm.internal.m.c(message);
            if (sg.k.e0(message, "at path", false)) {
                throw e10;
            }
            throw new fh.b(e10.f21782a, e10.getMessage() + " at path: " + ((com.google.android.gms.common.api.internal.j0) ((d1.g) this.f6523d).f19306c).m(), e10);
        }
    }

    public String l() {
        d1.g gVar = (d1.g) this.f6523d;
        ((ru0) this.f6524e).getClass();
        return gVar.g();
    }

    public String m(hh.d descriptor, int i4) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        return l();
    }

    public void n(hh.d descriptor) {
        d1.g gVar = (d1.g) this.f6523d;
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        ru0 ru0Var = ((kh.b) this.f6521b).f26080a;
        ru0Var.getClass();
        if (gVar.C()) {
            ru0Var.getClass();
            lh.f.c(gVar, "");
            throw null;
        }
        gVar.e(((lh.i) this.f6522c).f27848b);
        com.google.android.gms.common.api.internal.j0 j0Var = (com.google.android.gms.common.api.internal.j0) gVar.f19306c;
        int i4 = j0Var.f6013b;
        int[] iArr = (int[]) j0Var.f6015d;
        if (iArr[i4] == -2) {
            iArr[i4] = -1;
            j0Var.f6013b = i4 - 1;
        }
        int i10 = j0Var.f6013b;
        if (i10 != -1) {
            j0Var.f6013b = i10 - 1;
        }
    }

    public void o(AttributeSet attributeSet, int i4) {
        ColorStateList colorStateListF;
        View view = (View) this.f6521b;
        Context context = view.getContext();
        int[] iArr = i.a.f23528s;
        k9.e eVarN = k9.e.n(context, attributeSet, iArr, i4);
        TypedArray typedArray = (TypedArray) eVarN.f25507c;
        View view2 = (View) this.f6521b;
        e3.e0.c(view2, view2.getContext(), iArr, attributeSet, (TypedArray) eVarN.f25507c, i4);
        try {
            if (typedArray.hasValue(0)) {
                this.f6520a = typedArray.getResourceId(0, -1);
                m.o oVar = (m.o) this.f6522c;
                Context context2 = view.getContext();
                int i10 = this.f6520a;
                synchronized (oVar) {
                    colorStateListF = oVar.f27941a.f(context2, i10);
                }
                if (colorStateListF != null) {
                    q(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                e3.y.e(view, eVarN.g(1));
            }
            if (typedArray.hasValue(2)) {
                e3.y.f(view, m.k0.b(typedArray.getInt(2, -1), null));
            }
            eVarN.q();
        } catch (Throwable th2) {
            eVarN.q();
            throw th2;
        }
    }

    public void p(int i4) {
        ColorStateList colorStateListF;
        this.f6520a = i4;
        m.o oVar = (m.o) this.f6522c;
        if (oVar != null) {
            Context context = ((View) this.f6521b).getContext();
            synchronized (oVar) {
                colorStateListF = oVar.f27941a.f(context, i4);
            }
        } else {
            colorStateListF = null;
        }
        q(colorStateListF);
        a();
    }

    public void q(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((m.q1) this.f6523d) == null) {
                this.f6523d = new m.q1();
            }
            m.q1 q1Var = (m.q1) this.f6523d;
            q1Var.f27964a = colorStateList;
            q1Var.f27967d = true;
        } else {
            this.f6523d = null;
        }
        a();
    }

    public void r(ColorStateList colorStateList) {
        if (((m.q1) this.f6524e) == null) {
            this.f6524e = new m.q1();
        }
        m.q1 q1Var = (m.q1) this.f6524e;
        q1Var.f27964a = colorStateList;
        q1Var.f27967d = true;
        a();
    }

    public void s(PorterDuff.Mode mode) {
        if (((m.q1) this.f6524e) == null) {
            this.f6524e = new m.q1();
        }
        m.q1 q1Var = (m.q1) this.f6524e;
        q1Var.f27965b = mode;
        q1Var.f27966c = true;
        a();
    }

    public void t(int i4) {
        iz.N(i4 >= 0);
        this.f6520a = i4;
        v(i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r8 < r1.f8971b) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void u(long r8, com.google.android.gms.internal.ads.bn0 r10) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f6524e
            java.util.PriorityQueue r0 = (java.util.PriorityQueue) r0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r3 == 0) goto L9b
            int r1 = r7.f6520a
            if (r1 == 0) goto L9c
            r2 = -1
            if (r1 == r2) goto L2c
            int r1 = r0.size()
            int r3 = r7.f6520a
            if (r1 < r3) goto L2c
            java.lang.Object r1 = r0.peek()
            com.google.android.gms.internal.ads.ia1 r1 = (com.google.android.gms.internal.ads.ia1) r1
            java.lang.String r3 = com.google.android.gms.internal.ads.zr0.f15760a
            long r3 = r1.f8971b
            int r1 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r1 >= 0) goto L2c
            goto L9c
        L2c:
            java.lang.Object r1 = r7.f6522c
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L3c
            com.google.android.gms.internal.ads.bn0 r1 = new com.google.android.gms.internal.ads.bn0
            r1.<init>()
            goto L42
        L3c:
            java.lang.Object r1 = r1.pop()
            com.google.android.gms.internal.ads.bn0 r1 = (com.google.android.gms.internal.ads.bn0) r1
        L42:
            int r3 = r10.B()
            r1.y(r3)
            byte[] r3 = r10.f6617a
            int r10 = r10.f6618b
            byte[] r4 = r1.f6617a
            r5 = 0
            int r6 = r1.B()
            java.lang.System.arraycopy(r3, r10, r4, r5, r6)
            java.lang.Object r10 = r7.f6525f
            com.google.android.gms.internal.ads.ia1 r10 = (com.google.android.gms.internal.ads.ia1) r10
            if (r10 == 0) goto L6a
            long r3 = r10.f8971b
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 == 0) goto L64
            goto L6a
        L64:
            java.util.ArrayList r8 = r10.f8970a
            r8.add(r1)
            return
        L6a:
            java.lang.Object r10 = r7.f6523d
            java.util.ArrayDeque r10 = (java.util.ArrayDeque) r10
            boolean r3 = r10.isEmpty()
            if (r3 == 0) goto L7a
            com.google.android.gms.internal.ads.ia1 r10 = new com.google.android.gms.internal.ads.ia1
            r10.<init>()
            goto L80
        L7a:
            java.lang.Object r10 = r10.pop()
            com.google.android.gms.internal.ads.ia1 r10 = (com.google.android.gms.internal.ads.ia1) r10
        L80:
            java.util.ArrayList r3 = r10.f8970a
            boolean r4 = r3.isEmpty()
            com.google.android.gms.internal.ads.iz.N(r4)
            r10.f8971b = r8
            r3.add(r1)
            r0.add(r10)
            r7.f6525f = r10
            int r8 = r7.f6520a
            if (r8 == r2) goto L9a
            r7.v(r8)
        L9a:
            return
        L9b:
            r8 = r1
        L9c:
            java.lang.Object r0 = r7.f6521b
            com.google.android.gms.internal.ads.xa1 r0 = (com.google.android.gms.internal.ads.xa1) r0
            r0.c(r8, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.ba0.u(long, com.google.android.gms.internal.ads.bn0):void");
    }

    public void v(int i4) {
        ArrayList arrayList;
        while (true) {
            PriorityQueue priorityQueue = (PriorityQueue) this.f6524e;
            if (priorityQueue.size() <= i4) {
                return;
            }
            ia1 ia1Var = (ia1) priorityQueue.poll();
            String str = zr0.f15760a;
            int i10 = 0;
            while (true) {
                arrayList = ia1Var.f8970a;
                if (i10 >= arrayList.size()) {
                    break;
                }
                ((xa1) this.f6521b).c(ia1Var.f8971b, (bn0) arrayList.get(i10));
                ((ArrayDeque) this.f6522c).push((bn0) arrayList.get(i10));
                i10++;
            }
            arrayList.clear();
            ia1 ia1Var2 = (ia1) this.f6525f;
            if (ia1Var2 != null && ia1Var2.f8971b == ia1Var.f8971b) {
                this.f6525f = null;
            }
            ((ArrayDeque) this.f6523d).push(ia1Var);
        }
    }

    public void w(Object obj) {
        Object obj2 = this.f6524e;
        this.f6524e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        fl0 fl0Var = (fl0) this.f6523d;
        fl0Var.getClass();
        int iIntValue = ((Integer) obj).intValue();
        wu1 wu1Var = (wu1) fl0Var.f8039b;
        wu1Var.Q1();
        Handler handler = wu1Var.H.C.f6314a;
        xp0 xp0VarI = aq0.i();
        xp0VarI.f14615a = handler.obtainMessage(40, iIntValue, 0);
        xp0VarI.a();
        en1 en1Var = new en1(iIntValue);
        zg0 zg0Var = wu1Var.I;
        zg0Var.c(21, en1Var);
        zg0Var.d();
    }

    public ba0(xa1 xa1Var) {
        this.f6521b = xa1Var;
        this.f6522c = new ArrayDeque();
        this.f6523d = new ArrayDeque();
        this.f6524e = new PriorityQueue();
        this.f6520a = -1;
    }

    public ba0(kh.b bVar, lh.i iVar, d1.g gVar, hh.d descriptor) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        this.f6521b = bVar;
        this.f6522c = iVar;
        this.f6523d = gVar;
        this.f6520a = -1;
        ru0 ru0Var = bVar.f26080a;
        this.f6524e = ru0Var;
        this.f6525f = ru0Var.f12519b ? null : new lh.e(descriptor);
    }

    public ba0(View view) {
        m.o oVar;
        this.f6520a = -1;
        this.f6521b = view;
        PorterDuff.Mode mode = m.o.f27939b;
        synchronized (m.o.class) {
            try {
                if (m.o.f27940c == null) {
                    m.o.b();
                }
                oVar = m.o.f27940c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f6522c = oVar;
    }
}
