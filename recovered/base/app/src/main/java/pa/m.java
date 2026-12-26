package pa;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class m {
    public static /* synthetic */ boolean a(Unsafe unsafe, r rVar, long j, f fVar, f fVar2) {
        while (!unsafe.compareAndSwapObject(rVar, j, fVar, fVar2)) {
            if (unsafe.getObject(rVar, j) != fVar) {
                return false;
            }
        }
        return true;
    }
}
