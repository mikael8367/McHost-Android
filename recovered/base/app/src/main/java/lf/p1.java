package lf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p1 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f27307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.x0 f27308c;

    public /* synthetic */ p1(List list, l0.x0 x0Var, int i4) {
        this.f27306a = i4;
        this.f27307b = list;
        this.f27308c = x0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27306a) {
            case 0:
                if (this.f27307b.contains(0)) {
                    u2.L(this.f27308c, 0);
                }
                break;
            case 1:
                if (this.f27307b.contains(1)) {
                    u2.L(this.f27308c, 1);
                }
                break;
            case 2:
                if (this.f27307b.contains(6)) {
                    u2.L(this.f27308c, 6);
                }
                break;
            case 3:
                if (this.f27307b.contains(2)) {
                    u2.L(this.f27308c, 2);
                }
                break;
            case 4:
                if (this.f27307b.contains(3)) {
                    u2.L(this.f27308c, 3);
                }
                break;
            case 5:
                if (this.f27307b.contains(4)) {
                    u2.L(this.f27308c, 4);
                }
                break;
            default:
                if (this.f27307b.contains(1)) {
                    u2.L(this.f27308c, 1);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
