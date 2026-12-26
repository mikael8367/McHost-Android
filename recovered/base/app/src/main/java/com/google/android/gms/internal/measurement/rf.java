package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.android.gms.internal.ads.vy1;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class rf implements kg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rf f17613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UUID f17614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Thread f17617e;

    public rf(String str, rf rfVar, jg jgVar) {
        str.getClass();
        this.f17616d = str;
        this.f17613a = rfVar;
        this.f17614b = rfVar.f17614b;
        this.f17615c = rfVar.f17615c;
        this.f17617e = Thread.currentThread();
    }

    public static String k(UUID uuid) {
        return "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        jg jgVarC = wf.c();
        kg kgVar = jgVarC.f17371b;
        String str = this.f17616d;
        if (kgVar == null) {
            throw new vy1(a4.a.j(new StringBuilder(String.valueOf(str).length() + 101), "Tried to end [", str, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."));
        }
        if (this == kgVar) {
            wf.b(jgVarC, ((rf) kgVar).f17613a);
            this.f17617e = null;
            return;
        }
        String str2 = ((rf) kgVar).f17616d;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 79 + String.valueOf(str2).length() + 1);
        a4.a.u(sb2, "Tried to end span ", str, ", but that span is not the current span. The current span is ", str2);
        sb2.append(".");
        throw new vy1(sb2.toString());
    }

    /* JADX WARN: Code duplicated, block: B:140:0x021a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:76:0x0219  */
    public final String toString() {
        int i4;
        int i10;
        com.google.android.gms.internal.ads.y0 y0Var;
        Iterator it;
        hg hgVar;
        int i11;
        AtomicReference atomicReference = wf.f17763a;
        rf rfVar = this;
        int i12 = 0;
        int length = 0;
        while (rfVar != null) {
            i12++;
            length += rfVar.f17616d.length();
            rfVar = rfVar.f17613a;
            if (rfVar != null) {
                length += 4;
            }
        }
        if (i12 > 250) {
            String[] strArr = new String[i12];
            rf rfVar2 = this;
            for (int i13 = i12 - 1; i13 >= 0; i13--) {
                strArr[i13] = rfVar2.f17616d;
                rfVar2 = rfVar2.f17613a;
            }
            com.google.android.gms.common.api.internal.j0 j0Var = new com.google.android.gms.common.api.internal.j0(4);
            int i14 = 1;
            com.google.android.gms.internal.play_billing.f0 it2 = (i12 != 0 ? i12 != 1 ? la.i.j((Object[]) strArr.clone(), i12) : new la.a0(strArr[0]) : la.y.F).iterator();
            int i15 = 0;
            while (it2.hasNext()) {
                j0Var.o(it2.next(), Integer.valueOf(i15));
                i15++;
            }
            la.x xVarD = j0Var.d(true);
            int i16 = xVarD.f26599f;
            int i17 = i12 >> 2;
            if (i16 > i17) {
                y0Var = null;
            } else {
                int i18 = i12 + 1;
                int[] iArr = new int[i18];
                for (int i19 = 0; i19 < i12; i19++) {
                    iArr[i19] = ((Integer) xVarD.get(strArr[i19])).intValue();
                }
                iArr[i12] = i16;
                b4.t tVar = new b4.t(iArr);
                int i20 = 0;
                while (true) {
                    int i21 = -1;
                    if (i20 >= i18) {
                        break;
                    }
                    tVar.f1987d += i14;
                    int i22 = iArr[i20];
                    while (true) {
                        ig igVar = null;
                        while (true) {
                            if (tVar.f1987d <= 0) {
                                i11 = i14;
                                break;
                            }
                            if (tVar.f1986c == 0) {
                                break;
                            }
                            i11 = i14;
                            int i23 = ((ig) ((ig) tVar.f1990g).f17341d.get(Integer.valueOf(iArr[tVar.f1985b]))).f17338a;
                            int i24 = tVar.f1986c;
                            if (iArr[i23 + i24] == i22) {
                                if (igVar != null) {
                                    igVar.f17340c = (ig) tVar.f1990g;
                                }
                                tVar.f1986c = i24 + 1;
                                tVar.c();
                                break;
                            }
                            ig igVar2 = (ig) ((ig) tVar.f1990g).f17341d.get(Integer.valueOf(iArr[tVar.f1985b]));
                            int i25 = igVar2.f17338a;
                            int i26 = i21;
                            ig igVar3 = new ig(i25, (tVar.f1986c + i25) - 1);
                            ((ig) tVar.f1990g).f17341d.put(Integer.valueOf(iArr[tVar.f1985b]), igVar3);
                            int i27 = igVar3.f17339b + 1;
                            Integer numValueOf = Integer.valueOf(iArr[i27]);
                            HashMap map = igVar3.f17341d;
                            map.put(numValueOf, igVar2);
                            igVar2.f17338a = i27;
                            if (igVar != null) {
                                igVar.f17340c = igVar3;
                            }
                            map.put(Integer.valueOf(i22), new ig(i20, 1073741824));
                            tVar.f1987d--;
                            tVar.d();
                            igVar = igVar3;
                            i14 = i11;
                            i21 = i26;
                        }
                        HashMap map2 = ((ig) tVar.f1990g).f17341d;
                        i11 = i14;
                        Integer numValueOf2 = Integer.valueOf(i22);
                        if (map2.containsKey(numValueOf2)) {
                            if (igVar != null) {
                                igVar.f17340c = (ig) tVar.f1990g;
                            }
                            tVar.f1985b = i20;
                            tVar.f1986c++;
                            tVar.c();
                            break;
                        }
                        ((ig) tVar.f1990g).f17341d.put(numValueOf2, new ig(i20, 1073741824));
                        if (igVar != null) {
                            igVar.f17340c = (ig) tVar.f1990g;
                        }
                        tVar.f1987d += i21;
                        tVar.d();
                        i14 = i11;
                    }
                    i20++;
                    i14 = i11;
                }
                int i28 = i14;
                ArrayDeque arrayDeque = new ArrayDeque();
                ig igVar4 = (ig) tVar.f1989f;
                hg hgVar2 = new hg(igVar4, 0, -1, -1);
                arrayDeque.push(hgVar2);
                while (!arrayDeque.isEmpty()) {
                    hg hgVar3 = (hg) arrayDeque.pop();
                    Iterator it3 = hgVar3.f17291d.f17341d.values().iterator();
                    while (it3.hasNext()) {
                        ig igVar5 = (ig) it3.next();
                        int i29 = hgVar3.f17289b;
                        int i30 = hgVar3.f17290c;
                        int i31 = igVar5.f17338a;
                        ig igVar6 = igVar4;
                        int i32 = igVar5.f17339b;
                        if (tVar.g(i29, i30, i31, i32)) {
                            it = it3;
                        } else {
                            if (igVar5.f17341d.isEmpty()) {
                                int i33 = igVar5.f17338a;
                                it = it3;
                                if (tVar.g(i29, i30, i33, (i33 + i30) - i29)) {
                                }
                                if (hgVar2.f17288a < hgVar.f17288a) {
                                    hgVar2 = hgVar;
                                }
                                arrayDeque.push(hgVar);
                                igVar4 = igVar6;
                                it3 = it;
                                i28 = 1;
                            } else {
                                it = it3;
                            }
                            hgVar = new hg(igVar5, i28, igVar5.f17338a, i32);
                            if (hgVar2.f17288a < hgVar.f17288a) {
                                hgVar2 = hgVar;
                            }
                            arrayDeque.push(hgVar);
                            igVar4 = igVar6;
                            it3 = it;
                            i28 = 1;
                        }
                        hgVar = new hg(igVar5, hgVar3.f17288a + i28, i29, i30);
                        if (hgVar2.f17288a < hgVar.f17288a) {
                            hgVar2 = hgVar;
                        }
                        arrayDeque.push(hgVar);
                        igVar4 = igVar6;
                        it3 = it;
                        i28 = 1;
                    }
                    i28 = 1;
                }
                int iMin = Math.min(iArr.length, hgVar2.f17290c + 1);
                int i34 = 0;
                loop9: while (true) {
                    i4 = hgVar2.f17289b;
                    i10 = iMin - i4;
                    igVar4 = (ig) igVar4.f17341d.get(Integer.valueOf(iArr[(i34 % i10) + i4]));
                    if (igVar4 == null) {
                        break;
                    }
                    for (int i35 = igVar4.f17338a; i35 < igVar4.f17339b + 1 && i35 < iArr.length; i35++) {
                        if (iArr[(i34 % i10) + i4] != iArr[i35]) {
                            break loop9;
                        }
                        i34++;
                    }
                }
                int i36 = i34 / i10;
                com.google.android.gms.internal.ads.y0 y0Var2 = new com.google.android.gms.internal.ads.y0(i4, iMin, i36, false);
                if (i10 * i36 < i17) {
                    y0Var = null;
                } else {
                    y0Var = y0Var2;
                }
            }
            String strConcat = "";
            if (y0Var != null) {
                int i37 = y0Var.f14685a;
                String strConcat2 = i37 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i37))).concat(" -> ") : "";
                int i38 = y0Var.f14686b;
                int i39 = y0Var.f14687c;
                int i40 = ((i38 - i37) * i39) + i37;
                strConcat = i40 < i12 ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i40, i12)))) : "";
                String strJoin = TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i37, i38));
                Locale locale = Locale.US;
                strConcat = strConcat2 + "{" + strJoin + "}x" + i39 + strConcat;
            }
            if (!strConcat.isEmpty()) {
                return strConcat;
            }
        }
        char[] cArr = new char[length];
        rf rfVar3 = this;
        while (rfVar3 != null) {
            String str = rfVar3.f17616d;
            length -= str.length();
            str.getChars(0, str.length(), cArr, length);
            rfVar3 = rfVar3.f17613a;
            if (rfVar3 != null) {
                length -= 4;
                " -> ".getChars(0, 4, cArr, length);
            }
        }
        return new String(cArr);
    }

    public rf(String str, UUID uuid, String str2, jg jgVar) {
        str.getClass();
        this.f17616d = str;
        this.f17613a = null;
        this.f17614b = uuid;
        this.f17615c = str2;
        jgVar.getClass();
        this.f17617e = Thread.currentThread();
    }
}
