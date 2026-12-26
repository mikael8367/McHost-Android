package p2;

import android.os.Parcelable;
import android.util.SparseArray;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f29592b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(n nVar, int i4) {
        super(0);
        this.f29591a = i4;
        this.f29592b = nVar;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f29591a) {
            case 0:
                this.f29592b.getLayoutNode().x();
                return r.f34459a;
            case 1:
                n nVar = this.f29592b;
                if (nVar.f29597e && nVar.isAttachedToWindow()) {
                    nVar.getSnapshotObserver().a(nVar, b.f29573b, nVar.getUpdate());
                }
                return r.f34459a;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                this.f29592b.S.saveHierarchyState(sparseArray);
                return sparseArray;
            case 3:
                n nVar2 = this.f29592b;
                nVar2.getReleaseBlock().invoke(nVar2.S);
                n.l(nVar2);
                return r.f34459a;
            case 4:
                n nVar3 = this.f29592b;
                nVar3.getResetBlock().invoke(nVar3.S);
                return r.f34459a;
            default:
                n nVar4 = this.f29592b;
                nVar4.getUpdateBlock().invoke(nVar4.S);
                return r.f34459a;
        }
    }
}
