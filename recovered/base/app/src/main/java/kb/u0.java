package kb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i2 f25849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f25850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f25851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f25852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j2 f25853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f25854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f25856h;

    public final v0 a() {
        i2 i2Var;
        if (this.f25856h == 1 && (i2Var = this.f25849a) != null) {
            return new v0(i2Var, this.f25850b, this.f25851c, this.f25852d, this.f25853e, this.f25854f, this.f25855g);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f25849a == null) {
            sb2.append(" execution");
        }
        if ((1 & this.f25856h) == 0) {
            sb2.append(" uiOrientation");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
