package h6;

import java.io.Closeable;
import sg.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f23112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f23114c;

    public b(d dVar, a aVar) {
        this.f23114c = dVar;
        this.f23112a = aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f23113b) {
            return;
        }
        this.f23113b = true;
        d dVar = this.f23114c;
        synchronized (dVar) {
            a aVar = this.f23112a;
            int i4 = aVar.f23110h - 1;
            aVar.f23110h = i4;
            if (i4 == 0 && aVar.f23108f) {
                i iVar = d.M;
                dVar.q0(aVar);
            }
        }
    }
}
