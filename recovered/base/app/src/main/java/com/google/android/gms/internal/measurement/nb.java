package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class nb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m6 f17489a;

    static {
        Object qVar;
        ((i) d.f17102a).getClass();
        AtomicReference atomicReference = m.f17438f;
        String strReplace = "Phlogger";
        if (atomicReference.get() != null) {
            o oVar = (o) atomicReference.get();
            qVar = new q("Phlogger", oVar.f17500a, oVar.f17501b, oVar.f17502c);
        } else {
            for (int i4 = 7; i4 >= 0; i4--) {
                char cCharAt = "Phlogger".charAt(i4);
                if (cCharAt == '$') {
                    strReplace = "Phlogger".replace('$', '.');
                    break;
                } else {
                    if (cCharAt == '.') {
                        break;
                    }
                }
            }
            m mVar = new m(strReplace);
            if (m.f17435c || m.f17436d) {
                mVar.f17441b = new p(strReplace);
            } else if (m.f17437e) {
                o oVar2 = q.f17563h;
                mVar.f17441b = new q(strReplace, Level.OFF, oVar2.f17501b, oVar2.f17502c);
            } else {
                mVar.f17441b = null;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = k.f17375a;
            concurrentLinkedQueue.offer(mVar);
            qVar = mVar;
            if (atomicReference.get() != null) {
                while (true) {
                    m mVar2 = (m) concurrentLinkedQueue.poll();
                    if (mVar2 == null) {
                        break;
                    }
                    o oVar3 = (o) atomicReference.get();
                    mVar2.f17441b = new q((String) mVar2.f17679a, oVar3.f17500a, oVar3.f17501b, oVar3.f17502c);
                }
                m.m();
                qVar = mVar;
            }
        }
        f17489a = new m6(qVar, 2);
    }
}
