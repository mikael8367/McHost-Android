package pa;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class l {
    public static /* synthetic */ boolean a(Unsafe unsafe, r rVar, long j, q qVar, q qVar2) {
        while (!unsafe.compareAndSwapObject(rVar, j, qVar, qVar2)) {
            if (unsafe.getObject(rVar, j) != qVar) {
                return false;
            }
        }
        return true;
    }
}
