package w3;

import cf.n5;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class z implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f34714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f34715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f34716c;

    public z(File file, t0 serializer) {
        kotlin.jvm.internal.m.f(serializer, "serializer");
        this.f34714a = file;
        this.f34715b = serializer;
        this.f34716c = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [w3.z] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, w3.z] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [w3.z] */
    public static Object a(z zVar, cg.c cVar) {
        y yVar;
        Throwable th2;
        Closeable closeable;
        FileInputStream fileInputStream;
        Throwable th3;
        if (cVar instanceof y) {
            yVar = (y) cVar;
            int i4 = yVar.f34712e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                yVar.f34712e = i4 - Integer.MIN_VALUE;
            } else {
                yVar = new y(zVar, cVar);
            }
        } else {
            yVar = new y(zVar, cVar);
        }
        Object obj = yVar.f34710c;
        bg.a aVar = bg.a.f2840a;
        ?? r7 = yVar.f34712e;
        try {
            if (r7 != 0) {
                if (r7 == 1) {
                    fileInputStream = yVar.f34709b;
                    r7 = (z) yVar.f34708a;
                    try {
                        n5.y(obj);
                        v6.a.e(fileInputStream, null);
                        return obj;
                    } catch (Throwable th4) {
                        th3 = th4;
                        try {
                            throw th3;
                        } catch (Throwable th5) {
                            v6.a.e(fileInputStream, th3);
                            throw th5;
                        }
                    }
                }
                if (r7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) yVar.f34708a;
                try {
                    n5.y(obj);
                    v6.a.e(closeable, null);
                    return obj;
                } catch (Throwable th6) {
                    th2 = th6;
                    try {
                        throw th2;
                    } catch (Throwable th7) {
                        v6.a.e(closeable, th2);
                        throw th7;
                    }
                }
            }
            n5.y(obj);
            if (zVar.f34716c.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            try {
                FileInputStream fileInputStream2 = new FileInputStream(zVar.f34714a);
                try {
                    t0 t0Var = zVar.f34715b;
                    yVar.f34708a = zVar;
                    yVar.f34709b = fileInputStream2;
                    yVar.f34712e = 1;
                    Object from = t0Var.readFrom(fileInputStream2, yVar);
                    if (from != aVar) {
                        fileInputStream = fileInputStream2;
                        obj = from;
                        v6.a.e(fileInputStream, null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    r7 = zVar;
                    fileInputStream = fileInputStream2;
                    th3 = th8;
                    throw th3;
                }
            } catch (FileNotFoundException unused) {
                File file = zVar.f34714a;
                t0 t0Var2 = zVar.f34715b;
                if (!file.exists()) {
                    return t0Var2.getDefaultValue();
                }
                FileInputStream fileInputStream3 = new FileInputStream(zVar.f34714a);
                try {
                    yVar.f34708a = fileInputStream3;
                    yVar.f34709b = null;
                    yVar.f34712e = 2;
                    Object from2 = t0Var2.readFrom(fileInputStream3, yVar);
                    if (from2 != aVar) {
                        obj = from2;
                        closeable = fileInputStream3;
                        v6.a.e(closeable, null);
                        return obj;
                    }
                } catch (Throwable th9) {
                    th2 = th9;
                    closeable = fileInputStream3;
                    throw th2;
                }
            }
            return aVar;
        } catch (FileNotFoundException unused2) {
            zVar = r7;
        }
    }

    @Override // w3.a
    public final void close() {
        this.f34716c.set(true);
    }
}
