package i2;

import a2.b0;
import a2.p;
import a2.s;
import a2.u;
import a2.v;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import b2.i;
import b4.a0;
import b4.j;
import bf.e3;
import bf.x0;
import cf.g1;
import cf.pc;
import com.unity3d.services.UnityAdsConstants;
import d0.s1;
import d1.h0;
import d1.k0;
import d1.l0;
import d1.o0;
import f2.d0;
import f2.e0;
import f2.o;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import kotlin.jvm.internal.m;
import l0.h2;
import l2.q;
import l2.r;
import m2.n;
import sg.k;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p {
    public final d C;
    public final CharSequence D;
    public final i E;
    public x0 F;
    public final boolean G;
    public final int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f23603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f23604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f23605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f2.h f23606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m2.b f23607f;

    /* JADX WARN: Code duplicated, block: B:11:0x005f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:204:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:215:0x0421  */
    /* JADX WARN: Code duplicated, block: B:216:0x042b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0436  */
    /* JADX WARN: Code duplicated, block: B:219:0x043d  */
    /* JADX WARN: Code duplicated, block: B:222:0x044e  */
    /* JADX WARN: Code duplicated, block: B:223:0x0453  */
    /* JADX WARN: Code duplicated, block: B:225:0x045e  */
    /* JADX WARN: Code duplicated, block: B:226:0x0465  */
    /* JADX WARN: Code duplicated, block: B:228:0x0485  */
    /* JADX WARN: Code duplicated, block: B:231:0x0497  */
    /* JADX WARN: Code duplicated, block: B:239:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:243:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:253:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:259:0x04df  */
    /* JADX WARN: Code duplicated, block: B:262:0x0519  */
    /* JADX WARN: Code duplicated, block: B:264:0x051f  */
    /* JADX WARN: Code duplicated, block: B:267:0x052d  */
    /* JADX WARN: Code duplicated, block: B:269:0x054e  */
    /* JADX WARN: Code duplicated, block: B:271:0x0559 A[LOOP:5: B:270:0x0557->B:271:0x0559, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:274:0x056a A[LOOP:6: B:273:0x0568->B:274:0x056a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:277:0x058c  */
    /* JADX WARN: Code duplicated, block: B:280:0x059d  */
    /* JADX WARN: Code duplicated, block: B:282:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:283:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:285:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:296:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:301:0x0608  */
    /* JADX WARN: Code duplicated, block: B:308:0x0624  */
    /* JADX WARN: Code duplicated, block: B:364:0x0747  */
    /* JADX WARN: Code duplicated, block: B:366:0x074e  */
    /* JADX WARN: Code duplicated, block: B:373:0x076c  */
    /* JADX WARN: Code duplicated, block: B:387:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:389:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:391:0x07dc A[LOOP:4: B:390:0x07da->B:391:0x07dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:394:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:396:0x07ef  */
    /* JADX WARN: Instruction removed from duplicated block: B:389:0x07ce, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not found block with instruction: 0x06d1: MOVE (r12v4 ?? I:??[OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] (LINE:1746) */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public c(String str, b0 b0Var, List list, List list2, f2.h hVar, m2.b bVar) throws Throwable {
        Locale locale;
        int i4;
        Typeface typeface;
        long j;
        CharSequence charSequence;
        float f10;
        int i10;
        q qVar;
        float f11;
        ArrayList arrayList;
        int size;
        int i11;
        v vVar;
        f2.i iVar;
        boolean z2;
        v vVar2;
        s1 s1Var;
        int size2;
        int i12;
        Integer[] numArr;
        int i13;
        int size3;
        int i14;
        Integer[] numArr2;
        int iIntValue;
        int i15;
        Integer num;
        int iIntValue2;
        int size4;
        int i16;
        ArrayList arrayList2;
        int i17;
        int i18;
        int i19;
        int i20;
        int size5;
        int i21;
        boolean z8;
        m2.b bVar2;
        c cVar;
        a2.e eVar;
        int i22;
        int size6;
        int i23;
        int i24;
        m2.b bVar3;
        Object eVar2;
        int i25;
        int i26;
        int i27;
        Object obj;
        v vVar3;
        boolean z10;
        long j10;
        long j11;
        long jB;
        float fC;
        long jB2;
        float fC2;
        s sVar;
        CharSequence charSequence2;
        int length;
        this.f23602a = str;
        this.f23603b = b0Var;
        ?? arrayList3 = list;
        this.f23604c = arrayList3;
        this.f23605d = list2;
        this.f23606e = hVar;
        this.f23607f = bVar;
        d dVar = new d(bVar.b());
        this.C = dVar;
        u uVar = b0Var.f63c;
        v vVar4 = b0Var.f61a;
        a2.q qVar2 = b0Var.f62b;
        r8.i iVar2 = f.f23613a;
        r8.i iVar3 = f.f23613a;
        h2 h2VarE = (h2) iVar3.f31512a;
        if (h2VarE == null) {
            if (j.c()) {
                h2VarE = iVar3.e();
                iVar3.f31512a = h2VarE;
            } else {
                h2VarE = g.f23614a;
            }
        }
        this.G = ((Boolean) h2VarE.getValue()).booleanValue();
        int i28 = qVar2.f111b;
        h2.b bVar4 = vVar4.f135k;
        int i29 = 2;
        if (i28 == 4) {
            i4 = 2;
        } else if (i28 == 5) {
            i4 = 3;
        } else if (i28 == 1) {
            i4 = 0;
        } else if (i28 == 2) {
            i4 = 1;
        } else {
            if (i28 != 3 && i28 != Integer.MIN_VALUE) {
                throw new IllegalStateException("Invalid TextDirection.");
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((bVar4 == null || (locale = (Locale) ((h2.a) bVar4.f23074a.get(0)).f23073a.f31512a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i4 = 2;
            } else {
                i4 = 3;
            }
        }
        this.H = i4;
        e3 e3Var = new e3(this, i29);
        r rVar = qVar2.f118i;
        rVar = rVar == null ? r.f26530c : rVar;
        dVar.setFlags(rVar.f26533b ? dVar.getFlags() | 128 : dVar.getFlags() & (-129));
        int i30 = rVar.f26532a;
        if (i30 == 1) {
            dVar.setFlags(dVar.getFlags() | 64);
            dVar.setHinting(0);
        } else if (i30 == 2) {
            dVar.getFlags();
            dVar.setHinting(1);
        } else if (i30 == 3) {
            dVar.getFlags();
            dVar.setHinting(0);
        } else {
            dVar.getFlags();
        }
        boolean zIsEmpty = arrayList3.isEmpty();
        long j12 = vVar4.f127b;
        f2.s sVar2 = vVar4.f128c;
        o oVar = vVar4.f129d;
        String str2 = vVar4.f132g;
        h2.b bVar5 = vVar4.f135k;
        l2.o oVar2 = vVar4.f126a;
        l2.p pVar = vVar4.j;
        long j13 = vVar4.f133h;
        long jB3 = n.b(j12);
        if (m2.o.a(jB3, 4294967296L)) {
            dVar.setTextSize(bVar.k0(j12));
        } else if (m2.o.a(jB3, 8589934592L)) {
            dVar.setTextSize(n.c(j12) * dVar.getTextSize());
        }
        f2.i iVar4 = vVar4.f131f;
        if (iVar4 != null || oVar != null || sVar2 != null) {
            sVar2 = sVar2 == null ? f2.s.f21564e : sVar2;
            int i31 = oVar != null ? oVar.f21558a : 0;
            f2.p pVar2 = vVar4.f130e;
            int i32 = pVar2 != null ? pVar2.f21559a : 1;
            c cVar2 = (c) e3Var.f2426b;
            e0 e0VarB = ((f2.j) cVar2.f23606e).b(iVar4, sVar2, i31, i32);
            if (e0VarB instanceof d0) {
                Object obj2 = ((d0) e0VarB).f21538a;
                m.d(obj2, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj2;
            } else {
                x0 x0Var = new x0(e0VarB, cVar2.F);
                cVar2.F = x0Var;
                Object obj3 = x0Var.f2797d;
                m.d(obj3, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj3;
            }
            dVar.setTypeface(typeface);
        }
        j2.a aVar = j2.a.f24815a;
        if (bVar5 != null && !bVar5.equals(h2.c.f23076a.n())) {
            aVar.b(dVar, bVar5);
        }
        if (str2 != null && !str2.equals("")) {
            dVar.setFontFeatureSettings(str2);
        }
        if (pVar != null && !pVar.equals(l2.p.f26524c)) {
            dVar.setTextScaleX(dVar.getTextScaleX() * pVar.f26525a);
            dVar.setTextSkewX(dVar.getTextSkewX() + pVar.f26526b);
        }
        long jB4 = oVar2.b();
        long j14 = d1.u.f19349g;
        if (jB4 != j14) {
            d1.g gVar = dVar.f23608a;
            gVar.s(jB4);
            gVar.w(null);
        }
        dVar.a(oVar2.c(), c1.f.f2955c, oVar2.a());
        dVar.c(vVar4.f138n);
        dVar.d(vVar4.f137m);
        dVar.b(vVar4.f140p);
        if (!m2.o.a(n.b(j13), 4294967296L) || n.c(j13) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            j = j13;
            if (m2.o.a(n.b(j), 8589934592L)) {
                dVar.setLetterSpacing(n.c(j));
            }
        } else {
            float textScaleX = dVar.getTextScaleX() * dVar.getTextSize();
            j = j13;
            float fK0 = bVar.k0(j);
            if (textScaleX != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                dVar.setLetterSpacing(fK0 / textScaleX);
            }
        }
        long j15 = vVar4.f136l;
        l2.a aVar2 = vVar4.f134i;
        long j16 = j;
        boolean z11 = (zIsEmpty || !m2.o.a(n.b(j16), 4294967296L) || n.c(j16) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? false : true;
        boolean z12 = (d1.u.d(j15, j14) || d1.u.d(j15, d1.u.f19348f)) ? false : true;
        boolean z13 = (aVar2 == null || Float.compare(aVar2.f26499a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0) ? false : true;
        v vVar5 = (z11 || z12 || z13) ? new v(0L, 0L, (f2.s) null, (o) null, (f2.p) null, (f2.i) null, (String) null, z11 ? j16 : n.f28123c, z13 ? aVar2 : null, (l2.p) null, (h2.b) null, z12 ? j15 : j14, (l2.j) null, (l0) null, 63103) : null;
        if (vVar5 != null) {
            int size7 = arrayList3.size() + 1;
            arrayList3 = new ArrayList(size7);
            int i33 = 0;
            while (i33 < size7) {
                arrayList3.add(i33 == 0 ? new a2.e(vVar5, 0, this.f23602a.length()) : (a2.e) this.f23604c.get(i33 - 1));
                i33++;
            }
        }
        String str3 = this.f23602a;
        float textSize = this.C.getTextSize();
        b0 b0Var2 = this.f23603b;
        List list3 = this.f23605d;
        m2.b bVar6 = this.f23607f;
        boolean z14 = this.G;
        a aVar3 = b.f23601a;
        if (z14 && j.c()) {
            j jVarA = j.a();
            if (str3 == null) {
                length = 0;
            } else {
                jVarA.getClass();
                length = str3.length();
            }
            CharSequence charSequenceF = jVarA.f(str3, 0, length);
            m.c(charSequenceF);
            charSequence = charSequenceF;
        } else {
            charSequence = str3;
        }
        if (arrayList3.isEmpty() && list3.isEmpty() && m.a(b0Var2.f62b.f113d, q.f26527c) && g1.l(b0Var2.f62b.f112c)) {
            cVar = this;
            charSequence2 = charSequence;
        } else {
            Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
            v vVar6 = b0Var2.f61a;
            a2.q qVar3 = b0Var2.f62b;
            if (m.a(vVar6.f137m, l2.j.f26517c)) {
                spannableString.setSpan(b.f23601a, 0, str3.length(), 33);
            }
            u uVar2 = b0Var2.f63c;
            if (((uVar2 == null || (sVar = uVar2.f125b) == null) ? false : sVar.f122a) && qVar3.f115f == null) {
                f10 = 0.0f;
                float fO = pc.o(qVar3.f112c, textSize, bVar6);
                if (!Float.isNaN(fO)) {
                    spannableString.setSpan(new d2.g(fO), 0, spannableString.length(), 33);
                }
            } else {
                f10 = 0.0f;
                l2.g gVar2 = qVar3.f115f;
                gVar2 = gVar2 == null ? l2.g.f26509c : gVar2;
                float fO2 = pc.o(qVar3.f112c, textSize, bVar6);
                if (!Float.isNaN(fO2)) {
                    int length2 = (spannableString.length() == 0 || k.t0(spannableString) == '\n') ? spannableString.length() + 1 : spannableString.length();
                    int i34 = gVar2.f26511b;
                    i10 = 0;
                    spannableString.setSpan(new d2.h(fO2, length2, (i34 & 1) > 0, (i34 & 16) > 0, gVar2.f26510a), 0, spannableString.length(), 33);
                }
                qVar = qVar3.f113d;
                if (qVar != null) {
                    j10 = qVar.f26529b;
                    j11 = qVar.f26528a;
                    f11 = f10;
                    if ((n.a(j11, g1.j(i10)) || !n.a(j10, g1.j(i10))) && !g1.l(j11) && !g1.l(j10)) {
                        jB = n.b(j11);
                        if (m2.o.a(jB, 4294967296L)) {
                            fC = bVar6.k0(j11);
                        } else if (m2.o.a(jB, 8589934592L)) {
                            fC = n.c(j11) * textSize;
                        } else {
                            fC = f11;
                        }
                        jB2 = n.b(j10);
                        if (m2.o.a(jB2, 4294967296L)) {
                            fC2 = bVar6.k0(j10);
                        } else if (m2.o.a(jB2, 8589934592L)) {
                            fC2 = n.c(j10) * textSize;
                        } else {
                            fC2 = f11;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                    }
                } else {
                    f11 = f10;
                }
                arrayList = new ArrayList(arrayList3.size());
                size = arrayList3.size();
                for (i11 = 0; i11 < size; i11++) {
                    obj = arrayList3.get(i11);
                    Object obj4 = ((a2.e) obj).f72a;
                    vVar3 = (v) obj4;
                    if (vVar3.f131f != null && vVar3.f129d == null && vVar3.f128c == null) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10 || ((v) obj4).f130e != null) {
                        arrayList.add(obj);
                    }
                }
                vVar = b0Var2.f61a;
                iVar = vVar.f131f;
                if (iVar != null && vVar.f129d == null && vVar.f128c == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 && vVar.f130e == null) {
                    vVar2 = null;
                } else {
                    vVar2 = new v(0L, 0L, vVar.f128c, vVar.f129d, vVar.f130e, iVar, (String) null, 0L, (l2.a) null, (l2.p) null, (h2.b) null, 0L, (l2.j) null, (l0) null, 65475);
                }
                s1Var = new s1(2, spannableString, e3Var);
                if (arrayList.size() <= 1) {
                    size2 = arrayList.size();
                    i12 = size2 * 2;
                    numArr = new Integer[i12];
                    for (i13 = 0; i13 < i12; i13++) {
                        numArr[i13] = 0;
                    }
                    size3 = arrayList.size();
                    for (i14 = 0; i14 < size3; i14++) {
                        a2.e eVar3 = (a2.e) arrayList.get(i14);
                        numArr[i14] = Integer.valueOf(eVar3.f73b);
                        numArr[i14 + size2] = Integer.valueOf(eVar3.f74c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    iIntValue = ((Number) l.I(numArr)).intValue();
                    i15 = 0;
                    while (i15 < i12) {
                        num = numArr[i15];
                        iIntValue2 = num.intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList2 = arrayList;
                            i17 = i15;
                            i18 = i12;
                        } else {
                            size4 = arrayList.size();
                            i16 = 0;
                            while (i16 < size4) {
                                ArrayList arrayList4 = arrayList;
                                a2.e eVar4 = (a2.e) arrayList.get(i16);
                                int i35 = i15;
                                i19 = eVar4.f73b;
                                int i36 = i12;
                                i20 = eVar4.f74c;
                                if (i19 == i20 && a2.h.c(iIntValue, iIntValue2, i19, i20)) {
                                    v vVar7 = (v) eVar4.f72a;
                                    vVar2 = vVar2 != null ? vVar2.c(vVar7) : vVar7;
                                }
                                i16++;
                                arrayList = arrayList4;
                                i15 = i35;
                                i12 = i36;
                            }
                            arrayList2 = arrayList;
                            i17 = i15;
                            i18 = i12;
                            if (vVar2 != null) {
                                s1Var.invoke(vVar2, Integer.valueOf(iIntValue), num);
                            }
                            iIntValue = iIntValue2;
                        }
                        i15 = i17 + 1;
                        vVar2 = vVar2;
                        arrayList = arrayList2;
                        i12 = i18;
                    }
                } else if (!arrayList.isEmpty()) {
                    v vVar8 = (v) ((a2.e) arrayList.get(0)).f72a;
                    s1Var.invoke(vVar2 != null ? vVar2.c(vVar8) : vVar8, Integer.valueOf(((a2.e) arrayList.get(0)).f73b), Integer.valueOf(((a2.e) arrayList.get(0)).f74c));
                }
                size5 = arrayList3.size();
                i21 = 0;
                z8 = false;
                while (i21 < size5) {
                    a2.e eVar5 = (a2.e) arrayList3.get(i21);
                    i25 = eVar5.f73b;
                    Object obj5 = eVar5.f72a;
                    int i37 = eVar5.f74c;
                    if (i25 >= 0 || i25 >= spannableString.length() || i37 <= i25 || i37 > spannableString.length()) {
                        size5 = size5;
                        i26 = i21;
                    } else {
                        int i38 = eVar5.f73b;
                        int i39 = eVar5.f74c;
                        v vVar9 = (v) obj5;
                        l2.a aVar4 = vVar9.f134i;
                        long j17 = vVar9.f133h;
                        l2.o oVar3 = vVar9.f126a;
                        if (aVar4 != null) {
                            spannableString.setSpan(new d2.a(0, aVar4.f26499a), i38, i39, 33);
                        }
                        i26 = i21;
                        pc.r(spannableString, oVar3.b(), i38, i39);
                        d1.q qVarC = oVar3.c();
                        float fA = oVar3.a();
                        if (qVarC != null) {
                            if (qVarC instanceof o0) {
                                pc.r(spannableString, ((o0) qVarC).f19337a, i38, i39);
                            } else {
                                spannableString.setSpan(new k2.b((k0) qVarC, fA), i38, i39, 33);
                            }
                        }
                        l2.j jVar = vVar9.f137m;
                        if (jVar != null) {
                            int i40 = jVar.f26519a;
                            d2.k kVar = new d2.k((i40 | 1) == i40, (i40 | 2) == i40);
                            i27 = 33;
                            spannableString.setSpan(kVar, i38, i39, 33);
                        } else {
                            i27 = 33;
                        }
                        pc.s(spannableString, vVar9.f127b, bVar6, i38, i39);
                        String str4 = vVar9.f132g;
                        if (str4 != null) {
                            spannableString.setSpan(new d2.b(str4, 0), i38, i39, i27);
                        }
                        l2.p pVar3 = vVar9.j;
                        if (pVar3 != null) {
                            spannableString.setSpan(new ScaleXSpan(pVar3.f26525a), i38, i39, i27);
                            spannableString.setSpan(new d2.a(1, pVar3.f26526b), i38, i39, i27);
                        }
                        h2.b bVar7 = vVar9.f135k;
                        if (bVar7 != null) {
                            spannableString.setSpan(aVar.a(bVar7), i38, i39, i27);
                        }
                        long j18 = vVar9.f136l;
                        if (j18 != d1.u.f19349g) {
                            spannableString.setSpan(new BackgroundColorSpan(h0.u(j18)), i38, i39, i27);
                        }
                        l0 l0Var = vVar9.f138n;
                        if (l0Var != null) {
                            long j19 = l0Var.f19331b;
                            int iU = h0.u(l0Var.f19330a);
                            float fD = c1.c.d(j19);
                            float fE = c1.c.e(j19);
                            float f12 = l0Var.f19332c;
                            d2.j jVar2 = new d2.j(fD, fE, f12 == f11 ? Float.MIN_VALUE : f12, iU);
                            i27 = 33;
                            spannableString.setSpan(jVar2, i38, i39, 33);
                        }
                        f1.e eVar6 = vVar9.f140p;
                        if (eVar6 != null) {
                            spannableString.setSpan(new k2.a(eVar6), i38, i39, i27);
                        }
                        if (m2.o.a(n.b(j17), 4294967296L) || m2.o.a(n.b(j17), 8589934592L)) {
                            z8 = true;
                        }
                    }
                    i21 = i26 + 1;
                    size5 = size5;
                    bVar6 = bVar6;
                }
                bVar2 = bVar6;
                if (z8) {
                    size6 = arrayList3.size();
                    i23 = 0;
                    while (i23 < size6) {
                        a2.e eVar7 = (a2.e) arrayList3.get(i23);
                        i24 = eVar7.f73b;
                        int i41 = eVar7.f74c;
                        v vVar10 = (v) eVar7.f72a;
                        if (i24 >= 0 || i24 >= spannableString.length() || i41 <= i24 || i41 > spannableString.length()) {
                            bVar3 = bVar2;
                        } else {
                            long j20 = vVar10.f133h;
                            long jB5 = n.b(j20);
                            if (m2.o.a(jB5, 4294967296L)) {
                                bVar3 = bVar2;
                                eVar2 = new d2.f(bVar3.k0(j20));
                            } else {
                                bVar3 = bVar2;
                                eVar2 = m2.o.a(jB5, 8589934592L) ? new d2.e(n.c(j20)) : null;
                            }
                            if (eVar2 != null) {
                                spannableString.setSpan(eVar2, i24, i41, 33);
                            }
                        }
                        i23++;
                        bVar2 = bVar3;
                    }
                }
                if (list3.size() > 0) {
                    eVar = (a2.e) list3.get(0);
                    if (eVar.f72a == null) {
                        throw new ClassCastException();
                    }
                    for (Object obj6 : spannableString.getSpans(eVar.f73b, eVar.f74c, a0.class)) {
                        spannableString.removeSpan((a0) obj6);
                    }
                    throw null;
                }
                cVar = this;
                charSequence2 = spannableString;
            }
            i10 = 0;
            qVar = qVar3.f113d;
            if (qVar != null) {
                j10 = qVar.f26529b;
                j11 = qVar.f26528a;
                f11 = f10;
                if (n.a(j11, g1.j(i10))) {
                    jB = n.b(j11);
                    if (m2.o.a(jB, 4294967296L)) {
                        fC = bVar6.k0(j11);
                    } else if (m2.o.a(jB, 8589934592L)) {
                        fC = n.c(j11) * textSize;
                    } else {
                        fC = f11;
                    }
                    jB2 = n.b(j10);
                    if (m2.o.a(jB2, 4294967296L)) {
                        fC2 = bVar6.k0(j10);
                    } else if (m2.o.a(jB2, 8589934592L)) {
                        fC2 = n.c(j10) * textSize;
                    } else {
                        fC2 = f11;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                } else {
                    jB = n.b(j11);
                    if (m2.o.a(jB, 4294967296L)) {
                        fC = bVar6.k0(j11);
                    } else if (m2.o.a(jB, 8589934592L)) {
                        fC = n.c(j11) * textSize;
                    } else {
                        fC = f11;
                    }
                    jB2 = n.b(j10);
                    if (m2.o.a(jB2, 4294967296L)) {
                        fC2 = bVar6.k0(j10);
                    } else if (m2.o.a(jB2, 8589934592L)) {
                        fC2 = n.c(j10) * textSize;
                    } else {
                        fC2 = f11;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                }
            } else {
                f11 = f10;
            }
            arrayList = new ArrayList(arrayList3.size());
            size = arrayList3.size();
            while (i11 < size) {
                obj = arrayList3.get(i11);
                Object obj7 = ((a2.e) obj).f72a;
                vVar3 = (v) obj7;
                if (vVar3.f131f != null) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (z10) {
                    arrayList.add(obj);
                } else {
                    arrayList.add(obj);
                }
            }
            vVar = b0Var2.f61a;
            iVar = vVar.f131f;
            if (iVar != null) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (z2) {
                vVar2 = new v(0L, 0L, vVar.f128c, vVar.f129d, vVar.f130e, iVar, (String) null, 0L, (l2.a) null, (l2.p) null, (h2.b) null, 0L, (l2.j) null, (l0) null, 65475);
            } else {
                vVar2 = new v(0L, 0L, vVar.f128c, vVar.f129d, vVar.f130e, iVar, (String) null, 0L, (l2.a) null, (l2.p) null, (h2.b) null, 0L, (l2.j) null, (l0) null, 65475);
            }
            s1Var = new s1(2, spannableString, e3Var);
            if (arrayList.size() <= 1) {
                size2 = arrayList.size();
                i12 = size2 * 2;
                numArr = new Integer[i12];
                while (i13 < i12) {
                    numArr[i13] = 0;
                }
                size3 = arrayList.size();
                while (i14 < size3) {
                    a2.e eVar8 = (a2.e) arrayList.get(i14);
                    numArr[i14] = Integer.valueOf(eVar8.f73b);
                    numArr[i14 + size2] = Integer.valueOf(eVar8.f74c);
                }
                numArr2 = numArr;
                if (numArr2.length > 1) {
                    Arrays.sort(numArr2);
                }
                iIntValue = ((Number) l.I(numArr)).intValue();
                i15 = 0;
                while (i15 < i12) {
                    num = numArr[i15];
                    iIntValue2 = num.intValue();
                    if (iIntValue2 == iIntValue) {
                        arrayList2 = arrayList;
                        i17 = i15;
                        i18 = i12;
                    } else {
                        size4 = arrayList.size();
                        i16 = 0;
                        while (i16 < size4) {
                            ArrayList arrayList5 = arrayList;
                            a2.e eVar9 = (a2.e) arrayList.get(i16);
                            int i310 = i15;
                            i19 = eVar9.f73b;
                            int i311 = i12;
                            i20 = eVar9.f74c;
                            if (i19 == i20) {
                            }
                            i16++;
                            arrayList = arrayList5;
                            i15 = i310;
                            i12 = i311;
                        }
                        arrayList2 = arrayList;
                        i17 = i15;
                        i18 = i12;
                        if (vVar2 != null) {
                            s1Var.invoke(vVar2, Integer.valueOf(iIntValue), num);
                        }
                        iIntValue = iIntValue2;
                    }
                    i15 = i17 + 1;
                    vVar2 = vVar2;
                    arrayList = arrayList2;
                    i12 = i18;
                }
            } else if (!arrayList.isEmpty()) {
                v vVar11 = (v) ((a2.e) arrayList.get(0)).f72a;
                s1Var.invoke(vVar2 != null ? vVar2.c(vVar11) : vVar11, Integer.valueOf(((a2.e) arrayList.get(0)).f73b), Integer.valueOf(((a2.e) arrayList.get(0)).f74c));
            }
            size5 = arrayList3.size();
            i21 = 0;
            z8 = false;
            while (i21 < size5) {
                a2.e eVar10 = (a2.e) arrayList3.get(i21);
                i25 = eVar10.f73b;
                Object obj8 = eVar10.f72a;
                int i312 = eVar10.f74c;
                if (i25 >= 0) {
                    size5 = size5;
                    i26 = i21;
                } else {
                    size5 = size5;
                    i26 = i21;
                }
                i21 = i26 + 1;
                size5 = size5;
                bVar6 = bVar6;
            }
            bVar2 = bVar6;
            if (z8) {
                size6 = arrayList3.size();
                i23 = 0;
                while (i23 < size6) {
                    a2.e eVar11 = (a2.e) arrayList3.get(i23);
                    i24 = eVar11.f73b;
                    int i42 = eVar11.f74c;
                    v vVar12 = (v) eVar11.f72a;
                    if (i24 >= 0) {
                        bVar3 = bVar2;
                    } else {
                        bVar3 = bVar2;
                    }
                    i23++;
                    bVar2 = bVar3;
                }
            }
            if (list3.size() > 0) {
                eVar = (a2.e) list3.get(0);
                if (eVar.f72a == null) {
                    throw new ClassCastException();
                }
                while (i22 < r1) {
                    spannableString.removeSpan((a0) obj6);
                }
                throw null;
            }
            cVar = this;
            charSequence2 = spannableString;
        }
        cVar.D = charSequence2;
        cVar.E = new i(charSequence2, cVar.C, cVar.H);
    }

    @Override // a2.p
    public final boolean a() {
        x0 x0Var = this.F;
        if (x0Var != null ? x0Var.r() : false) {
            return true;
        }
        if (!this.G) {
            u uVar = this.f23603b.f63c;
            r8.i iVar = f.f23613a;
            r8.i iVar2 = f.f23613a;
            h2 h2VarE = (h2) iVar2.f31512a;
            if (h2VarE == null) {
                if (j.c()) {
                    h2VarE = iVar2.e();
                    iVar2.f31512a = h2VarE;
                } else {
                    h2VarE = g.f23614a;
                }
            }
            if (((Boolean) h2VarE.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // a2.p
    public final float b() {
        i iVar = this.E;
        if (!Float.isNaN(iVar.f1874e)) {
            return iVar.f1874e;
        }
        CharSequence charSequence = iVar.f1870a;
        TextPaint textPaint = iVar.f1871b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        lineInstance.setText(new b2.d(charSequence, charSequence.length()));
        PriorityQueue<vf.g> priorityQueue = new PriorityQueue(10, new b2.j(0));
        int i4 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new vf.g(Integer.valueOf(i4), Integer.valueOf(next)));
            } else {
                vf.g gVar = (vf.g) priorityQueue.peek();
                if (gVar != null && ((Number) gVar.f34446b).intValue() - ((Number) gVar.f34445a).intValue() < next - i4) {
                    priorityQueue.poll();
                    priorityQueue.add(new vf.g(Integer.valueOf(i4), Integer.valueOf(next)));
                }
            }
            i4 = next;
        }
        float fMax = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        for (vf.g gVar2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) gVar2.f34445a).intValue(), ((Number) gVar2.f34446b).intValue(), textPaint));
        }
        iVar.f1874e = fMax;
        return fMax;
    }

    @Override // a2.p
    public final float c() {
        return this.E.b();
    }
}
