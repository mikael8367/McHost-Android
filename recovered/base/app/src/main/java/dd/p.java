package dd;

import cf.th;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    public static w3.x b(w3.t0 t0Var, n6.d dVar, zg.d dVar2, kg.a aVar) {
        wf.t tVar = wf.t.f35060a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new w3.x(new w3.b0(t0Var, new u.c(dVar2, 11), aVar), th.E(new qf.q0(tVar, (ag.c) null, 15)), dVar, dVar2);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return w3.h.b(t0Var, dVar, tVar, dVar2, aVar);
        }
    }

    public static void c(File file) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return;
        }
        if (parentFile.exists() && !parentFile.isDirectory() && kotlin.jvm.internal.m.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
            throw new IOException("Failed to delete conflicting file: " + parentFile);
        }
        if (parentFile.isDirectory()) {
            return;
        }
        try {
            Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
        } catch (Exception e10) {
            throw new IOException("Failed to create directory: " + parentFile, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008e, code lost:
    
        if (r10 == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [cc.d] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(cc.d r9, cg.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof dd.x
            if (r0 == 0) goto L13
            r0 = r10
            dd.x r0 = (dd.x) r0
            int r1 = r0.f19708d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19708d = r1
            goto L18
        L13:
            dd.x r0 = new dd.x
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f19706b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f19708d
            java.lang.String r3 = "FirebaseSessions"
            r4 = 2
            r5 = 1
            java.lang.String r6 = ""
            if (r2 == 0) goto L48
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L36
            java.lang.Object r9 = r0.f19705a
            java.lang.String r9 = (java.lang.String) r9
            cf.n5.y(r10)     // Catch: java.lang.Exception -> L33
            goto L91
        L33:
            r10 = move-exception
            goto L98
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            java.lang.Object r9 = r0.f19705a
            cc.d r9 = (cc.d) r9
            cf.n5.y(r10)     // Catch: java.lang.Exception -> L46
            goto L65
        L46:
            r10 = move-exception
            goto L74
        L48:
            cf.n5.y(r10)
            r10 = r9
            cc.c r10 = (cc.c) r10     // Catch: java.lang.Exception -> L46
            com.google.android.gms.tasks.Task r9 = r10.d()     // Catch: java.lang.Exception -> L46
            java.lang.String r2 = "getToken(...)"
            kotlin.jvm.internal.m.e(r9, r2)     // Catch: java.lang.Exception -> L70
            r0.f19705a = r10     // Catch: java.lang.Exception -> L70
            r0.f19708d = r5     // Catch: java.lang.Exception -> L70
            java.lang.Object r9 = s5.r.d(r9, r0)     // Catch: java.lang.Exception -> L70
            if (r9 != r1) goto L62
            goto L90
        L62:
            r7 = r10
            r10 = r9
            r9 = r7
        L65:
            cc.a r10 = (cc.a) r10     // Catch: java.lang.Exception -> L46
            java.lang.String r10 = r10.f3125a     // Catch: java.lang.Exception -> L46
            kotlin.jvm.internal.m.c(r10)     // Catch: java.lang.Exception -> L46
            r7 = r10
            r10 = r9
            r9 = r7
            goto L7b
        L70:
            r9 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        L74:
            java.lang.String r2 = "Error getting authentication token."
            android.util.Log.w(r3, r2, r10)
            r10 = r9
            r9 = r6
        L7b:
            cc.c r10 = (cc.c) r10     // Catch: java.lang.Exception -> L33
            com.google.android.gms.tasks.Task r10 = r10.c()     // Catch: java.lang.Exception -> L33
            java.lang.String r2 = "getId(...)"
            kotlin.jvm.internal.m.e(r10, r2)     // Catch: java.lang.Exception -> L33
            r0.f19705a = r9     // Catch: java.lang.Exception -> L33
            r0.f19708d = r4     // Catch: java.lang.Exception -> L33
            java.lang.Object r10 = s5.r.d(r10, r0)     // Catch: java.lang.Exception -> L33
            if (r10 != r1) goto L91
        L90:
            return r1
        L91:
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Exception -> L33
            if (r10 != 0) goto L96
            goto L9d
        L96:
            r6 = r10
            goto L9d
        L98:
            java.lang.String r0 = "Error getting Firebase installation id ."
            android.util.Log.w(r3, r0, r10)
        L9d:
            dd.y r10 = new dd.y
            r10.<init>(r6, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: dd.p.a(cc.d, cg.c):java.lang.Object");
    }
}
