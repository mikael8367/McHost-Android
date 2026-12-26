package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.widget.ImageView;
import androidx.room.n0;
import cf.nh;
import cf.x5;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.internal.p000firebaseauthapi.b8;
import com.google.android.gms.internal.p000firebaseauthapi.i7;
import com.google.android.gms.internal.p000firebaseauthapi.ld;
import com.google.android.gms.internal.p000firebaseauthapi.nf;
import com.google.android.gms.internal.p000firebaseauthapi.p5;
import com.google.android.gms.internal.p000firebaseauthapi.r7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l0.i1;
import lf.p3;
import m.q1;
import t1.e2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements z.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6015d;

    public /* synthetic */ j0(char c10, int i4) {
        this.f6012a = i4;
    }

    public static j0 s() {
        Pattern patternCompile = Pattern.compile("[.-]");
        r7 r7Var = new r7(patternCompile);
        Matcher matcher = patternCompile.matcher("");
        matcher.getClass();
        if (matcher.matches()) {
            throw new IllegalArgumentException(b8.v("The pattern may not match the empty string: %s", r7Var));
        }
        i7 i7Var = new i7(15, false);
        i7Var.f16515b = r7Var;
        return new j0(i7Var);
    }

    @Override // z.s
    public int a(Object obj) {
        q.o oVar = (q.o) this.f6014c;
        int iC = oVar.c(obj);
        if (iC >= 0) {
            return oVar.f30099c[iC];
        }
        return -1;
    }

    public void b(int i4, k9.e eVar) {
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "size should be >=0, but was ").toString());
        }
        if (i4 == 0) {
            return;
        }
        z.f fVar = new z.f(this.f6013b, i4, eVar);
        this.f6013b += i4;
        ((n0.f) this.f6014c).b(fVar);
    }

    public void c() {
        q1 q1Var;
        ImageView imageView = (ImageView) this.f6014c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            m.k0.a(drawable);
        }
        if (drawable == null || (q1Var = (q1) this.f6015d) == null) {
            return;
        }
        m.o.c(drawable, q1Var, imageView.getDrawableState());
    }

    public la.x d(boolean z2) {
        la.h hVar;
        la.h hVar2;
        if (z2 && (hVar2 = (la.h) this.f6015d) != null) {
            throw hVar2.a();
        }
        la.x xVarA = la.x.a(this.f6013b, (Object[]) this.f6014c, this);
        if (!z2 || (hVar = (la.h) this.f6015d) == null) {
            return xVarA;
        }
        throw hVar.a();
    }

    public void e(int i4) {
        if (i4 < 0 || i4 >= this.f6013b) {
            StringBuilder sbD = x8.b.d("Index ", i4, ", size ");
            sbD.append(this.f6013b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
    }

    public void f(String str, Object... objArr) {
        if (this.f6013b <= 3) {
            Log.d((String) this.f6014c, k(str, objArr));
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public void g(n1.h hVar) {
        n1.u uVar = (n1.u) this.f6015d;
        ?? r7 = hVar.f28305a;
        int size = r7.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((n1.q) r7.get(i4)).b()) {
                if (this.f6013b == 2) {
                    q1.r rVar = (q1.r) this.f6014c;
                    if (rVar == null) {
                        throw new IllegalStateException("layoutCoordinates not set");
                    }
                    n1.o.g(hVar, rVar.Q(c1.c.f2936b), new n1.t(uVar, 0), true);
                }
                this.f6013b = 3;
                return;
            }
        }
        q1.r rVar2 = (q1.r) this.f6014c;
        if (rVar2 == null) {
            throw new IllegalStateException("layoutCoordinates not set");
        }
        n1.o.g(hVar, rVar2.Q(c1.c.f2936b), new p3(8, this, uVar), false);
        if (this.f6013b == 2) {
            int size2 = r7.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ((n1.q) r7.get(i10)).a();
            }
            b1.p pVar = hVar.f28306b;
            if (pVar == null) {
                return;
            }
            pVar.f1846a = !uVar.f28346c;
        }
    }

    public void h(String str, Exception exc, Object... objArr) {
        Log.e((String) this.f6014c, k(str, objArr), exc);
    }

    public void i(String str, Object... objArr) {
        Log.e((String) this.f6014c, k(str, objArr));
    }

    public int j(Object obj) {
        Object obj2;
        int iIdentityHashCode = System.identityHashCode(obj);
        int i4 = this.f6013b - 1;
        Object[] objArr = (Object[]) this.f6014c;
        int i10 = 0;
        while (i10 <= i4) {
            int i11 = (i10 + i4) >>> 1;
            Object obj3 = objArr[i11];
            int iIdentityHashCode2 = System.identityHashCode(obj3);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i10 = i11 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj == obj3) {
                        return i11;
                    }
                    Object[] objArr2 = (Object[]) this.f6014c;
                    int i12 = this.f6013b;
                    for (int i13 = i11 - 1; -1 < i13; i13--) {
                        Object obj4 = objArr2[i13];
                        if (obj4 == obj) {
                            return i13;
                        }
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            break;
                        }
                    }
                    do {
                        i11++;
                        if (i11 >= i12) {
                            return -(i12 + 1);
                        }
                        obj2 = objArr2[i11];
                        if (obj2 == obj) {
                            return i11;
                        }
                    } while (System.identityHashCode(obj2) == iIdentityHashCode);
                    return -(i11 + 1);
                }
                i4 = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public String k(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return ((String) this.f6015d).concat(str);
    }

    public z.f l(int i4) {
        e(i4);
        z.f fVar = (z.f) this.f6015d;
        if (fVar != null) {
            int i10 = fVar.f36818a;
            if (i4 < fVar.f36819b + i10 && i10 <= i4) {
                return fVar;
            }
        }
        n0.f fVar2 = (n0.f) this.f6014c;
        z.f fVar3 = (z.f) fVar2.f28281a[nh.a(i4, fVar2)];
        this.f6015d = fVar3;
        return fVar3;
    }

    public String m() {
        StringBuilder sb2 = new StringBuilder("$");
        int i4 = this.f6013b + 1;
        for (int i10 = 0; i10 < i4; i10++) {
            Object obj = ((Object[]) this.f6014c)[i10];
            if (obj instanceof hh.d) {
                hh.d dVar = (hh.d) obj;
                if (!kotlin.jvm.internal.m.a(dVar.getKind(), hh.f.f23471g)) {
                    int i11 = ((int[]) this.f6015d)[i10];
                    if (i11 >= 0) {
                        sb2.append(".");
                        sb2.append(dVar.f(i11));
                    }
                } else if (((int[]) this.f6015d)[i10] != -1) {
                    sb2.append("[");
                    sb2.append(((int[]) this.f6015d)[i10]);
                    sb2.append("]");
                }
            } else if (obj != lh.g.f27840a) {
                sb2.append("['");
                sb2.append(obj);
                sb2.append("']");
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public void n(int i4) {
        int resourceId;
        ImageView imageView = (ImageView) this.f6014c;
        Context context = imageView.getContext();
        int[] iArr = i.a.f23515e;
        k9.e eVarN = k9.e.n(context, null, iArr, i4);
        TypedArray typedArray = (TypedArray) eVarN.f25507c;
        e3.e0.c(imageView, imageView.getContext(), iArr, null, (TypedArray) eVarN.f25507c, i4);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = x5.g(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                m.k0.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(eVarN.g(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(m.k0.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            eVarN.q();
        }
    }

    public void o(Object obj, Object obj2) {
        int i4 = (this.f6013b + 1) * 2;
        Object[] objArr = (Object[]) this.f6014c;
        if (i4 > objArr.length) {
            this.f6014c = Arrays.copyOf(objArr, la.a.b(objArr.length, i4));
        }
        ea.z.c(obj, obj2);
        Object[] objArr2 = (Object[]) this.f6014c;
        int i10 = this.f6013b;
        int i11 = i10 * 2;
        objArr2[i11] = obj;
        objArr2[i11 + 1] = obj2;
        this.f6013b = i10 + 1;
    }

    public void p(la.x xVar) {
        Set setEntrySet = xVar.entrySet();
        int size = (setEntrySet.size() + this.f6013b) * 2;
        Object[] objArr = (Object[]) this.f6014c;
        if (size > objArr.length) {
            this.f6014c = Arrays.copyOf(objArr, la.a.b(objArr.length, size));
        }
        com.google.android.gms.internal.play_billing.f0 it = ((la.u) setEntrySet).iterator();
        while (true) {
            la.d dVar = (la.d) it;
            if (!dVar.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) dVar.next();
            o(entry.getKey(), entry.getValue());
        }
    }

    public void q(i1 i1Var, n0.b bVar) {
        Object[] objArr = (Object[]) this.f6014c;
        Object[] objArr2 = (Object[]) this.f6015d;
        int i4 = this.f6013b;
        int iJ = j(i1Var);
        if (iJ >= 0) {
            objArr2[iJ] = bVar;
            return;
        }
        int i10 = -(iJ + 1);
        boolean z2 = i4 == objArr.length;
        Object[] objArr3 = z2 ? new Object[i4 * 2] : objArr;
        int i11 = i10 + 1;
        wf.l.y(i11, i10, i4, objArr, objArr3);
        if (z2) {
            wf.l.A(0, i10, 6, objArr, objArr3);
        }
        objArr3[i10] = i1Var;
        this.f6014c = objArr3;
        Object[] objArr4 = z2 ? new Object[i4 * 2] : objArr2;
        wf.l.y(i11, i10, i4, objArr2, objArr4);
        if (z2) {
            wf.l.A(0, i10, 6, objArr2, objArr4);
        }
        objArr4[i10] = bVar;
        this.f6015d = objArr4;
        this.f6013b++;
    }

    public void r(String str, Object... objArr) {
        if (this.f6013b <= 2) {
            Log.v((String) this.f6014c, k(str, objArr));
        }
    }

    public List t(String str) {
        str.getClass();
        Iterator itE = ((nf) this.f6015d).e(this, str);
        ArrayList arrayList = new ArrayList();
        while (true) {
            ld ldVar = (ld) itE;
            if (!ldVar.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) ldVar.next());
        }
    }

    public String toString() {
        switch (this.f6012a) {
            case 6:
                return m();
            default:
                return super.toString();
        }
    }

    public void u(String str, g gVar) {
        Map map = (Map) this.f6014c;
        if (map.containsKey(str)) {
            throw new IllegalArgumentException(a4.a.j(new StringBuilder(str.length() + 59), "LifecycleCallback with tag ", str, " already added to this fragment."));
        }
        map.put(str, gVar);
        if (this.f6013b > 0) {
            new tx0(Looper.getMainLooper(), 5).post(new n0(2, this, gVar, str, false));
        }
    }

    public void v(Bundle bundle) {
        this.f6013b = 1;
        this.f6015d = bundle;
        for (Map.Entry entry : ((Map) this.f6014c).entrySet()) {
            ((g) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public void w(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : ((Map) this.f6014c).entrySet()) {
            Bundle bundle2 = new Bundle();
            ((g) entry.getValue()).onSaveInstanceState(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    public j0(int i4, byte b10) {
        this.f6012a = i4;
        switch (i4) {
            case 8:
                this.f6014c = new Object[16];
                this.f6015d = new Object[16];
                break;
            case 12:
                this.f6014c = new n0.f(new z.f[16]);
                break;
            default:
                this.f6014c = Collections.synchronizedMap(new q.e(0));
                this.f6013b = 0;
                break;
        }
    }

    public j0(String str, String[] strArr) {
        String string;
        this.f6012a = 14;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            string = sb2.toString();
        }
        this.f6015d = string;
        this.f6014c = str;
        int length = str.length();
        Object[] objArr = {str, 23};
        if (length <= 23) {
            int i4 = 2;
            while (i4 <= 7 && !Log.isLoggable((String) this.f6014c, i4)) {
                i4++;
            }
            this.f6013b = i4;
            return;
        }
        throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
    }

    public j0(nf nfVar) {
        this.f6012a = 2;
        p5 p5Var = p5.Y;
        this.f6015d = nfVar;
        this.f6014c = p5Var;
        this.f6013b = Integer.MAX_VALUE;
    }

    public j0(n1.u uVar) {
        this.f6012a = 9;
        this.f6015d = uVar;
        this.f6013b = 1;
    }

    public j0(ImageView imageView) {
        this.f6012a = 7;
        this.f6013b = 0;
        this.f6014c = imageView;
    }

    public j0(pg.g gVar, y.f fVar) {
        this.f6012a = 13;
        j0 j0Var = fVar.f36282a;
        int i4 = gVar.f29947a;
        if (i4 >= 0) {
            int iMin = Math.min(gVar.f29948b, j0Var.f6013b - 1);
            if (iMin < i4) {
                q.o oVar = q.r.f30114a;
                kotlin.jvm.internal.m.d(oVar, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
                this.f6014c = oVar;
                this.f6015d = new Object[0];
                this.f6013b = 0;
                return;
            }
            int i10 = (iMin - i4) + 1;
            this.f6015d = new Object[i10];
            this.f6013b = i4;
            q.o oVar2 = new q.o(i10);
            s.g gVar2 = new s.g(i4, iMin, oVar2, this);
            n0.f fVar2 = (n0.f) j0Var.f6014c;
            j0Var.e(i4);
            j0Var.e(iMin);
            if (iMin >= i4) {
                int iA = nh.a(i4, fVar2);
                int i11 = ((z.f) fVar2.f28281a[iA]).f36818a;
                while (i11 <= iMin) {
                    z.f fVar3 = (z.f) fVar2.f28281a[iA];
                    gVar2.invoke(fVar3);
                    i11 += fVar3.f36819b;
                    iA++;
                }
                this.f6014c = oVar2;
                return;
            }
            throw new IllegalArgumentException(("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i4 + ')').toString());
        }
        throw new IllegalStateException("negative nearestRange.first");
    }

    public j0(e2 e2Var) {
        this.f6012a = 4;
        this.f6014c = e2Var;
    }

    public j0(int i4) {
        this.f6012a = 5;
        this.f6014c = new Object[i4 * 2];
        this.f6013b = 0;
    }
}
