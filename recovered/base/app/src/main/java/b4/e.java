package b4;

import android.os.Build;
import cf.t5;
import cf.x5;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends t5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f1955h;

    public e(f fVar) {
        this.f1955h = fVar;
    }

    @Override // cf.t5
    public final void n(Throwable th2) {
        ((j) this.f1955h.f1958c).e(th2);
    }

    @Override // cf.t5
    public final void o(ic.v vVar) {
        f fVar = this.f1955h;
        fVar.f1957b = vVar;
        ic.v vVar2 = (ic.v) fVar.f1957b;
        j jVar = (j) fVar.f1958c;
        fVar.f1956a = new k9.e(vVar2, jVar.f1966g, jVar.f1968i, Build.VERSION.SDK_INT >= 34 ? p.a() : x5.h());
        j jVar2 = (j) fVar.f1958c;
        jVar2.getClass();
        ArrayList arrayList = new ArrayList();
        jVar2.f1960a.writeLock().lock();
        try {
            jVar2.f1962c = 1;
            arrayList.addAll(jVar2.f1961b);
            jVar2.f1961b.clear();
            jVar2.f1960a.writeLock().unlock();
            jVar2.f1963d.post(new b3.a(arrayList, jVar2.f1962c, (Throwable) null));
        } catch (Throwable th2) {
            jVar2.f1960a.writeLock().unlock();
            throw th2;
        }
    }
}
