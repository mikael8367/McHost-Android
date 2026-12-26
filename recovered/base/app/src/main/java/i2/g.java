package i2;

import a2.c0;
import a2.d0;
import a2.l;
import a2.n;
import a2.v;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import androidx.room.p0;
import cf.pc;
import com.unity3d.services.UnityAdsConstants;
import d1.h0;
import d1.l0;
import d1.q;
import d1.s;
import d1.u;
import f2.o;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import l2.j;
import l2.m;
import l2.p;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f23614a = new h(false);

    public static final void a(l lVar, s sVar, q qVar, float f10, l0 l0Var, j jVar, f1.e eVar) {
        ArrayList arrayList = lVar.f97h;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            n nVar = (n) arrayList.get(i4);
            nVar.f100a.f(sVar, qVar, f10, l0Var, jVar, eVar);
            sVar.o(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVar.f100a.b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [wf.t] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    public static final SpannableString b(a2.g gVar, m2.b bVar, xc.c cVar) {
        ?? arrayList;
        int i4;
        String str = gVar.f79a;
        List list = gVar.f82d;
        SpannableString spannableString = new SpannableString(str);
        List list2 = gVar.f80b;
        if (list2 != null) {
            int size = list2.size();
            int i10 = 0;
            while (i10 < size) {
                a2.e eVar = (a2.e) list2.get(i10);
                v vVar = (v) eVar.f72a;
                int i11 = eVar.f73b;
                int i12 = eVar.f74c;
                long jB = vVar.f126a.b();
                int i13 = size;
                long j = vVar.f127b;
                f2.s sVar = vVar.f128c;
                o oVar = vVar.f129d;
                p pVar = vVar.j;
                String str2 = str;
                h2.b bVar2 = vVar.f135k;
                long j10 = vVar.f136l;
                List list3 = list2;
                j jVar = vVar.f137m;
                l2.o oVar2 = vVar.f126a;
                pc.r(spannableString, (u.d(jB, oVar2.b()) ? oVar2 : jB != u.f19349g ? new l2.c(jB) : m.f26521a).b(), i11, i12);
                f2.s sVar2 = sVar;
                SpannableString spannableString2 = spannableString;
                pc.s(spannableString2, j, bVar, i11, i12);
                if (sVar2 == null && oVar == null) {
                    i4 = 33;
                } else {
                    if (sVar2 == null) {
                        sVar2 = f2.s.f21564e;
                    }
                    i4 = 33;
                    spannableString2.setSpan(new StyleSpan(p0.g(oVar != null ? oVar.f21558a : 0, sVar2)), i11, i12, 33);
                }
                if (jVar != null) {
                    int i14 = jVar.f26519a;
                    if ((i14 | 1) == i14) {
                        spannableString2.setSpan(new UnderlineSpan(), i11, i12, i4);
                    }
                    if ((i14 | 2) == i14) {
                        spannableString2.setSpan(new StrikethroughSpan(), i11, i12, i4);
                    }
                }
                if (pVar != null) {
                    spannableString2.setSpan(new ScaleXSpan(pVar.f26525a), i11, i12, i4);
                }
                if (bVar2 != null) {
                    spannableString2.setSpan(j2.a.f24815a.a(bVar2), i11, i12, i4);
                }
                if (j10 != u.f19349g) {
                    spannableString2.setSpan(new BackgroundColorSpan(h0.u(j10)), i11, i12, i4);
                }
                i10++;
                spannableString = spannableString2;
                size = i13;
                str = str2;
                list2 = list3;
            }
        }
        SpannableString spannableString3 = spannableString;
        String str3 = str;
        int length = str3.length();
        ?? arrayList2 = t.f35060a;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            int size2 = list.size();
            for (int i15 = 0; i15 < size2; i15++) {
                Object obj = list.get(i15);
                a2.e eVar2 = (a2.e) obj;
                if ((eVar2.f72a instanceof d0) && a2.h.c(0, length, eVar2.f73b, eVar2.f74c)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = arrayList2;
        }
        int size3 = arrayList.size();
        for (int i16 = 0; i16 < size3; i16++) {
            a2.e eVar3 = (a2.e) arrayList.get(i16);
            d0 d0Var = (d0) eVar3.f72a;
            int i17 = eVar3.f73b;
            int i18 = eVar3.f74c;
            if (!(d0Var instanceof d0)) {
                throw new bb.m(false);
            }
            spannableString3.setSpan(new TtsSpan.VerbatimBuilder(null).build(), i17, i18, 33);
        }
        int length2 = str3.length();
        if (list != null) {
            arrayList2 = new ArrayList(list.size());
            int size4 = list.size();
            for (int i19 = 0; i19 < size4; i19++) {
                Object obj2 = list.get(i19);
                a2.e eVar4 = (a2.e) obj2;
                if ((eVar4.f72a instanceof c0) && a2.h.c(0, length2, eVar4.f73b, eVar4.f74c)) {
                    arrayList2.add(obj2);
                }
            }
        }
        int size5 = arrayList2.size();
        for (int i20 = 0; i20 < size5; i20++) {
            a2.e eVar5 = (a2.e) arrayList2.get(i20);
            c0 c0Var = (c0) eVar5.f72a;
            int i21 = eVar5.f73b;
            int i22 = eVar5.f74c;
            WeakHashMap weakHashMap = (WeakHashMap) cVar.f35910b;
            Object uRLSpan = weakHashMap.get(c0Var);
            if (uRLSpan == null) {
                c0Var.getClass();
                uRLSpan = new URLSpan((String) null);
                weakHashMap.put(c0Var, uRLSpan);
            }
            spannableString3.setSpan((URLSpan) uRLSpan, i21, i22, 33);
        }
        return spannableString3;
    }
}
