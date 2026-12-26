package zd;

import com.google.android.gms.internal.ads.sy0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends sy0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37229d;

    public i(int i4, int i10, int i11) throws id.e {
        super(i4, 3);
        if (i10 < 0 || i10 > 10 || i11 < 0 || i11 > 10) {
            throw id.e.a();
        }
        this.f37228c = i10;
        this.f37229d = i11;
    }
}
