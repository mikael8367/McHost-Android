package w3;

import cf.b7;
import cf.j5;
import cf.n5;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ag.h f34627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f34628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xg.d f34629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dh.b f34633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final vf.k f34634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final vf.k f34635i;

    public p0(ag.h context, File file) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(file, "file");
        this.f34627a = context;
        this.f34628b = file;
        Object obj = q0.f34641b;
        this.f34629c = xg.k.j(new v.c(file, (ag.c) null, 10));
        this.f34630d = ".lock";
        this.f34631e = ".version";
        this.f34632f = "fcntl failed: EAGAIN";
        this.f34633g = new dh.b();
        this.f34634h = j5.z(new m0(this, 2));
        this.f34635i = j5.z(new m0(this, 1));
    }

    public static final void f(p0 p0Var, File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                throw new IOException("Unable to create parent directories of " + file);
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00de A[Catch: all -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00e2, blocks: (B:60:0x00de, B:72:0x00f9, B:73:0x00fc), top: B:85:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f9 A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #1 {all -> 0x00e2, blocks: (B:60:0x00de, B:72:0x00f9, B:73:0x00fc), top: B:85:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kg.e] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, w3.o0] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int, java.io.Closeable] */
    @Override // w3.i0
    public final Object a(kg.e eVar, cg.c cVar) throws Throwable {
        ?? o0Var;
        String message;
        FileLock fileLockTryLock;
        FileLock fileLock;
        dh.b bVar;
        boolean z2;
        FileInputStream fileInputStream;
        dh.b bVar2;
        boolean z8;
        ?? r7 = eVar;
        if (cVar instanceof o0) {
            o0 o0Var2 = (o0) cVar;
            int i4 = o0Var2.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                o0Var2.C = i4 - Integer.MIN_VALUE;
                o0Var = o0Var2;
            } else {
                o0Var = new o0(this, cVar);
            }
        } else {
            o0Var = new o0(this, cVar);
        }
        Object objInvoke = o0Var.f34622e;
        bg.a aVar = bg.a.f2840a;
        ?? r10 = o0Var.C;
        try {
            try {
                if (r10 != 0) {
                    if (r10 == 1) {
                        z8 = o0Var.f34621d;
                        bVar2 = o0Var.f34618a;
                        n5.y(objInvoke);
                        if (z8) {
                            bVar2.Q(null);
                        }
                        return objInvoke;
                    }
                    if (r10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = o0Var.f34621d;
                    fileLock = o0Var.f34620c;
                    fileInputStream = o0Var.f34619b;
                    bVar = o0Var.f34618a;
                    try {
                        n5.y(objInvoke);
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        v6.a.e(fileInputStream, null);
                        if (z2) {
                            bVar.Q(null);
                        }
                        return objInvoke;
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        throw th;
                    }
                }
                n5.y(objInvoke);
                dh.b bVar3 = this.f34633g;
                boolean zTryLock = bVar3.tryLock();
                try {
                    if (zTryLock) {
                        FileInputStream fileInputStream2 = new FileInputStream((File) this.f34634h.getValue());
                        try {
                            try {
                                fileLockTryLock = fileInputStream2.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                            } catch (Throwable th3) {
                                th = th3;
                                fileLock = null;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th;
                            }
                        } catch (IOException e10) {
                            String message2 = e10.getMessage();
                            if ((message2 == null || !sg.r.Y(message2, this.f34632f, false)) && ((message = e10.getMessage()) == null || !sg.r.Y(message, "Resource deadlock would occur", false))) {
                                throw e10;
                            }
                            fileLockTryLock = null;
                        }
                        try {
                            Boolean boolValueOf = Boolean.valueOf(fileLockTryLock != null);
                            o0Var.f34618a = bVar3;
                            o0Var.f34619b = fileInputStream2;
                            o0Var.f34620c = fileLockTryLock;
                            o0Var.f34621d = zTryLock;
                            o0Var.C = 2;
                            objInvoke = r7.invoke(boolValueOf, o0Var);
                            if (objInvoke != aVar) {
                                bVar = bVar3;
                                z2 = zTryLock;
                                fileInputStream = fileInputStream2;
                                fileLock = fileLockTryLock;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                v6.a.e(fileInputStream, null);
                                if (z2) {
                                    bVar.Q(null);
                                }
                                return objInvoke;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fileLock = fileLockTryLock;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th;
                        }
                    } else {
                        Boolean bool = Boolean.FALSE;
                        o0Var.f34618a = bVar3;
                        o0Var.f34621d = zTryLock;
                        o0Var.C = 1;
                        objInvoke = r7.invoke(bool, o0Var);
                        if (objInvoke != aVar) {
                            bVar2 = bVar3;
                            z8 = zTryLock;
                            if (z8) {
                                bVar2.Q(null);
                            }
                            return objInvoke;
                        }
                    }
                    return aVar;
                } catch (Throwable th5) {
                    th = th5;
                    o0Var = bVar3;
                    r7 = zTryLock;
                    if (r7 != 0) {
                        o0Var.Q(null);
                    }
                    throw th;
                }
            } catch (Throwable th6) {
                ?? r11 = o0Var;
                try {
                    throw th6;
                } catch (Throwable th7) {
                    try {
                        v6.a.e(r10, th6);
                        throw th7;
                    } catch (Throwable th8) {
                        th = th8;
                        r7 = r7;
                        o0Var = r11;
                        if (r7 != 0) {
                            o0Var.Q(null);
                        }
                        throw th;
                    }
                }
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    @Override // w3.i0
    public final Object b(b7 b7Var) {
        vf.k kVar = this.f34635i;
        if (kVar.a()) {
            return new Integer(u0.f34672b.nativeIncrementAndGetCounterValue(((u0) kVar.getValue()).f34673a));
        }
        return ug.e0.P(this.f34627a, new l0(this, null, 1), b7Var);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb A[Catch: all -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x00bf, blocks: (B:42:0x00bb, B:56:0x00d9, B:57:0x00dc), top: B:78:0x0022, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9 A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #7 {all -> 0x00bf, blocks: (B:42:0x00bb, B:56:0x00d9, B:57:0x00dc), top: B:78:0x0022, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v0, types: [bg.a, java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // w3.i0
    public final Object c(kg.c cVar, cg.c cVar2) throws Throwable {
        n0 n0Var;
        p0 p0Var;
        FileOutputStream fileOutputStream;
        Throwable th2;
        kg.c cVar3;
        Closeable closeable;
        ?? r7;
        ?? r10;
        FileLock fileLock;
        FileLock fileLock2;
        Object objInvoke;
        Closeable closeable2;
        ?? r11;
        ?? r12;
        if (cVar2 instanceof n0) {
            n0Var = (n0) cVar2;
            int i4 = n0Var.f34614f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                n0Var.f34614f = i4 - Integer.MIN_VALUE;
            } else {
                n0Var = new n0(this, cVar2);
            }
        } else {
            n0Var = new n0(this, cVar2);
        }
        ?? r13 = n0Var.f34612d;
        ?? r14 = bg.a.f2840a;
        int i10 = n0Var.f34614f;
        try {
            try {
                try {
                    if (i10 == 0) {
                        n5.y(r13);
                        n0Var.f34609a = this;
                        n0Var.f34610b = cVar;
                        dh.b bVar = this.f34633g;
                        n0Var.f34611c = bVar;
                        n0Var.f34614f = 1;
                        if (bVar.I(n0Var) != r14) {
                            p0Var = this;
                            r13 = bVar;
                        }
                        return r14;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            fileLock = (FileLock) n0Var.f34611c;
                            closeable2 = (Closeable) n0Var.f34610b;
                            Mutex mutex = (Mutex) n0Var.f34609a;
                            try {
                                n5.y(r13);
                                r12 = mutex;
                                r11 = r13;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                try {
                                    v6.a.e(closeable2, null);
                                    r12.Q(null);
                                    return r11;
                                } catch (Throwable th3) {
                                    th = th3;
                                    r13 = r12;
                                    r13.Q(null);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th2;
                            }
                        }
                        closeable = (Closeable) n0Var.f34611c;
                        r7 = (Mutex) n0Var.f34610b;
                        cVar3 = (kg.c) n0Var.f34609a;
                        try {
                            n5.y(r13);
                            r7 = r7;
                            r10 = r13;
                            fileLock2 = (FileLock) r10;
                            try {
                                n0Var.f34609a = r7;
                                n0Var.f34610b = closeable;
                                n0Var.f34611c = fileLock2;
                                n0Var.f34614f = 3;
                                objInvoke = cVar3.invoke(n0Var);
                                if (objInvoke != r14) {
                                    closeable2 = closeable;
                                    fileLock = fileLock2;
                                    r11 = objInvoke;
                                    r12 = r7;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    v6.a.e(closeable2, null);
                                    r12.Q(null);
                                    return r11;
                                }
                                return r14;
                            } catch (Throwable th5) {
                                fileLock = fileLock2;
                                th2 = th5;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th2;
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            fileLock = null;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th2;
                        }
                    }
                    Mutex mutex2 = (Mutex) n0Var.f34611c;
                    kg.c cVar4 = (kg.c) n0Var.f34610b;
                    p0Var = (p0) n0Var.f34609a;
                    n5.y(r13);
                    r13 = mutex2;
                    cVar = cVar4;
                    n0Var.f34609a = cVar;
                    n0Var.f34610b = r13;
                    n0Var.f34611c = fileOutputStream;
                    n0Var.f34614f = 2;
                    Object objA = h.a(fileOutputStream, n0Var);
                    if (objA != r14) {
                        cVar3 = cVar;
                        closeable = fileOutputStream;
                        r7 = r13;
                        r10 = objA;
                        fileLock2 = (FileLock) r10;
                        n0Var.f34609a = r7;
                        n0Var.f34610b = closeable;
                        n0Var.f34611c = fileLock2;
                        n0Var.f34614f = 3;
                        objInvoke = cVar3.invoke(n0Var);
                        if (objInvoke != r14) {
                            closeable2 = closeable;
                            fileLock = fileLock2;
                            r11 = objInvoke;
                            r12 = r7;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            v6.a.e(closeable2, null);
                            r12.Q(null);
                            return r11;
                        }
                    }
                    return r14;
                } catch (Throwable th7) {
                    th2 = th7;
                    fileLock = null;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th2;
                }
                fileOutputStream = new FileOutputStream((File) p0Var.f34634h.getValue());
            } catch (Throwable th8) {
                th = th8;
                r13.Q(null);
                throw th;
            }
        } catch (Throwable th9) {
            r13 = n0Var;
            try {
                throw th9;
            } catch (Throwable th10) {
                v6.a.e(r14, th9);
                throw th10;
            }
        }
    }

    @Override // w3.i0
    public final Object d(cg.c cVar) {
        vf.k kVar = this.f34635i;
        if (kVar.a()) {
            return new Integer(u0.f34672b.nativeGetCounterValue(((u0) kVar.getValue()).f34673a));
        }
        return ug.e0.P(this.f34627a, new l0(this, null, 0), cVar);
    }

    @Override // w3.i0
    public final xg.g e() {
        return this.f34629c;
    }
}
