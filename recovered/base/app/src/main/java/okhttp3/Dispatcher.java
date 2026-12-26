package okhttp3;

import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import nh.a;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Dispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f28934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f28935b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f28936c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f28937d = new ArrayDeque();

    public final void a(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        c();
    }

    public final void b(RealCall.AsyncCall asyncCall) {
        asyncCall.f29143b.decrementAndGet();
        a(this.f28936c, asyncCall);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067 A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:22:0x0063, B:24:0x0067, B:27:0x009b), top: B:53:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0067, please report this as an issue */
    public final void c() {
        int size;
        boolean z2;
        int i4;
        RealCall.AsyncCall asyncCall;
        byte[] bArr = Util.f29067a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f28935b.iterator();
                m.e(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    RealCall.AsyncCall asyncCall2 = (RealCall.AsyncCall) it.next();
                    if (this.f28936c.size() >= 64) {
                        break;
                    }
                    if (asyncCall2.f29143b.get() < 5) {
                        it.remove();
                        asyncCall2.f29143b.incrementAndGet();
                        arrayList.add(asyncCall2);
                        this.f28936c.add(asyncCall2);
                    }
                }
                synchronized (this) {
                    this.f28936c.size();
                    this.f28937d.size();
                }
                size = arrayList.size();
                z2 = false;
                for (i4 = 0; i4 < size; i4++) {
                    asyncCall = (RealCall.AsyncCall) arrayList.get(i4);
                    synchronized (this) {
                        try {
                            if (this.f28934a == null) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                SynchronousQueue synchronousQueue = new SynchronousQueue();
                                String name = Util.f29074h + " Dispatcher";
                                m.f(name, "name");
                                this.f28934a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new a(name, z2));
                            }
                            ThreadPoolExecutor threadPoolExecutor = this.f28934a;
                            m.c(threadPoolExecutor);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    asyncCall.getClass();
                    RealCall realCall = RealCall.this;
                    byte[] bArr2 = Util.f29067a;
                    try {
                        try {
                            threadPoolExecutor.execute(asyncCall);
                        } catch (RejectedExecutionException e10) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e10);
                            realCall.h(interruptedIOException);
                            asyncCall.f29142a.onFailure(realCall, interruptedIOException);
                            realCall.f29136a.f28978a.b(asyncCall);
                        }
                    } catch (Throwable th3) {
                        realCall.f29136a.f28978a.b(asyncCall);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        size = arrayList.size();
        z2 = false;
        while (i4 < size) {
            asyncCall = (RealCall.AsyncCall) arrayList.get(i4);
            synchronized (this) {
                if (this.f28934a == null) {
                    TimeUnit timeUnit2 = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue2 = new SynchronousQueue();
                    String name2 = Util.f29074h + " Dispatcher";
                    m.f(name2, "name");
                    this.f28934a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit2, synchronousQueue2, new a(name2, z2));
                }
                ThreadPoolExecutor threadPoolExecutor2 = this.f28934a;
                m.c(threadPoolExecutor2);
                asyncCall.getClass();
                RealCall realCall2 = RealCall.this;
                byte[] bArr3 = Util.f29067a;
                threadPoolExecutor2.execute(asyncCall);
            }
        }
    }
}
