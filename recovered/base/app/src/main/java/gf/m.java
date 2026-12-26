package gf;

import cf.ae;
import cf.ke;
import cf.le;
import cf.xd;
import com.google.protobuf.CodedOutputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f22632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f22637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ae f22638i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f22639k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f22640l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f22641m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f22642n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f22643o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final List f22644p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Map f22645q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f22646r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f22647s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f22648t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final List f22649u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final cf.l0 f22650v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final List f22651w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f22652x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ke f22653y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final xd f22654z;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ m(String str, int i4) {
        String str2 = (i4 & 1) != 0 ? "" : str;
        xd xdVar = xd.f5285c;
        wf.t tVar = wf.t.f35060a;
        this(str2, "", tVar, 0, 0, 0, false, null, null, false, false, null, tVar, false, 0L, tVar, wf.u.f35061a, false, true, false, tVar, null, tVar, null, null, xdVar);
    }

    public static m a(m mVar, String str, List list, int i4, int i10, int i11, boolean z2, String str2, ae aeVar, boolean z8, boolean z10, String str3, List list2, long j, List list3, Map map, boolean z11, boolean z12, boolean z13, List list4, cf.l0 l0Var, List list5, String str4, ke keVar, xd xdVar, int i12) {
        String server = mVar.f22630a;
        String query = (i12 & 2) != 0 ? mVar.f22631b : str;
        List hits = (i12 & 4) != 0 ? mVar.f22632c : list;
        int i13 = (i12 & 8) != 0 ? mVar.f22633d : i4;
        int i14 = (i12 & 16) != 0 ? mVar.f22634e : i10;
        int i15 = (i12 & 32) != 0 ? mVar.f22635f : i11;
        boolean z14 = (i12 & 64) != 0 ? mVar.f22636g : z2;
        String str5 = (i12 & 128) != 0 ? mVar.f22637h : str2;
        ae aeVar2 = (i12 & 256) != 0 ? mVar.f22638i : aeVar;
        boolean z15 = (i12 & 512) != 0 ? mVar.j : z8;
        boolean z16 = (i12 & 1024) != 0 ? mVar.f22639k : z10;
        String str6 = (i12 & 2048) != 0 ? mVar.f22640l : str3;
        List installed = (i12 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? mVar.f22641m : list2;
        boolean z17 = (i12 & 8192) != 0 ? mVar.f22642n : true;
        int i16 = i13;
        int i17 = i14;
        long j10 = (i12 & 16384) != 0 ? mVar.f22643o : j;
        List manual = (i12 & 32768) != 0 ? mVar.f22644p : list3;
        long j11 = j10;
        Map updates = (i12 & 65536) != 0 ? mVar.f22645q : map;
        boolean z18 = (i12 & 131072) != 0 ? mVar.f22646r : z11;
        boolean z19 = (i12 & 262144) != 0 ? mVar.f22647s : z12;
        boolean z20 = (i12 & 524288) != 0 ? mVar.f22648t : z13;
        List cfHits = (i12 & 1048576) != 0 ? mVar.f22649u : list4;
        int i18 = i15;
        cf.l0 l0Var2 = (i12 & 2097152) != 0 ? mVar.f22650v : l0Var;
        List cfInstalled = (i12 & 4194304) != 0 ? mVar.f22651w : list5;
        boolean z21 = z14;
        String str7 = (i12 & 8388608) != 0 ? mVar.f22652x : str4;
        ke keVar2 = (i12 & 16777216) != 0 ? mVar.f22653y : keVar;
        xd category = (i12 & 33554432) != 0 ? mVar.f22654z : xdVar;
        mVar.getClass();
        kotlin.jvm.internal.m.f(server, "server");
        kotlin.jvm.internal.m.f(query, "query");
        kotlin.jvm.internal.m.f(hits, "hits");
        kotlin.jvm.internal.m.f(installed, "installed");
        kotlin.jvm.internal.m.f(manual, "manual");
        kotlin.jvm.internal.m.f(updates, "updates");
        kotlin.jvm.internal.m.f(cfHits, "cfHits");
        kotlin.jvm.internal.m.f(cfInstalled, "cfInstalled");
        kotlin.jvm.internal.m.f(category, "category");
        return new m(server, query, hits, i16, i17, i18, z21, str5, aeVar2, z15, z16, str6, installed, z17, j11, manual, updates, z18, z19, z20, cfHits, l0Var2, cfInstalled, str7, keVar2, category);
    }

    public final m b(le leVar) {
        ke keVar = this.f22653y;
        ke keVar2 = (keVar == null || !v6.a.r(leVar, this.f22631b).contains(keVar)) ? null : keVar;
        xd xdVar = this.f22654z;
        xd xdVar2 = xdVar.a(leVar) ? xdVar : null;
        if (xdVar2 == null) {
            xdVar2 = xd.f5285c;
        }
        return a(this, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, keVar2, xdVar2, 16777215);
    }

    public final ke c() {
        le leVarE = e();
        String query = this.f22631b;
        kotlin.jvm.internal.m.f(query, "query");
        ke keVar = this.f22653y;
        if (keVar != null) {
            if (!v6.a.r(leVarE, query).contains(keVar)) {
                keVar = null;
            }
            if (keVar != null) {
                return keVar;
            }
        }
        return (leVarE == le.f4260c || sg.k.s0(query)) ? ke.f4158b : ke.f4157a;
    }

    public final boolean d() {
        if (e() != le.f4258a) {
            return true;
        }
        ke keVarC = c();
        le leVarE = e();
        String query = this.f22631b;
        kotlin.jvm.internal.m.f(query, "query");
        return (keVarC == ((leVarE == le.f4260c || sg.k.s0(query)) ? ke.f4158b : ke.f4157a) && this.f22654z == xd.f5285c) ? false : true;
    }

    public final le e() {
        if (this.f22648t) {
            return le.f4260c;
        }
        return this.f22647s ? le.f4258a : le.f4259b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.m.a(this.f22630a, mVar.f22630a) && kotlin.jvm.internal.m.a(this.f22631b, mVar.f22631b) && kotlin.jvm.internal.m.a(this.f22632c, mVar.f22632c) && this.f22633d == mVar.f22633d && this.f22634e == mVar.f22634e && this.f22635f == mVar.f22635f && this.f22636g == mVar.f22636g && kotlin.jvm.internal.m.a(this.f22637h, mVar.f22637h) && kotlin.jvm.internal.m.a(this.f22638i, mVar.f22638i) && this.j == mVar.j && this.f22639k == mVar.f22639k && kotlin.jvm.internal.m.a(this.f22640l, mVar.f22640l) && kotlin.jvm.internal.m.a(this.f22641m, mVar.f22641m) && this.f22642n == mVar.f22642n && this.f22643o == mVar.f22643o && kotlin.jvm.internal.m.a(this.f22644p, mVar.f22644p) && kotlin.jvm.internal.m.a(this.f22645q, mVar.f22645q) && this.f22646r == mVar.f22646r && this.f22647s == mVar.f22647s && this.f22648t == mVar.f22648t && kotlin.jvm.internal.m.a(this.f22649u, mVar.f22649u) && kotlin.jvm.internal.m.a(this.f22650v, mVar.f22650v) && kotlin.jvm.internal.m.a(this.f22651w, mVar.f22651w) && kotlin.jvm.internal.m.a(this.f22652x, mVar.f22652x) && this.f22653y == mVar.f22653y && this.f22654z == mVar.f22654z;
    }

    public final int hashCode() {
        int iF = s.f0.f(com.google.android.recaptcha.internal.a.u(this.f22635f, com.google.android.recaptcha.internal.a.u(this.f22634e, com.google.android.recaptcha.internal.a.u(this.f22633d, com.google.android.recaptcha.internal.a.e(this.f22632c, com.google.android.recaptcha.internal.a.d(this.f22630a.hashCode() * 31, 31, this.f22631b), 31), 31), 31), 31), 31, this.f22636g);
        String str = this.f22637h;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        ae aeVar = this.f22638i;
        int iF2 = s.f0.f(s.f0.f((iHashCode + (aeVar == null ? 0 : aeVar.hashCode())) * 31, 31, this.j), 31, this.f22639k);
        String str2 = this.f22640l;
        int iE = com.google.android.recaptcha.internal.a.e(this.f22649u, s.f0.f(s.f0.f(s.f0.f(l.c.c(com.google.android.recaptcha.internal.a.e(this.f22644p, s.f0.g(s.f0.f(com.google.android.recaptcha.internal.a.e(this.f22641m, (iF2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.f22642n), this.f22643o, 31), 31), 31, this.f22645q), 31, this.f22646r), 31, this.f22647s), 31, this.f22648t), 31);
        cf.l0 l0Var = this.f22650v;
        int iE2 = com.google.android.recaptcha.internal.a.e(this.f22651w, (iE + (l0Var == null ? 0 : l0Var.hashCode())) * 31, 31);
        String str3 = this.f22652x;
        int iHashCode2 = (iE2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ke keVar = this.f22653y;
        return this.f22654z.hashCode() + ((iHashCode2 + (keVar != null ? keVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PluginUiState(server=" + this.f22630a + ", query=" + this.f22631b + ", hits=" + this.f22632c + ", total=" + this.f22633d + ", nextOffset=" + this.f22634e + ", pageOffset=" + this.f22635f + ", loading=" + this.f22636g + ", error=" + this.f22637h + ", detail=" + this.f22638i + ", detailLoading=" + this.j + ", installing=" + this.f22639k + ", progress=" + this.f22640l + ", installed=" + this.f22641m + ", changed=" + this.f22642n + ", pendingChanges=" + this.f22643o + ", manual=" + this.f22644p + ", updates=" + this.f22645q + ", checking=" + this.f22646r + ", verifiedOnly=" + this.f22647s + ", curseForge=" + this.f22648t + ", cfHits=" + this.f22649u + ", cfDetail=" + this.f22650v + ", cfInstalled=" + this.f22651w + ", cfWeb=" + this.f22652x + ", sort=" + this.f22653y + ", category=" + this.f22654z + ')';
    }

    public m(String server, String str, List list, int i4, int i10, int i11, boolean z2, String str2, ae aeVar, boolean z8, boolean z10, String str3, List list2, boolean z11, long j, List list3, Map map, boolean z12, boolean z13, boolean z14, List list4, cf.l0 l0Var, List list5, String str4, ke keVar, xd xdVar) {
        kotlin.jvm.internal.m.f(server, "server");
        this.f22630a = server;
        this.f22631b = str;
        this.f22632c = list;
        this.f22633d = i4;
        this.f22634e = i10;
        this.f22635f = i11;
        this.f22636g = z2;
        this.f22637h = str2;
        this.f22638i = aeVar;
        this.j = z8;
        this.f22639k = z10;
        this.f22640l = str3;
        this.f22641m = list2;
        this.f22642n = z11;
        this.f22643o = j;
        this.f22644p = list3;
        this.f22645q = map;
        this.f22646r = z12;
        this.f22647s = z13;
        this.f22648t = z14;
        this.f22649u = list4;
        this.f22650v = l0Var;
        this.f22651w = list5;
        this.f22652x = str4;
        this.f22653y = keVar;
        this.f22654z = xdVar;
    }
}
