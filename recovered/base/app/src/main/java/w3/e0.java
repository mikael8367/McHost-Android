package w3;

import cf.a5;
import cf.b7;
import cf.n5;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f34555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f34556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f34557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s1.f0 f34558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f34559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dh.b f34560f;

    public e0(File file, t0 serializer, i0 coordinator, s1.f0 f0Var) {
        kotlin.jvm.internal.m.f(serializer, "serializer");
        kotlin.jvm.internal.m.f(coordinator, "coordinator");
        this.f34555a = file;
        this.f34556b = serializer;
        this.f34557c = coordinator;
        this.f34558d = f0Var;
        this.f34559e = new AtomicBoolean(false);
        this.f34560f = new dh.b();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x007a A[Catch: all -> 0x007b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x007b, blocks: (B:33:0x007a, B:42:0x008b, B:41:0x0088, B:38:0x0083), top: B:52:0x0020, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [w3.e0] */
    /* JADX WARN: Type inference failed for: r0v13, types: [w3.e0] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, w3.c0] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [w3.e0] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [w3.o] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final Object a(o oVar, cg.c cVar) throws Throwable {
        ?? c0Var;
        Throwable th2;
        z zVar;
        ?? r10;
        ?? r7;
        if (cVar instanceof c0) {
            c0 c0Var2 = (c0) cVar;
            int i4 = c0Var2.f34546f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0Var2.f34546f = i4 - Integer.MIN_VALUE;
                c0Var = c0Var2;
            } else {
                c0Var = new c0(this, cVar);
            }
        } else {
            c0Var = new c0(this, cVar);
        }
        Object obj = c0Var.f34544d;
        bg.a aVar = bg.a.f2840a;
        int i10 = c0Var.f34546f;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oVar = c0Var.f34543c;
                zVar = c0Var.f34542b;
                c0Var = c0Var.f34541a;
                try {
                    n5.y(obj);
                    r7 = c0Var;
                    r10 = oVar;
                    try {
                        zVar.close();
                        th = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        r7.f34560f.Q(null);
                    }
                    return obj;
                } catch (Throwable th4) {
                    th2 = th4;
                    try {
                        zVar.close();
                    } catch (Throwable th5) {
                        a5.f(th2, th5);
                    }
                    throw th2;
                }
            }
            n5.y(obj);
            if (this.f34559e.get()) {
                throw new IllegalStateException("StorageConnection has already been disposed.");
            }
            boolean zTryLock = this.f34560f.tryLock();
            try {
                z zVar2 = new z(this.f34555a, this.f34556b);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zTryLock);
                    c0Var.f34541a = this;
                    c0Var.f34542b = zVar2;
                    c0Var.f34543c = zTryLock;
                    c0Var.f34546f = 1;
                    Object objInvoke = oVar.invoke(zVar2, boolValueOf, c0Var);
                    if (objInvoke == aVar) {
                        return aVar;
                    }
                    obj = objInvoke;
                    r10 = zTryLock;
                    r7 = this;
                    zVar = zVar2;
                    zVar.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        r7.f34560f.Q(null);
                    }
                    return obj;
                } catch (Throwable th6) {
                    th2 = th6;
                    oVar = zTryLock;
                    c0Var = this;
                    zVar = zVar2;
                    zVar.close();
                    throw th2;
                }
            } catch (Throwable th7) {
                th = th7;
                oVar = zTryLock;
                c0Var = this;
                if (oVar != 0) {
                    c0Var.f34560f.Q(null);
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (oVar != 0) {
                c0Var.f34560f.Q(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e2 A[Catch: all -> 0x0122, IOException -> 0x0124, TRY_ENTER, TryCatch #0 {all -> 0x0122, blocks: (B:43:0x00e2, B:45:0x00e8, B:47:0x00eb, B:52:0x0101, B:53:0x0121, B:60:0x012d, B:69:0x013c, B:71:0x0142, B:72:0x0145, B:67:0x013a, B:66:0x0137, B:33:0x009e, B:34:0x00ba), top: B:77:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8 A[Catch: all -> 0x0122, IOException -> 0x0124, TRY_LEAVE, TryCatch #0 {all -> 0x0122, blocks: (B:43:0x00e2, B:45:0x00e8, B:47:0x00eb, B:52:0x0101, B:53:0x0121, B:60:0x012d, B:69:0x013c, B:71:0x0142, B:72:0x0145, B:67:0x013a, B:66:0x0137, B:33:0x009e, B:34:0x00ba), top: B:77:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0101 A[Catch: all -> 0x0122, IOException -> 0x0124, TRY_ENTER, TryCatch #0 {all -> 0x0122, blocks: (B:43:0x00e2, B:45:0x00e8, B:47:0x00eb, B:52:0x0101, B:53:0x0121, B:60:0x012d, B:69:0x013c, B:71:0x0142, B:72:0x0145, B:67:0x013a, B:66:0x0137, B:33:0x009e, B:34:0x00ba), top: B:77:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x012d A[Catch: all -> 0x0122, IOException -> 0x0124, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0122, blocks: (B:43:0x00e2, B:45:0x00e8, B:47:0x00eb, B:52:0x0101, B:53:0x0121, B:60:0x012d, B:69:0x013c, B:71:0x0142, B:72:0x0145, B:67:0x013a, B:66:0x0137, B:33:0x009e, B:34:0x00ba), top: B:77:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x0101, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    public final Object b(b7 b7Var, cg.c cVar) throws IOException {
        d0 d0Var;
        File file;
        e0 e0Var;
        Mutex mutex;
        kg.e eVar;
        g0 g0Var;
        Throwable th2;
        g0 g0Var2;
        File file2;
        e0 e0Var2;
        if (cVar instanceof d0) {
            d0Var = (d0) cVar;
            int i4 = d0Var.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                d0Var.C = i4 - Integer.MIN_VALUE;
            } else {
                d0Var = new d0(this, cVar);
            }
        } else {
            d0Var = new d0(this, cVar);
        }
        Object obj = d0Var.f34553e;
        bg.a aVar = bg.a.f2840a;
        ?? r7 = d0Var.C;
        boolean z2 = true;
        try {
            try {
                try {
                    try {
                        if (r7 == 0) {
                            n5.y(obj);
                            if (this.f34559e.get()) {
                                throw new IllegalStateException("StorageConnection has already been disposed.");
                            }
                            File file3 = this.f34555a;
                            File parentFile = file3.getCanonicalFile().getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                                if (!parentFile.isDirectory()) {
                                    throw new IOException("Unable to create parent directories of " + file3);
                                }
                            }
                            d0Var.f34549a = this;
                            d0Var.f34550b = b7Var;
                            dh.b bVar = this.f34560f;
                            d0Var.f34551c = bVar;
                            d0Var.C = 1;
                            if (bVar.I(d0Var) != aVar) {
                                e0Var = this;
                                mutex = bVar;
                                eVar = b7Var;
                            }
                            return aVar;
                        }
                        if (r7 != 1) {
                            if (r7 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            g0Var2 = d0Var.f34552d;
                            File file4 = (File) d0Var.f34551c;
                            mutex = (Mutex) d0Var.f34550b;
                            e0Var2 = d0Var.f34549a;
                            try {
                                n5.y(obj);
                                file2 = file4;
                                try {
                                    g0Var2.close();
                                    th = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists()) {
                                    try {
                                        Files.move(file2.toPath(), e0Var2.f34555a.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                    } catch (IOException unused) {
                                        z2 = false;
                                    }
                                    if (!z2) {
                                        throw new IOException("Unable to rename " + file2 + " to " + e0Var2.f34555a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                mutex.Q(null);
                                return vf.r.f34459a;
                            } catch (Throwable th4) {
                                th2 = th4;
                                try {
                                    g0Var2.close();
                                } catch (Throwable th5) {
                                    a5.f(th2, th5);
                                }
                                throw th2;
                            }
                        }
                        Mutex mutex2 = (Mutex) d0Var.f34551c;
                        kg.e eVar2 = (kg.e) d0Var.f34550b;
                        e0Var = d0Var.f34549a;
                        n5.y(obj);
                        mutex = mutex2;
                        eVar = eVar2;
                        d0Var.f34549a = e0Var;
                        d0Var.f34550b = mutex;
                        d0Var.f34551c = file;
                        d0Var.f34552d = g0Var;
                        d0Var.C = 2;
                        if (eVar.invoke(g0Var, d0Var) != aVar) {
                            file2 = file;
                            e0Var2 = e0Var;
                            g0Var2 = g0Var;
                            g0Var2.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (file2.exists()) {
                                Files.move(file2.toPath(), e0Var2.f34555a.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                if (!z2) {
                                    throw new IOException("Unable to rename " + file2 + " to " + e0Var2.f34555a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                            }
                            mutex.Q(null);
                            return vf.r.f34459a;
                        }
                        return aVar;
                    } catch (Throwable th6) {
                        th2 = th6;
                        g0Var2 = g0Var;
                        g0Var2.close();
                        throw th2;
                    }
                    t0 serializer = e0Var.f34556b;
                    kotlin.jvm.internal.m.f(serializer, "serializer");
                    g0Var = new g0(file, serializer);
                } catch (IOException e10) {
                    e = e10;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(e0Var.f34555a.getAbsolutePath() + ".tmp");
            } catch (Throwable th7) {
                r7.Q(null);
                throw th7;
            }
        } catch (IOException e11) {
            e = e11;
            file = aVar;
        }
    }

    @Override // w3.a
    public final void close() {
        this.f34559e.set(true);
        this.f34558d.invoke();
    }
}
