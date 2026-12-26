package cb;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f3105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f3106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc.c f3107d;

    public /* synthetic */ e(g gVar, Runnable runnable, xc.c cVar, int i4) {
        this.f3104a = i4;
        this.f3105b = gVar;
        this.f3106c = runnable;
        this.f3107d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3104a) {
            case 0:
                ExecutorService executorService = this.f3105b.f3112a;
                final int i4 = 0;
                final Runnable runnable = this.f3106c;
                final xc.c cVar = this.f3107d;
                executorService.execute(new Runnable() { // from class: cb.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i4) {
                            case 0:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e10) {
                                    ((i) cVar.f35910b).l(e10);
                                    throw e10;
                                }
                            case 1:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e11) {
                                    ((i) cVar.f35910b).l(e11);
                                    return;
                                }
                            default:
                                Runnable runnable2 = runnable;
                                i iVar = (i) cVar.f35910b;
                                try {
                                    runnable2.run();
                                    iVar.k(null);
                                    return;
                                } catch (Exception e12) {
                                    iVar.l(e12);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                ExecutorService executorService2 = this.f3105b.f3112a;
                final int i10 = 2;
                final Runnable runnable2 = this.f3106c;
                final xc.c cVar2 = this.f3107d;
                executorService2.execute(new Runnable() { // from class: cb.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i10) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e10) {
                                    ((i) cVar2.f35910b).l(e10);
                                    throw e10;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e11) {
                                    ((i) cVar2.f35910b).l(e11);
                                    return;
                                }
                            default:
                                Runnable runnable3 = runnable2;
                                i iVar = (i) cVar2.f35910b;
                                try {
                                    runnable3.run();
                                    iVar.k(null);
                                    return;
                                } catch (Exception e12) {
                                    iVar.l(e12);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                ExecutorService executorService3 = this.f3105b.f3112a;
                final int i11 = 1;
                final Runnable runnable3 = this.f3106c;
                final xc.c cVar3 = this.f3107d;
                executorService3.execute(new Runnable() { // from class: cb.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i11) {
                            case 0:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e10) {
                                    ((i) cVar3.f35910b).l(e10);
                                    throw e10;
                                }
                            case 1:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e11) {
                                    ((i) cVar3.f35910b).l(e11);
                                    return;
                                }
                            default:
                                Runnable runnable4 = runnable3;
                                i iVar = (i) cVar3.f35910b;
                                try {
                                    runnable4.run();
                                    iVar.k(null);
                                    return;
                                } catch (Exception e12) {
                                    iVar.l(e12);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
