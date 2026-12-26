package kb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f25619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f25620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f25621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f25622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f25623i;
    public byte j;

    public final f0 a() {
        String str;
        if (this.j == 63 && (str = this.f25616b) != null) {
            return new f0(this.f25615a, str, this.f25617c, this.f25618d, this.f25619e, this.f25620f, this.f25621g, this.f25622h, this.f25623i);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.j & 1) == 0) {
            sb2.append(" pid");
        }
        if (this.f25616b == null) {
            sb2.append(" processName");
        }
        if ((this.j & 2) == 0) {
            sb2.append(" reasonCode");
        }
        if ((this.j & 4) == 0) {
            sb2.append(" importance");
        }
        if ((this.j & 8) == 0) {
            sb2.append(" pss");
        }
        if ((this.j & 16) == 0) {
            sb2.append(" rss");
        }
        if ((this.j & 32) == 0) {
            sb2.append(" timestamp");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }
}
