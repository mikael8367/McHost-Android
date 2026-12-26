package b5;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements g5.a, Mutex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g5.a f2061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Mutex f2062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ag.h f2063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f2064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f2065e;

    public i(g5.a delegate) {
        dh.b bVar = new dh.b();
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f2061a = delegate;
        this.f2062b = bVar;
        this.f2065e = new h(this);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final Object I(ag.c cVar) {
        return this.f2062b.I(cVar);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final void Q(Object obj) {
        this.f2062b.Q(null);
    }

    public final void X(StringBuilder sb2) {
        int i4;
        h hVar = this.f2065e;
        if (this.f2063c == null && this.f2064d == null) {
            sb2.append("\t\tStatus: Free connection");
            sb2.append('\n');
        } else {
            sb2.append("\t\tStatus: Acquired connection");
            sb2.append('\n');
            ag.h hVar2 = this.f2063c;
            if (hVar2 != null) {
                sb2.append("\t\tCoroutine: " + hVar2);
                sb2.append('\n');
            }
            Throwable th2 = this.f2064d;
            if (th2 != null) {
                sb2.append("\t\tAcquired:");
                sb2.append('\n');
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th2.printStackTrace(printWriter);
                printWriter.flush();
                String string = stringWriter.toString();
                kotlin.jvm.internal.m.e(string, "toString(...)");
                Iterator it = wf.m.g0(1, sg.k.x0(string)).iterator();
                while (it.hasNext()) {
                    sb2.append("\t\t" + ((String) it.next()));
                    sb2.append('\n');
                }
            }
        }
        if (hVar != null) {
            StringBuilder sb3 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            synchronized (((kj.d) hVar.f8857g)) {
                i4 = hVar.f8853c;
            }
            sb3.append(i4);
            sb2.append(sb3.toString());
            sb2.append('\n');
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        h hVar = this.f2065e;
        if (hVar != null) {
            hVar.h(-1);
        }
        this.f2061a.close();
    }

    @Override // g5.a
    public final boolean g() {
        return this.f2061a.g();
    }

    @Override // g5.a
    public final g5.c j0(String sql) {
        kotlin.jvm.internal.m.f(sql, "sql");
        h hVar = this.f2065e;
        if (hVar == null) {
            return this.f2061a.j0(sql);
        }
        Object objC = hVar.c(sql);
        kotlin.jvm.internal.m.c(objC);
        return new g((g5.c) objC);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final boolean k() {
        return this.f2062b.k();
    }

    public final String toString() {
        return this.f2061a.toString();
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final boolean tryLock() {
        return this.f2062b.tryLock();
    }
}
