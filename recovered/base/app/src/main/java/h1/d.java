package h1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f22935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f22938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f22939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f22940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f22941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f22942i;
    public final ArrayList j;

    public d(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, int i4) {
        str = (i4 & 1) != 0 ? "" : str;
        f10 = (i4 & 2) != 0 ? 0.0f : f10;
        f11 = (i4 & 4) != 0 ? 0.0f : f11;
        f12 = (i4 & 8) != 0 ? 0.0f : f12;
        f13 = (i4 & 16) != 0 ? 1.0f : f13;
        f14 = (i4 & 32) != 0 ? 1.0f : f14;
        f15 = (i4 & 64) != 0 ? 0.0f : f15;
        f16 = (i4 & 128) != 0 ? 0.0f : f16;
        if ((i4 & 256) != 0) {
            int i10 = i0.f23008a;
            list = wf.t.f35060a;
        }
        ArrayList arrayList = new ArrayList();
        this.f22934a = str;
        this.f22935b = f10;
        this.f22936c = f11;
        this.f22937d = f12;
        this.f22938e = f13;
        this.f22939f = f14;
        this.f22940g = f15;
        this.f22941h = f16;
        this.f22942i = list;
        this.j = arrayList;
    }
}
