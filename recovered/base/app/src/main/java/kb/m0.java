package kb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f25722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f25723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b2 f25725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s2 f25726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r2 f25727i;
    public c2 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f25728k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f25730m;

    public final n0 a() {
        String str;
        String str2;
        b2 b2Var;
        if (this.f25730m == 7 && (str = this.f25719a) != null && (str2 = this.f25720b) != null && (b2Var = this.f25725g) != null) {
            return new n0(str, str2, this.f25721c, this.f25722d, this.f25723e, this.f25724f, b2Var, this.f25726h, this.f25727i, this.j, this.f25728k, this.f25729l);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f25719a == null) {
            sb2.append(" generator");
        }
        if (this.f25720b == null) {
            sb2.append(" identifier");
        }
        if ((this.f25730m & 1) == 0) {
            sb2.append(" startedAt");
        }
        if ((this.f25730m & 2) == 0) {
            sb2.append(" crashed");
        }
        if (this.f25725g == null) {
            sb2.append(" app");
        }
        if ((this.f25730m & 4) == 0) {
            sb2.append(" generatorType");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
