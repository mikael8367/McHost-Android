package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ExecutorService f8637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DexClassLoader f8638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public xf f8639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f8640e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8642g;
    public dl0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public nf f8645k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f8647m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final cg f8649o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile t7.b f8641f = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile ne f8643h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Future f8644i = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8646l = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8648n = false;

    public hg(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f8642g = applicationContext != null;
        context = applicationContext != null ? applicationContext : context;
        this.f8636a = context;
        this.f8647m = new HashMap();
        if (this.f8649o != null) {
            return;
        }
        this.f8649o = new cg(context);
    }

    public static hg a(Context context, boolean z2, dl0 dl0Var) throws Throwable {
        hg hgVar = new hg(context);
        Context context2 = hgVar.f8636a;
        try {
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new fg());
            hgVar.f8637b = executorServiceNewCachedThreadPool;
            int i4 = 0;
            if (z2) {
                executorServiceNewCachedThreadPool.submit(new gg(hgVar, 0));
            }
            hgVar.f8637b.execute(new gg(hgVar, 1));
            try {
                v8.f fVar = v8.f.f34210b;
                fVar.getClass();
                v8.f.a(context2);
                hgVar.f8646l = fVar.d(context2, v8.f.f34209a) == 0;
            } catch (Throwable unused) {
            }
            if (dl0Var != null) {
                hgVar.j = dl0Var;
            } else if (hgVar.f8646l) {
                hgVar.f8644i = hgVar.f8637b.submit(new b3.a(hgVar, i4, 3));
            }
            char[] cArr = jg.f9393a;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15278x4)).booleanValue()) {
                    throw new IllegalStateException("Task Context initialization must not be called from the UI thread.");
                }
            }
            hgVar.f8639d = new xf();
            try {
                try {
                    byte[] bArrDecode = Base64.decode("tsH+zkLno5h+HQFOtFMS+pQPH+i0Z9UTkL/x3EW5erA=", 2);
                    if (bArrDecode.length == 0) {
                        throw new IllegalArgumentException("Unable to decode ".concat("tsH+zkLno5h+HQFOtFMS+pQPH+i0Z9UTkL/x3EW5erA="));
                    }
                    if (bArrDecode.length != 32) {
                        throw new wf();
                    }
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDecode, 4, 16);
                    byte[] bArr = new byte[16];
                    byteBufferWrap.get(bArr);
                    for (int i10 = 0; i10 < 16; i10++) {
                        bArr[i10] = (byte) (bArr[i10] ^ 68);
                    }
                    hgVar.f8640e = bArr;
                    try {
                        try {
                            try {
                                File cacheDir = context2.getCacheDir();
                                if (cacheDir == null && (cacheDir = context2.getDir("dex", 0)) == null) {
                                    throw new bg();
                                }
                                File file = new File(String.format("%s/%s.jar", cacheDir, "1782164920746"));
                                if (!file.exists()) {
                                    xf xfVar = hgVar.f8639d;
                                    byte[] bArr2 = hgVar.f8640e;
                                    xfVar.getClass();
                                    byte[] bArrB = xf.b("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", bArr2);
                                    file.createNewFile();
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        file.setReadOnly();
                                    }
                                    fileOutputStream.write(bArrB, 0, bArrB.length);
                                    fileOutputStream.close();
                                }
                                hgVar.g(cacheDir);
                                try {
                                    try {
                                        hgVar.f8638c = new DexClassLoader(file.getAbsolutePath(), cacheDir.getAbsolutePath(), null, context2.getClassLoader());
                                        h(file);
                                        hgVar.f(cacheDir);
                                        h(new File(String.format("%s/%s.dex", cacheDir, "1782164920746")));
                                        hgVar.f8645k = new nf(hgVar);
                                        hgVar.f8648n = true;
                                    } catch (SecurityException e10) {
                                        throw new bg(e10);
                                    }
                                } catch (Throwable th2) {
                                    h(file);
                                    hgVar.f(cacheDir);
                                    h(new File(String.format("%s/%s.dex", cacheDir, "1782164920746")));
                                    throw th2;
                                }
                            } catch (wf e11) {
                                throw new bg(e11);
                            }
                        } catch (IOException e12) {
                            throw new bg(e12);
                        } catch (NullPointerException e13) {
                            throw new bg(e13);
                        }
                    } catch (FileNotFoundException e14) {
                        throw new bg(e14);
                    }
                    return hgVar;
                } catch (wf e15) {
                    throw new bg(e15);
                }
            } catch (IllegalArgumentException e16) {
                throw new wf(e16);
            }
        } catch (bg unused2) {
        }
    }

    public static final void h(File file) {
        if (file.exists()) {
            file.delete();
            return;
        }
        Log.d("hg", "File " + file.getAbsolutePath() + " not found. No need for deletion");
    }

    public final ne b() {
        dl0 dl0Var = this.j;
        if (dl0Var == null) {
            return this.f8643h;
        }
        db1 db1Var = (db1) dl0Var.f7314b;
        if (db1Var == null || !db1Var.isDone()) {
            return ne.I0();
        }
        try {
            return (ne) ((db1) this.j.f7314b).get();
        } catch (InterruptedException | ExecutionException unused) {
            return ne.I0();
        }
    }

    public final void c(String str, String str2, Class... clsArr) {
        Pair pair = new Pair(str, str2);
        HashMap map = this.f8647m;
        if (map.containsKey(pair)) {
            return;
        }
        map.put(pair, new ah(this, str, str2, clsArr));
    }

    public final Method d(String str, String str2) {
        ah ahVar = (ah) this.f8647m.get(new Pair(str, str2));
        if (ahVar == null) {
            return null;
        }
        if (ahVar.f6228d != null) {
            return ahVar.f6228d;
        }
        try {
            if (ahVar.f6230f.await(2L, TimeUnit.SECONDS)) {
                return ahVar.f6228d;
            }
            return null;
        } catch (InterruptedException unused) {
            return null;
        }
    }

    public final int e() {
        if (this.f8645k == null) {
            return Integer.MIN_VALUE;
        }
        ConditionVariable conditionVariable = nf.f10878c;
        try {
            return ThreadLocalRandom.current().nextInt();
        } catch (RuntimeException unused) {
            if (nf.f10880e == null) {
                synchronized (nf.class) {
                    try {
                        if (nf.f10880e == null) {
                            nf.f10880e = new Random();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return nf.f10880e.nextInt();
        }
    }

    public final void f(File file) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream;
        File file2 = new File(String.format("%s/%s.tmp", file, "1782164920746"));
        if (file2.exists()) {
            return;
        }
        File file3 = new File(String.format("%s/%s.dex", file, "1782164920746"));
        if (file3.exists()) {
            long length = file3.length();
            if (length > 0) {
                byte[] bArr = new byte[(int) length];
                FileInputStream fileInputStream = null;
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file3);
                    try {
                        try {
                            if (fileInputStream2.read(bArr) <= 0) {
                                try {
                                    fileInputStream2.close();
                                } catch (IOException unused) {
                                }
                                h(file3);
                                return;
                            }
                            System.out.print("test");
                            System.out.print("test");
                            System.out.print("test");
                            qe qeVarE = re.E();
                            byte[] bytes = Build.VERSION.SDK.getBytes();
                            oo1 oo1Var = qo1.f12119b;
                            oo1 oo1VarT = qo1.t(bytes, 0, bytes.length);
                            qeVarE.c();
                            ((re) qeVarE.f6964b).I(oo1VarT);
                            byte[] bytes2 = "1782164920746".getBytes();
                            oo1 oo1VarT2 = qo1.t(bytes2, 0, bytes2.length);
                            qeVarE.c();
                            ((re) qeVarE.f6964b).H(oo1VarT2);
                            xf xfVar = this.f8639d;
                            byte[] bArr2 = this.f8640e;
                            xfVar.getClass();
                            byte[] bytes3 = xf.a(bArr2, bArr).getBytes();
                            qeVarE.h(qo1.t(bytes3, 0, bytes3.length));
                            byte[] bArrC = ef.c(bytes3);
                            qeVarE.i(qo1.t(bArrC, 0, bArrC.length));
                            file2.createNewFile();
                            fileOutputStream = new FileOutputStream(file2);
                            try {
                                byte[] bArrB = ((re) qeVarE.e()).b();
                                fileOutputStream.write(bArrB, 0, bArrB.length);
                                fileOutputStream.close();
                                try {
                                    fileInputStream2.close();
                                } catch (IOException unused2) {
                                }
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused3) {
                                }
                                h(file3);
                                return;
                            } catch (wf | IOException | NoSuchAlgorithmException unused4) {
                            } catch (Throwable th3) {
                                th2 = th3;
                                fileInputStream = fileInputStream2;
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException unused5) {
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException unused6) {
                                    }
                                }
                                h(file3);
                                throw th2;
                            }
                        } catch (wf | IOException | NoSuchAlgorithmException unused7) {
                            fileOutputStream = null;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        fileOutputStream = null;
                    }
                    fileInputStream = fileInputStream2;
                } catch (wf | IOException | NoSuchAlgorithmException unused8) {
                    fileOutputStream = null;
                } catch (Throwable th5) {
                    th2 = th5;
                    fileOutputStream = null;
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused9) {
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused10) {
                    }
                }
                h(file3);
            }
        }
    }

    public final void g(File file) throws Throwable {
        FileOutputStream fileOutputStream;
        File file2 = new File(String.format("%s/%s.tmp", file, "1782164920746"));
        if (!file2.exists()) {
            return;
        }
        File file3 = new File(String.format("%s/%s.dex", file, "1782164920746"));
        if (file3.exists()) {
            return;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                long length = file2.length();
                if (length <= 0) {
                    h(file2);
                    return;
                }
                byte[] bArr = new byte[(int) length];
                FileInputStream fileInputStream2 = new FileInputStream(file2);
                try {
                    try {
                        if (fileInputStream2.read(bArr) <= 0) {
                            Log.d("hg", "Cannot read the cache data.");
                            h(file2);
                            try {
                                fileInputStream2.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                        try {
                            yo1 yo1Var = yo1.f15347a;
                            int i4 = jo1.f9456a;
                            re reVarD = re.D(bArr, yo1.f15348b);
                            if ("1782164920746".equals(new String(reVarD.B().a())) && Arrays.equals(reVarD.A().a(), ef.c(reVarD.z().a())) && Arrays.equals(reVarD.C().a(), Build.VERSION.SDK.getBytes())) {
                                xf xfVar = this.f8639d;
                                byte[] bArr2 = this.f8640e;
                                String str = new String(reVarD.z().a());
                                xfVar.getClass();
                                byte[] bArrB = xf.b(str, bArr2);
                                file3.createNewFile();
                                fileOutputStream = new FileOutputStream(file3);
                                try {
                                    fileOutputStream.write(bArrB, 0, bArrB.length);
                                    try {
                                        fileInputStream2.close();
                                    } catch (IOException unused2) {
                                    }
                                    try {
                                        fileOutputStream.close();
                                        return;
                                    } catch (IOException unused3) {
                                        return;
                                    }
                                } catch (wf | IOException | NoSuchAlgorithmException unused4) {
                                    fileInputStream = fileInputStream2;
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (IOException unused5) {
                                        }
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileInputStream = fileInputStream2;
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (IOException unused6) {
                                        }
                                    }
                                    if (fileOutputStream == null) {
                                        throw th;
                                    }
                                    try {
                                        fileOutputStream.close();
                                        throw th;
                                    } catch (IOException unused7) {
                                        throw th;
                                    }
                                }
                            }
                            h(file2);
                            try {
                                fileInputStream2.close();
                            } catch (IOException unused8) {
                            }
                        } catch (NullPointerException unused9) {
                            fileInputStream2.close();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                    }
                } catch (wf | IOException | NoSuchAlgorithmException unused10) {
                    fileOutputStream = null;
                }
            } catch (IOException unused11) {
            }
        } catch (wf | IOException | NoSuchAlgorithmException unused12) {
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }
}
