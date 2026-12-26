package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface e1 {
    boolean a();

    long c(n nVar, n nVar2, n nVar3);

    n d(long j, n nVar, n nVar2, n nVar3);

    default n g(n nVar, n nVar2, n nVar3) {
        return h(c(nVar, nVar2, nVar3), nVar, nVar2, nVar3);
    }

    n h(long j, n nVar, n nVar2, n nVar3);
}
