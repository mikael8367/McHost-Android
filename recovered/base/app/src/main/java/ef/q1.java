package ef;

import com.google.protobuf.CodedOutputStream;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f21088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f21089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f21090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f21092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f21093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f21094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f21095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f21096i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f21097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f21098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f21099m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f21100n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h f21101o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f21102p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f21103q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Set f21104r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f21105s;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ q1(boolean z2, boolean z8, String str, boolean z10, Set set, long j, int i4) {
        boolean z11 = (i4 & 1) != 0 ? true : z2;
        boolean z12 = (i4 & 32) != 0 ? false : z8;
        long j10 = (i4 & 262144) != 0 ? 0L : j;
        wf.u uVar = wf.u.f35061a;
        wf.t tVar = wf.t.f35060a;
        this(z11, false, uVar, null, tVar, z12, false, 0, null, "", "mchostapp.com", false, 0, tVar, null, str, z10, set, j10);
    }

    public static q1 a(q1 q1Var, boolean z2, boolean z8, Map map, String str, List list, boolean z10, boolean z11, int i4, String str2, String str3, String str4, int i10, List list2, h hVar, String str5, boolean z12, Set set, long j, int i11) {
        boolean z13 = (i11 & 1) != 0 ? q1Var.f21088a : z2;
        boolean z14 = (i11 & 2) != 0 ? q1Var.f21089b : z8;
        Map prices = (i11 & 4) != 0 ? q1Var.f21090c : map;
        String str6 = (i11 & 8) != 0 ? q1Var.f21091d : str;
        List premiumPlans = (i11 & 16) != 0 ? q1Var.f21092e : list;
        boolean z15 = (i11 & 32) != 0 ? q1Var.f21093f : z10;
        boolean z16 = (i11 & 64) != 0 ? q1Var.f21094g : z11;
        int i12 = (i11 & 128) != 0 ? q1Var.f21095h : i4;
        String str7 = (i11 & 256) != 0 ? q1Var.f21096i : str2;
        String addressLabel = (i11 & 512) != 0 ? q1Var.j : str3;
        String addressDomain = (i11 & 1024) != 0 ? q1Var.f21097k : str4;
        boolean z17 = (i11 & 2048) != 0 ? q1Var.f21098l : true;
        int i13 = (i11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? q1Var.f21099m : i10;
        List gifts = (i11 & 8192) != 0 ? q1Var.f21100n : list2;
        boolean z18 = z13;
        h hVar2 = (i11 & 16384) != 0 ? q1Var.f21101o : hVar;
        String str8 = (i11 & 32768) != 0 ? q1Var.f21102p : str5;
        boolean z19 = (i11 & 65536) != 0 ? q1Var.f21103q : z12;
        Set set2 = (i11 & 131072) != 0 ? q1Var.f21104r : set;
        h hVar3 = hVar2;
        long j10 = (i11 & 262144) != 0 ? q1Var.f21105s : j;
        q1Var.getClass();
        kotlin.jvm.internal.m.f(prices, "prices");
        kotlin.jvm.internal.m.f(premiumPlans, "premiumPlans");
        kotlin.jvm.internal.m.f(addressLabel, "addressLabel");
        kotlin.jvm.internal.m.f(addressDomain, "addressDomain");
        kotlin.jvm.internal.m.f(gifts, "gifts");
        return new q1(z18, z14, prices, str6, premiumPlans, z15, z16, i12, str7, addressLabel, addressDomain, z17, i13, gifts, hVar3, str8, z19, set2, j10);
    }

    public final boolean b() {
        String str;
        Set set = k.f21006a;
        if (!this.f21103q || (str = this.f21102p) == null) {
            return false;
        }
        Set set2 = this.f21104r;
        if (set2 == null) {
            set2 = k.f21006a;
        }
        String string = sg.k.V0(str).toString();
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.m.e(ROOT, "ROOT");
        String upperCase = string.toUpperCase(ROOT);
        kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
        return set2.contains(upperCase);
    }

    public final List c() {
        return this.f21092e;
    }

    public final Map d() {
        return this.f21090c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return this.f21088a == q1Var.f21088a && this.f21089b == q1Var.f21089b && kotlin.jvm.internal.m.a(this.f21090c, q1Var.f21090c) && kotlin.jvm.internal.m.a(this.f21091d, q1Var.f21091d) && kotlin.jvm.internal.m.a(this.f21092e, q1Var.f21092e) && this.f21093f == q1Var.f21093f && this.f21094g == q1Var.f21094g && this.f21095h == q1Var.f21095h && kotlin.jvm.internal.m.a(this.f21096i, q1Var.f21096i) && kotlin.jvm.internal.m.a(this.j, q1Var.j) && kotlin.jvm.internal.m.a(this.f21097k, q1Var.f21097k) && this.f21098l == q1Var.f21098l && this.f21099m == q1Var.f21099m && kotlin.jvm.internal.m.a(this.f21100n, q1Var.f21100n) && kotlin.jvm.internal.m.a(this.f21101o, q1Var.f21101o) && kotlin.jvm.internal.m.a(this.f21102p, q1Var.f21102p) && this.f21103q == q1Var.f21103q && kotlin.jvm.internal.m.a(this.f21104r, q1Var.f21104r) && this.f21105s == q1Var.f21105s;
    }

    public final int hashCode() {
        int iC = l.c.c(s.f0.f(Boolean.hashCode(this.f21088a) * 31, 31, this.f21089b), 31, this.f21090c);
        String str = this.f21091d;
        int iU = com.google.android.recaptcha.internal.a.u(this.f21095h, s.f0.f(s.f0.f(com.google.android.recaptcha.internal.a.e(this.f21092e, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f21093f), 31, this.f21094g), 31);
        String str2 = this.f21096i;
        int iE = com.google.android.recaptcha.internal.a.e(this.f21100n, com.google.android.recaptcha.internal.a.u(this.f21099m, s.f0.f(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d((iU + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.j), 31, this.f21097k), 31, this.f21098l), 31), 31);
        h hVar = this.f21101o;
        int iHashCode = (iE + (hVar == null ? 0 : hVar.hashCode())) * 31;
        String str3 = this.f21102p;
        int iF = s.f0.f((iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f21103q);
        Set set = this.f21104r;
        return Long.hashCode(this.f21105s) + ((iF + (set != null ? set.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShopState(loading=");
        sb2.append(this.f21088a);
        sb2.append(", busy=");
        sb2.append(this.f21089b);
        sb2.append(", prices=");
        sb2.append(this.f21090c);
        sb2.append(", premiumPrice=");
        sb2.append(this.f21091d);
        sb2.append(", premiumPlans=");
        sb2.append(this.f21092e);
        sb2.append(", signedIn=");
        sb2.append(this.f21093f);
        sb2.append(", accountReady=");
        sb2.append(this.f21094g);
        sb2.append(", extraSlots=");
        sb2.append(this.f21095h);
        sb2.append(", message=");
        sb2.append(this.f21096i);
        sb2.append(", addressLabel=");
        sb2.append(this.j);
        sb2.append(", addressDomain=");
        sb2.append(this.f21097k);
        sb2.append(", addressLoaded=");
        sb2.append(this.f21098l);
        sb2.append(", adsThisWeek=");
        sb2.append(this.f21099m);
        sb2.append(", gifts=");
        sb2.append(this.f21100n);
        sb2.append(", newGift=");
        sb2.append(this.f21101o);
        sb2.append(", priceCurrency=");
        sb2.append(this.f21102p);
        sb2.append(", passFirstFlag=");
        sb2.append(this.f21103q);
        sb2.append(", passFirstCurrencies=");
        sb2.append(this.f21104r);
        sb2.append(", paidPassEnd=");
        return s.f0.p(sb2, this.f21105s, ')');
    }

    public q1(boolean z2, boolean z8, Map map, String str, List list, boolean z10, boolean z11, int i4, String str2, String str3, String str4, boolean z12, int i10, List list2, h hVar, String str5, boolean z13, Set set, long j) {
        this.f21088a = z2;
        this.f21089b = z8;
        this.f21090c = map;
        this.f21091d = str;
        this.f21092e = list;
        this.f21093f = z10;
        this.f21094g = z11;
        this.f21095h = i4;
        this.f21096i = str2;
        this.j = str3;
        this.f21097k = str4;
        this.f21098l = z12;
        this.f21099m = i10;
        this.f21100n = list2;
        this.f21101o = hVar;
        this.f21102p = str5;
        this.f21103q = z13;
        this.f21104r = set;
        this.f21105s = j;
    }
}
