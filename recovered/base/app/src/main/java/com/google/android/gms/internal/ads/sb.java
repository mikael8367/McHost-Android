package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f12756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f12759d;

    public sb(int i4, long j, String str, String str2) {
        this.f12756a = j;
        this.f12758c = str;
        this.f12759d = str2;
        this.f12757b = i4;
    }

    public static byte[] f(qb qbVar, long j) throws IOException {
        long j10 = qbVar.f11973b - qbVar.f11974c;
        if (j >= 0 && j <= j10) {
            int i4 = (int) j;
            if (i4 == j) {
                byte[] bArr = new byte[i4];
                new DataInputStream(qbVar).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 33 + String.valueOf(j10).length());
        s.f0.x(sb2, "streamToBytes length=", j, ", maxLength=");
        sb2.append(j10);
        throw new IOException(sb2.toString());
    }

    public static void g(BufferedOutputStream bufferedOutputStream, int i4) throws IOException {
        bufferedOutputStream.write(i4 & 255);
        bufferedOutputStream.write((i4 >> 8) & 255);
        bufferedOutputStream.write((i4 >> 16) & 255);
        bufferedOutputStream.write((i4 >> 24) & 255);
    }

    public static int h(qb qbVar) {
        return (n(qbVar) << 24) | n(qbVar) | (n(qbVar) << 8) | (n(qbVar) << 16);
    }

    public static void i(BufferedOutputStream bufferedOutputStream, long j) throws IOException {
        bufferedOutputStream.write((byte) j);
        bufferedOutputStream.write((byte) (j >>> 8));
        bufferedOutputStream.write((byte) (j >>> 16));
        bufferedOutputStream.write((byte) (j >>> 24));
        bufferedOutputStream.write((byte) (j >>> 32));
        bufferedOutputStream.write((byte) (j >>> 40));
        bufferedOutputStream.write((byte) (j >>> 48));
        bufferedOutputStream.write((byte) (j >>> 56));
    }

    public static long j(qb qbVar) {
        return (((long) n(qbVar)) & 255) | ((((long) n(qbVar)) & 255) << 8) | ((((long) n(qbVar)) & 255) << 16) | ((((long) n(qbVar)) & 255) << 24) | ((((long) n(qbVar)) & 255) << 32) | ((((long) n(qbVar)) & 255) << 40) | ((((long) n(qbVar)) & 255) << 48) | ((((long) n(qbVar)) & 255) << 56);
    }

    public static void k(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        int length = bytes.length;
        i(bufferedOutputStream, length);
        bufferedOutputStream.write(bytes, 0, length);
    }

    public static String l(qb qbVar) {
        return new String(f(qbVar, j(qbVar)), "UTF-8");
    }

    public static int n(qb qbVar) throws IOException {
        int i4 = qbVar.read();
        if (i4 != -1) {
            return i4;
        }
        throw new EOFException();
    }

    public static final String o(String str) {
        int length = str.length() >> 1;
        return String.valueOf(String.valueOf(str.substring(0, length).hashCode())).concat(String.valueOf(String.valueOf(str.substring(length).hashCode())));
    }

    public synchronized boolean a(String str, String str2, String code) {
        kotlin.jvm.internal.m.f(code, "code");
        long jLongValue = ((Number) ((kg.a) this.f12758c).invoke()).longValue();
        boolean z2 = false;
        if (this.f12757b >= 20 && jLongValue < this.f12756a) {
            return false;
        }
        vf.g gVar = (vf.g) ((HashMap) this.f12759d).get(str);
        if (gVar == null) {
            gVar = new vf.g(0, 0L);
        }
        int iIntValue = ((Number) gVar.f34445a).intValue();
        long jLongValue2 = ((Number) gVar.f34446b).longValue();
        if (iIntValue >= 5 && jLongValue < jLongValue2) {
            return false;
        }
        int i4 = 1;
        if (code.length() == 6) {
            Charset charset = sg.a.f32172a;
            byte[] bytes = str2.getBytes(charset);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            byte[] bytes2 = code.getBytes(charset);
            kotlin.jvm.internal.m.e(bytes2, "getBytes(...)");
            if (MessageDigest.isEqual(bytes, bytes2)) {
                z2 = true;
            }
        }
        if (z2) {
            ((HashMap) this.f12759d).remove(str);
        } else {
            if (((HashMap) this.f12759d).size() >= 512) {
                ((HashMap) this.f12759d).clear();
            }
            long j = 60000 + jLongValue;
            ((HashMap) this.f12759d).put(str, new vf.g(Integer.valueOf(jLongValue >= jLongValue2 ? 1 : iIntValue + 1), Long.valueOf(j)));
            if (jLongValue < this.f12756a) {
                i4 = 1 + this.f12757b;
            }
            this.f12757b = i4;
            this.f12756a = j;
        }
        return z2;
    }

    public synchronized ya b(String str) {
        pb pbVar = (pb) ((LinkedHashMap) this.f12758c).get(str);
        if (pbVar == null) {
            return null;
        }
        File fileE = e(str);
        try {
            qb qbVar = new qb(new BufferedInputStream(new FileInputStream(fileE)), fileE.length());
            try {
                String str2 = pb.a(qbVar).f11579b;
                if (!TextUtils.equals(str, str2)) {
                    nb.b("%s: key=%s, found=%s", fileE.getAbsolutePath(), str, str2);
                    pb pbVar2 = (pb) ((LinkedHashMap) this.f12758c).remove(str);
                    if (pbVar2 != null) {
                        this.f12756a -= pbVar2.f11578a;
                    }
                    qbVar.close();
                    return null;
                }
                byte[] bArrF = f(qbVar, qbVar.f11973b - qbVar.f11974c);
                ya yaVar = new ya();
                yaVar.f14804a = bArrF;
                yaVar.f14805b = pbVar.f11580c;
                yaVar.f14806c = pbVar.f11581d;
                yaVar.f14807d = pbVar.f11582e;
                yaVar.f14808e = pbVar.f11583f;
                yaVar.f14809f = pbVar.f11584g;
                List<bb> list = pbVar.f11585h;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (bb bbVar : list) {
                    treeMap.put(bbVar.f6530a, bbVar.f6531b);
                }
                yaVar.f14810g = treeMap;
                yaVar.f14811h = Collections.unmodifiableList(list);
                qbVar.close();
                return yaVar;
            } catch (Throwable th2) {
                qbVar.close();
                throw th2;
            }
        } catch (IOException e10) {
            nb.b("%s: %s", fileE.getAbsolutePath(), e10.toString());
            synchronized (this) {
                boolean zDelete = e(str).delete();
                pb pbVar3 = (pb) ((LinkedHashMap) this.f12758c).remove(str);
                if (pbVar3 != null) {
                    this.f12756a -= pbVar3.f11578a;
                }
                if (!zDelete) {
                    nb.b("Could not delete cache entry for key=%s, filename=%s", str, o(str));
                }
                return null;
            }
        }
    }

    public synchronized void c(String str, ya yaVar) {
        try {
            long j = this.f12756a;
            int length = yaVar.f14804a.length;
            long j10 = j + ((long) length);
            int i4 = this.f12757b;
            float f10 = 0.9f;
            if (j10 <= i4 || length <= i4 * 0.9f) {
                File fileE = e(str);
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileE));
                    pb pbVar = new pb(str, yaVar);
                    try {
                        g(bufferedOutputStream, 538247942);
                        k(bufferedOutputStream, str);
                        String str2 = pbVar.f11580c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        k(bufferedOutputStream, str2);
                        i(bufferedOutputStream, pbVar.f11581d);
                        i(bufferedOutputStream, pbVar.f11582e);
                        i(bufferedOutputStream, pbVar.f11583f);
                        i(bufferedOutputStream, pbVar.f11584g);
                        List<bb> list = pbVar.f11585h;
                        if (list != null) {
                            g(bufferedOutputStream, list.size());
                            for (bb bbVar : list) {
                                k(bufferedOutputStream, bbVar.f6530a);
                                k(bufferedOutputStream, bbVar.f6531b);
                            }
                        } else {
                            g(bufferedOutputStream, 0);
                        }
                        bufferedOutputStream.flush();
                        bufferedOutputStream.write(yaVar.f14804a);
                        bufferedOutputStream.close();
                        pbVar.f11578a = fileE.length();
                        m(str, pbVar);
                        long j11 = this.f12756a;
                        int i10 = this.f12757b;
                        if (j11 >= i10) {
                            boolean z2 = nb.f10833a;
                            if (z2) {
                                nb.a("Pruning old cache entries.", new Object[0]);
                            }
                            long j12 = this.f12756a;
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            Iterator it = ((LinkedHashMap) this.f12758c).entrySet().iterator();
                            int i11 = 0;
                            while (it.hasNext()) {
                                pb pbVar2 = (pb) ((Map.Entry) it.next()).getValue();
                                String str3 = pbVar2.f11579b;
                                if (e(str3).delete()) {
                                    this.f12756a -= pbVar2.f11578a;
                                } else {
                                    nb.b("Could not delete cache entry for key=%s, filename=%s", str3, o(str3));
                                }
                                it.remove();
                                i11++;
                                if (this.f12756a < i10 * f10) {
                                    break;
                                } else {
                                    f10 = f10;
                                }
                            }
                            if (z2) {
                                nb.a("pruned %d files, %d bytes, %d ms", Integer.valueOf(i11), Long.valueOf(this.f12756a - j12), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                            }
                        }
                    } catch (IOException e10) {
                        nb.b("%s", e10.toString());
                        bufferedOutputStream.close();
                        nb.b("Failed to write header for %s", fileE.getAbsolutePath());
                        throw new IOException();
                    }
                } catch (IOException unused) {
                    if (!fileE.delete()) {
                        nb.b("Could not clean up file %s", fileE.getAbsolutePath());
                    }
                    if (!((rb) this.f12759d).mo42zza().exists()) {
                        nb.b("Re-initializing cache after external clearing.", new Object[0]);
                        ((LinkedHashMap) this.f12758c).clear();
                        this.f12756a = 0L;
                        d();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void d() {
        try {
            File fileMo42zza = ((rb) this.f12759d).mo42zza();
            if (fileMo42zza.exists()) {
                File[] fileArrListFiles = fileMo42zza.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        try {
                            long length = file.length();
                            qb qbVar = new qb(new BufferedInputStream(new FileInputStream(file)), length);
                            try {
                                pb pbVarA = pb.a(qbVar);
                                pbVarA.f11578a = length;
                                m(pbVarA.f11579b, pbVarA);
                                qbVar.close();
                            } catch (Throwable th2) {
                                qbVar.close();
                                throw th2;
                            }
                        } catch (IOException unused) {
                            file.delete();
                        }
                    }
                }
            } else if (!fileMo42zza.mkdirs()) {
                nb.c("Unable to create cache dir %s", fileMo42zza.getAbsolutePath());
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public File e(String str) {
        return new File(((rb) this.f12759d).mo42zza(), o(str));
    }

    public void m(String str, pb pbVar) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f12758c;
        if (linkedHashMap.containsKey(str)) {
            this.f12756a = (pbVar.f11578a - ((pb) linkedHashMap.get(str)).f11578a) + this.f12756a;
        } else {
            this.f12756a += pbVar.f11578a;
        }
        linkedHashMap.put(str, pbVar);
    }

    public sb(oa0 oa0Var) {
        this.f12758c = new LinkedHashMap(16, 0.75f, true);
        this.f12756a = 0L;
        this.f12759d = oa0Var;
        this.f12757b = 5242880;
    }

    public sb(File file) {
        this.f12758c = new LinkedHashMap(16, 0.75f, true);
        this.f12756a = 0L;
        this.f12759d = new vf(6, this, file);
        this.f12757b = 20971520;
    }

    public sb() {
        this.f12758c = rf.a.f31583a;
        this.f12759d = new HashMap();
    }
}
