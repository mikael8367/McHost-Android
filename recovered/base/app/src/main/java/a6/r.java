package a6;

import androidx.work.OverwritingInputMerger;
import cf.pc;
import com.google.protobuf.CodedOutputStream;
import r5.e0;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f220y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final o f221z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e0 f223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r5.i f226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r5.i f227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f230i;
    public r5.e j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f231k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f232l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f233m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f234n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f235o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f236p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f237q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f238r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f239s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f240t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f241u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f242v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f243w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f244x;

    static {
        String strG = r5.v.g("WorkSpec");
        kotlin.jvm.internal.m.e(strG, "tagWithPrefix(\"WorkSpec\")");
        f220y = strG;
        f221z = new o(0);
    }

    public r(String id2, e0 state, String workerClassName, String inputMergerClassName, r5.i input, r5.i output, long j, long j10, long j11, r5.e constraints, int i4, int i10, long j12, long j13, long j14, long j15, boolean z2, int i11, int i12, int i13, long j16, int i14, int i15, String str) {
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(state, "state");
        kotlin.jvm.internal.m.f(workerClassName, "workerClassName");
        kotlin.jvm.internal.m.f(inputMergerClassName, "inputMergerClassName");
        kotlin.jvm.internal.m.f(input, "input");
        kotlin.jvm.internal.m.f(output, "output");
        kotlin.jvm.internal.m.f(constraints, "constraints");
        com.google.android.recaptcha.internal.a.r(i10, "backoffPolicy");
        com.google.android.recaptcha.internal.a.r(i11, "outOfQuotaPolicy");
        this.f222a = id2;
        this.f223b = state;
        this.f224c = workerClassName;
        this.f225d = inputMergerClassName;
        this.f226e = input;
        this.f227f = output;
        this.f228g = j;
        this.f229h = j10;
        this.f230i = j11;
        this.j = constraints;
        this.f231k = i4;
        this.f232l = i10;
        this.f233m = j12;
        this.f234n = j13;
        this.f235o = j14;
        this.f236p = j15;
        this.f237q = z2;
        this.f238r = i11;
        this.f239s = i12;
        this.f240t = i13;
        this.f241u = j16;
        this.f242v = i14;
        this.f243w = i15;
        this.f244x = str;
    }

    public final long a() {
        return pc.d(this.f223b == e0.f31434a && this.f231k > 0, this.f231k, this.f232l, this.f233m, this.f234n, this.f239s, c(), this.f228g, this.f230i, this.f229h, this.f241u);
    }

    public final boolean b() {
        return !kotlin.jvm.internal.m.a(r5.e.j, this.j);
    }

    public final boolean c() {
        return this.f229h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.m.a(this.f222a, rVar.f222a) && this.f223b == rVar.f223b && kotlin.jvm.internal.m.a(this.f224c, rVar.f224c) && kotlin.jvm.internal.m.a(this.f225d, rVar.f225d) && kotlin.jvm.internal.m.a(this.f226e, rVar.f226e) && kotlin.jvm.internal.m.a(this.f227f, rVar.f227f) && this.f228g == rVar.f228g && this.f229h == rVar.f229h && this.f230i == rVar.f230i && kotlin.jvm.internal.m.a(this.j, rVar.j) && this.f231k == rVar.f231k && this.f232l == rVar.f232l && this.f233m == rVar.f233m && this.f234n == rVar.f234n && this.f235o == rVar.f235o && this.f236p == rVar.f236p && this.f237q == rVar.f237q && this.f238r == rVar.f238r && this.f239s == rVar.f239s && this.f240t == rVar.f240t && this.f241u == rVar.f241u && this.f242v == rVar.f242v && this.f243w == rVar.f243w && kotlin.jvm.internal.m.a(this.f244x, rVar.f244x);
    }

    public final int hashCode() {
        int iU = com.google.android.recaptcha.internal.a.u(this.f243w, com.google.android.recaptcha.internal.a.u(this.f242v, f0.g(com.google.android.recaptcha.internal.a.u(this.f240t, com.google.android.recaptcha.internal.a.u(this.f239s, (t.f.d(this.f238r) + f0.f(f0.g(f0.g(f0.g(f0.g((t.f.d(this.f232l) + com.google.android.recaptcha.internal.a.u(this.f231k, (this.j.hashCode() + f0.g(f0.g(f0.g((this.f227f.hashCode() + ((this.f226e.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d((this.f223b.hashCode() + (this.f222a.hashCode() * 31)) * 31, 31, this.f224c), 31, this.f225d)) * 31)) * 31, this.f228g, 31), this.f229h, 31), this.f230i, 31)) * 31, 31)) * 31, this.f233m, 31), this.f234n, 31), this.f235o, 31), this.f236p, 31), 31, this.f237q)) * 31, 31), 31), this.f241u, 31), 31), 31);
        String str = this.f244x;
        return iU + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.c.m(new StringBuilder("{WorkSpec: "), this.f222a, '}');
    }

    public /* synthetic */ r(String str, e0 e0Var, String str2, String str3, r5.i iVar, r5.i iVar2, long j, long j10, long j11, r5.e eVar, int i4, int i10, long j12, long j13, long j14, long j15, boolean z2, int i11, int i12, long j16, int i13, int i14, String str4, int i15) {
        this(str, (i15 & 2) != 0 ? e0.f31434a : e0Var, str2, (i15 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i15 & 16) != 0 ? r5.i.f31461b : iVar, (i15 & 32) != 0 ? r5.i.f31461b : iVar2, (i15 & 64) != 0 ? 0L : j, (i15 & 128) != 0 ? 0L : j10, (i15 & 256) != 0 ? 0L : j11, (i15 & 512) != 0 ? r5.e.j : eVar, (i15 & 1024) != 0 ? 0 : i4, (i15 & 2048) != 0 ? 1 : i10, (i15 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? 30000L : j12, (i15 & 8192) != 0 ? -1L : j13, (i15 & 16384) != 0 ? 0L : j14, (32768 & i15) != 0 ? -1L : j15, (65536 & i15) != 0 ? false : z2, (131072 & i15) != 0 ? 1 : i11, (262144 & i15) != 0 ? 0 : i12, 0, (1048576 & i15) != 0 ? Long.MAX_VALUE : j16, (2097152 & i15) != 0 ? 0 : i13, (4194304 & i15) != 0 ? -256 : i14, (i15 & 8388608) != 0 ? null : str4);
    }
}
