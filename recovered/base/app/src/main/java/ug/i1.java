package ug;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface i1 extends ag.f {
    p attachChild(r rVar);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    rg.j getChildren();

    r0 invokeOnCompletion(kg.c cVar);

    r0 invokeOnCompletion(boolean z2, boolean z8, kg.c cVar);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    Object join(ag.c cVar);

    boolean start();
}
