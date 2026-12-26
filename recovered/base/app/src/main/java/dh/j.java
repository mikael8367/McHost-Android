package dh;

import java.util.concurrent.atomic.AtomicReferenceArray;
import zg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f20332e;

    public j(long j, j jVar, int i4) {
        super(j, jVar, i4);
        this.f20332e = new AtomicReferenceArray(i.f20331f);
    }

    @Override // zg.r
    public final int g() {
        return i.f20331f;
    }

    @Override // zg.r
    public final void h(int i4, ag.h hVar) {
        this.f20332e.set(i4, i.f20330e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f37551c + ", hashCode=" + hashCode() + ']';
    }
}
