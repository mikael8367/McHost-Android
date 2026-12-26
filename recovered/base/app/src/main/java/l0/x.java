package l0;

import android.view.Choreographer;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26469a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ug.m f26470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.c f26471c;

    public x(kg.c cVar, ug.m mVar) {
        this.f26470b = mVar;
        this.f26471c = cVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object objI;
        Object objI2;
        int i4 = this.f26469a;
        kg.c cVar = this.f26471c;
        ug.m mVar = this.f26470b;
        switch (i4) {
            case 0:
                y yVar = y.f26474a;
                try {
                    objI2 = cVar.invoke(Long.valueOf(j));
                } catch (Throwable th2) {
                    objI2 = n5.i(th2);
                }
                mVar.resumeWith(objI2);
                break;
            default:
                try {
                    objI = cVar.invoke(Long.valueOf(j));
                } catch (Throwable th3) {
                    objI = n5.i(th3);
                }
                mVar.resumeWith(objI);
                break;
        }
    }

    public x(ug.m mVar, c1 c1Var, kg.c cVar) {
        this.f26470b = mVar;
        this.f26471c = cVar;
    }
}
