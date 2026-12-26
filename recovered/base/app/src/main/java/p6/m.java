package p6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import java.util.Arrays;
import okhttp3.Headers;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f29703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap.Config f29704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorSpace f29705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q6.g f29706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q6.f f29707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f29709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f29711i;
    public final Headers j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p f29712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f29713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f29714m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f29715n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f29716o;

    public m(Context context, Bitmap.Config config, ColorSpace colorSpace, q6.g gVar, q6.f fVar, boolean z2, boolean z8, boolean z10, String str, Headers headers, p pVar, n nVar, b bVar, b bVar2, b bVar3) {
        this.f29703a = context;
        this.f29704b = config;
        this.f29705c = colorSpace;
        this.f29706d = gVar;
        this.f29707e = fVar;
        this.f29708f = z2;
        this.f29709g = z8;
        this.f29710h = z10;
        this.f29711i = str;
        this.j = headers;
        this.f29712k = pVar;
        this.f29713l = nVar;
        this.f29714m = bVar;
        this.f29715n = bVar2;
        this.f29716o = bVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.m.a(this.f29703a, mVar.f29703a) && this.f29704b == mVar.f29704b && kotlin.jvm.internal.m.a(this.f29705c, mVar.f29705c) && kotlin.jvm.internal.m.a(this.f29706d, mVar.f29706d) && this.f29707e == mVar.f29707e && this.f29708f == mVar.f29708f && this.f29709g == mVar.f29709g && this.f29710h == mVar.f29710h && kotlin.jvm.internal.m.a(this.f29711i, mVar.f29711i) && kotlin.jvm.internal.m.a(this.j, mVar.j) && kotlin.jvm.internal.m.a(this.f29712k, mVar.f29712k) && kotlin.jvm.internal.m.a(this.f29713l, mVar.f29713l) && this.f29714m == mVar.f29714m && this.f29715n == mVar.f29715n && this.f29716o == mVar.f29716o;
    }

    public final int hashCode() {
        int iHashCode = (this.f29704b.hashCode() + (this.f29703a.hashCode() * 31)) * 31;
        ColorSpace colorSpace = this.f29705c;
        int iF = f0.f(f0.f(f0.f((this.f29707e.hashCode() + ((this.f29706d.hashCode() + ((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.f29708f), 31, this.f29709g), 31, this.f29710h);
        String str = this.f29711i;
        return this.f29716o.hashCode() + ((this.f29715n.hashCode() + ((this.f29714m.hashCode() + l.c.c(l.c.c((((iF + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.j.f28950a)) * 31, 31, this.f29712k.f29727a), 31, this.f29713l.f29718a)) * 31)) * 31);
    }
}
