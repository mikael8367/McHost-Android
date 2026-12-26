package t1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y1 implements s1.c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f32743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Float f32744c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f32745d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y1.h f32746e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y1.h f32747f = null;

    public y1(int i4, ArrayList arrayList) {
        this.f32742a = i4;
        this.f32743b = arrayList;
    }

    @Override // s1.c1
    public final boolean p() {
        return this.f32743b.contains(this);
    }
}
