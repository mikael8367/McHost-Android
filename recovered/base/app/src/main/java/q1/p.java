package q1;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f30204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f30205c;

    public p(int i4, int i10, Map map) {
        this.f30203a = i4;
        this.f30204b = i10;
        this.f30205c = map;
    }

    @Override // q1.i0
    public final Map a() {
        return this.f30205c;
    }

    @Override // q1.i0
    public final int getHeight() {
        return this.f30204b;
    }

    @Override // q1.i0
    public final int getWidth() {
        return this.f30203a;
    }

    @Override // q1.i0
    public final void b() {
    }
}
