package gf;

import cf.cc;
import cf.dc;
import cf.u8;
import cf.y7;
import com.google.protobuf.CodedOutputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cf.c0 f22489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u8 f22490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f22491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f22494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final cc f22496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f22497i;
    public final dc j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f22498k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f22499l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f22500m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f22501n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List f22502o;

    public /* synthetic */ j() {
        cf.c0 c0Var = new cf.c0(null, false, 127);
        wf.t tVar = wf.t.f35060a;
        this(c0Var, null, tVar, false, null, false, 0, null, tVar, null, false, null, null, null, false, tVar);
    }

    public static j a(j jVar, cf.c0 c0Var, u8 u8Var, List list, boolean z2, String str, boolean z8, int i4, cc ccVar, List list2, dc dcVar, boolean z10, String str2, String str3, boolean z11, List list3, int i10) {
        cf.c0 query = (i10 & 1) != 0 ? jVar.f22489a : c0Var;
        u8 u8Var2 = (i10 & 2) != 0 ? jVar.f22490b : u8Var;
        List projects = (i10 & 4) != 0 ? jVar.f22491c : list;
        boolean z12 = (i10 & 8) != 0 ? jVar.f22492d : z2;
        String str4 = (i10 & 16) != 0 ? jVar.f22493e : str;
        boolean z13 = (i10 & 32) != 0 ? jVar.f22494f : z8;
        int i11 = (i10 & 64) != 0 ? jVar.f22495g : i4;
        cc ccVar2 = (i10 & 128) != 0 ? jVar.f22496h : ccVar;
        List releases = (i10 & 256) != 0 ? jVar.f22497i : list2;
        dc dcVar2 = (i10 & 512) != 0 ? jVar.j : dcVar;
        boolean z14 = (i10 & 1024) != 0 ? jVar.f22498k : z10;
        String str5 = (i10 & 2048) != 0 ? jVar.f22499l : str2;
        if ((i10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
            jVar.getClass();
        }
        String str6 = (i10 & 8192) != 0 ? jVar.f22500m : str3;
        boolean z15 = (i10 & 16384) != 0 ? jVar.f22501n : z11;
        List versions = (i10 & 32768) != 0 ? jVar.f22502o : list3;
        jVar.getClass();
        kotlin.jvm.internal.m.f(query, "query");
        kotlin.jvm.internal.m.f(projects, "projects");
        kotlin.jvm.internal.m.f(releases, "releases");
        kotlin.jvm.internal.m.f(versions, "versions");
        return new j(query, u8Var2, projects, z12, str4, z13, i11, ccVar2, releases, dcVar2, z14, str5, null, str6, z15, versions);
    }

    public final String b() {
        return this.f22493e;
    }

    public final String c() {
        return this.f22499l;
    }

    public final boolean d() {
        return (this.j == null || this.f22498k) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.m.a(this.f22489a, jVar.f22489a) && this.f22490b == jVar.f22490b && kotlin.jvm.internal.m.a(this.f22491c, jVar.f22491c) && this.f22492d == jVar.f22492d && kotlin.jvm.internal.m.a(this.f22493e, jVar.f22493e) && this.f22494f == jVar.f22494f && this.f22495g == jVar.f22495g && kotlin.jvm.internal.m.a(this.f22496h, jVar.f22496h) && kotlin.jvm.internal.m.a(this.f22497i, jVar.f22497i) && kotlin.jvm.internal.m.a(this.j, jVar.j) && this.f22498k == jVar.f22498k && kotlin.jvm.internal.m.a(this.f22499l, jVar.f22499l) && kotlin.jvm.internal.m.a(null, null) && kotlin.jvm.internal.m.a(this.f22500m, jVar.f22500m) && this.f22501n == jVar.f22501n && kotlin.jvm.internal.m.a(this.f22502o, jVar.f22502o);
    }

    public final int hashCode() {
        int iHashCode = this.f22489a.hashCode() * 31;
        u8 u8Var = this.f22490b;
        int iF = s.f0.f(com.google.android.recaptcha.internal.a.e(this.f22491c, (iHashCode + (u8Var == null ? 0 : u8Var.hashCode())) * 31, 31), 31, this.f22492d);
        String str = this.f22493e;
        int iU = com.google.android.recaptcha.internal.a.u(this.f22495g, s.f0.f((iF + (str == null ? 0 : str.hashCode())) * 31, 31, this.f22494f), 31);
        cc ccVar = this.f22496h;
        int iE = com.google.android.recaptcha.internal.a.e(this.f22497i, (iU + (ccVar == null ? 0 : ccVar.hashCode())) * 31, 31);
        dc dcVar = this.j;
        int iF2 = s.f0.f((iE + (dcVar == null ? 0 : dcVar.hashCode())) * 31, 31, this.f22498k);
        String str2 = this.f22499l;
        int iHashCode2 = (((iF2 + (str2 == null ? 0 : str2.hashCode())) * 31) + 0) * 31;
        String str3 = this.f22500m;
        return this.f22502o.hashCode() + s.f0.f((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f22501n);
    }

    public final String toString() {
        return "ModpackCatalogState(query=" + this.f22489a + ", source=" + this.f22490b + ", projects=" + this.f22491c + ", loading=" + this.f22492d + ", error=" + this.f22493e + ", more=" + this.f22494f + ", total=" + this.f22495g + ", project=" + this.f22496h + ", releases=" + this.f22497i + ", selected=" + this.j + ", resolving=" + this.f22498k + ", installationId=" + this.f22499l + ", inspection=" + ((Object) null) + ", manualName=" + this.f22500m + ", manualBusy=" + this.f22501n + ", versions=" + this.f22502o + ')';
    }

    public j(cf.c0 c0Var, u8 u8Var, List list, boolean z2, String str, boolean z8, int i4, cc ccVar, List list2, dc dcVar, boolean z10, String str2, y7 y7Var, String str3, boolean z11, List list3) {
        this.f22489a = c0Var;
        this.f22490b = u8Var;
        this.f22491c = list;
        this.f22492d = z2;
        this.f22493e = str;
        this.f22494f = z8;
        this.f22495g = i4;
        this.f22496h = ccVar;
        this.f22497i = list2;
        this.j = dcVar;
        this.f22498k = z10;
        this.f22499l = str2;
        this.f22500m = str3;
        this.f22501n = z11;
        this.f22502o = list3;
    }
}
