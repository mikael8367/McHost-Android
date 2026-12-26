package zd;

import com.google.android.gms.internal.ads.sy0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends sy0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37227e;

    public h(int i4, String str) {
        super(i4, 3);
        this.f37225c = str;
        this.f37227e = false;
        this.f37226d = 0;
    }

    public h(int i4, int i10, String str) {
        super(i4, 3);
        this.f37227e = true;
        this.f37226d = i10;
        this.f37225c = str;
    }
}
