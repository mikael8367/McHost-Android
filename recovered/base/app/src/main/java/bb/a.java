package bb;

import android.text.TextUtils;
import android.webkit.WebView;
import cf.ii;
import com.google.android.gms.internal.ads.bp1;
import com.google.android.gms.internal.ads.bv0;
import com.google.android.gms.internal.ads.cm;
import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.ads.hx0;
import com.google.android.gms.internal.ads.o90;
import com.google.android.gms.internal.ads.ri0;
import com.google.android.gms.internal.ads.ti0;
import com.google.android.gms.internal.ads.tu0;
import com.google.android.gms.internal.ads.uu0;
import com.google.android.gms.internal.ads.xu0;
import com.google.android.gms.internal.ads.y7;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ri0 {
    public Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f2230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f2232f;

    public /* synthetic */ a(String str, String str2, String str3, int i4, WebView webView, String str4, int i10) {
        this.f2227a = str;
        this.f2230d = str2;
        this.f2231e = str3;
        this.f2228b = i4;
        this.f2232f = webView;
        this.C = str4;
        this.f2229c = i10;
    }

    public void a(k kVar) {
        if (((HashSet) this.f2230d).contains(kVar.f2257a)) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        ((HashSet) this.f2231e).add(kVar);
    }

    public b b() {
        if (((e) this.C) != null) {
            return new b(this.f2227a, new HashSet((HashSet) this.f2230d), new HashSet((HashSet) this.f2231e), this.f2228b, this.f2229c, (e) this.C, (HashSet) this.f2232f);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public void c(int i4) {
        if (!(this.f2228b == 0)) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        this.f2228b = i4;
    }

    @Override // com.google.android.gms.internal.ads.ri0
    public Object zza() {
        String str = this.f2227a;
        String str2 = (String) this.f2230d;
        String str3 = (String) this.f2231e;
        int i4 = this.f2228b;
        WebView webView = (WebView) this.f2232f;
        String str4 = (String) this.C;
        int i10 = this.f2229c;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Name is null or empty");
        }
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("Version is null or empty");
        }
        cm cmVar = new cm(str, str2, false);
        bv0 bv0VarL = o90.l("javascript");
        bv0 bv0VarL2 = o90.l(str3);
        xu0 xu0VarN = o90.n(hc.k(i4));
        bv0 bv0Var = bv0.NONE;
        if (bv0VarL == bv0Var) {
            int i11 = z.f37050b;
            a8.m.f("Omid js session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (xu0VarN == null) {
            String strConcat = "Omid js session error; Unable to parse creative type: ".concat(hc.k(i4));
            int i12 = z.f37050b;
            a8.m.f(strConcat);
            return null;
        }
        if (xu0VarN == xu0.VIDEO && bv0VarL2 == bv0Var) {
            String strValueOf = String.valueOf(str3);
            int i13 = z.f37050b;
            a8.m.f("Omid js session error; Video events owner unknown for video creative: ".concat(strValueOf));
            return null;
        }
        y7 y7Var = new y7(cmVar, webView, str4, "", tu0.JAVASCRIPT);
        hx0 hx0VarA = hx0.a(xu0VarN, o90.m(hc.m(i10)), bv0VarL, bv0VarL2, true);
        if (bp1.F.f11534b) {
            return new ti0(new uu0(hx0VarA, y7Var, UUID.randomUUID().toString()), y7Var);
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public a(byte[] bArr, String str, ArrayList arrayList, String str2) {
        this(bArr, str, arrayList, str2, -1, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(byte[] bArr, String str, List list, String str2, int i4, int i10) {
        this.f2230d = bArr;
        this.f2227a = str;
        this.f2231e = list;
        this.f2232f = str2;
        this.f2228b = i10;
        this.f2229c = i4;
    }

    public a(Class cls, Class[] clsArr) {
        this.f2227a = null;
        HashSet hashSet = new HashSet();
        this.f2230d = hashSet;
        this.f2231e = new HashSet();
        this.f2228b = 0;
        this.f2229c = 0;
        this.f2232f = new HashSet();
        hashSet.add(u.a(cls));
        for (Class cls2 : clsArr) {
            ii.e(cls2, "Null interface");
            ((HashSet) this.f2230d).add(u.a(cls2));
        }
    }

    public a(u uVar, u[] uVarArr) {
        this.f2227a = null;
        HashSet hashSet = new HashSet();
        this.f2230d = hashSet;
        this.f2231e = new HashSet();
        this.f2228b = 0;
        this.f2229c = 0;
        this.f2232f = new HashSet();
        hashSet.add(uVar);
        for (u uVar2 : uVarArr) {
            ii.e(uVar2, "Null interface");
        }
        Collections.addAll((HashSet) this.f2230d, uVarArr);
    }
}
