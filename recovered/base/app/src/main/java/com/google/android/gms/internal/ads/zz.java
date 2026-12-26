package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zz extends yz {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f15868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f15867f = Collections.synchronizedSet(new HashSet());
    public static final DecimalFormat C = new DecimalFormat("#,###");

    /* JADX WARN: Code duplicated, block: B:18:0x006b  */
    /* JADX WARN: Code duplicated, block: B:191:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:195:0x04db  */
    /* JADX WARN: Code duplicated, block: B:196:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:199:0x0516  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r35v0, types: [com.google.android.gms.internal.ads.yz, com.google.android.gms.internal.ads.zz] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // com.google.android.gms.internal.ads.yz
    public final boolean h(String str) throws Throwable {
        int i4;
        String str2;
        String str3;
        String string;
        FileOutputStream fileOutputStream;
        ?? r7;
        ?? r10;
        String str4;
        FileOutputStream fileOutputStream2;
        ?? r11;
        ?? r12;
        String string2;
        boolean z2;
        ?? r13;
        String str5;
        int i10;
        boolean zDelete;
        String str6 = str;
        String str7 = " at ";
        String str8 = "HTTP status code ";
        if (this.f15868d == null) {
            q(str6, null, "noCacheDir", null);
            return false;
        }
        while (true) {
            File file = this.f15868d;
            if (file == null) {
                i4 = 0;
            } else {
                File[] fileArrListFiles = file.listFiles();
                int length = fileArrListFiles.length;
                int i11 = 0;
                int i12 = 0;
                while (i11 < length) {
                    int i13 = i11;
                    int i14 = length;
                    if (!fileArrListFiles[i11].getName().endsWith(".done")) {
                        i12++;
                    }
                    i11 = i13 + 1;
                    length = i14;
                }
                i4 = i12;
            }
            ul ulVar = yl.f15290y;
            String str9 = str7;
            v7.r rVar = v7.r.f34166e;
            String str10 = str8;
            if (i4 > ((Integer) rVar.f34169c.a(ulVar)).intValue()) {
                File file2 = this.f15868d;
                if (file2 == null) {
                    zDelete = false;
                } else {
                    File[] fileArrListFiles2 = file2.listFiles();
                    int length2 = fileArrListFiles2.length;
                    long j = Long.MAX_VALUE;
                    int i15 = 0;
                    File file3 = null;
                    while (i15 < length2) {
                        File file4 = fileArrListFiles2[i15];
                        int i16 = i15;
                        int i17 = length2;
                        if (!file4.getName().endsWith(".done")) {
                            long jLastModified = file4.lastModified();
                            if (jLastModified < j) {
                                file3 = file4;
                                j = jLastModified;
                            }
                        }
                        i15 = i16 + 1;
                        length2 = i17;
                    }
                    if (file3 != null) {
                        zDelete = file3.delete();
                        File fileS = s(file3);
                        if (fileS.isFile()) {
                            zDelete &= fileS.delete();
                        }
                    } else {
                        zDelete = false;
                    }
                }
                if (!zDelete) {
                    int i18 = z7.z.f37050b;
                    a8.m.f("Unable to expire stream cache");
                    q(str6, null, "expireFailed", null);
                    return false;
                }
                str7 = str9;
                str8 = str10;
            } else {
                File file5 = new File(new File(this.f15868d, a8.f.d(str6, "MD5")).getPath());
                File fileS2 = s(file5);
                if (file5.isFile() && fileS2.isFile()) {
                    int length3 = (int) file5.length();
                    String strValueOf = String.valueOf(str6);
                    int i19 = z7.z.f37050b;
                    a8.m.a("Stream cache hit at ".concat(strValueOf));
                    a8.f.f287b.post(new vz((yz) this, str6, file5.getAbsolutePath(), length3));
                    return true;
                }
                String strValueOf2 = String.valueOf(this.f15868d.getAbsolutePath());
                String strValueOf3 = String.valueOf(str6);
                Set set = f15867f;
                String strConcat = strValueOf2.concat(strValueOf3);
                synchronized (set) {
                    try {
                        if (set.contains(strConcat)) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 36);
                            sb2.append("Stream cache already in progress at ");
                            sb2.append(str6);
                            String string3 = sb2.toString();
                            int i20 = z7.z.f37050b;
                            a8.m.f(string3);
                            q(str6, file5.getAbsolutePath(), "inProgress", null);
                            return false;
                        }
                        set.add(strConcat);
                        try {
                            str2 = "error";
                            try {
                                ap0 ap0Var = ap0.G;
                                sx0 sx0Var = new sx0();
                                sx0Var.f12963a = ap0Var;
                                sx0Var.f12964b = null;
                                HttpURLConnection httpURLConnectionK = sx0Var.k(new vb1(str6, 6));
                                int responseCode = httpURLConnectionK.getResponseCode();
                                if (responseCode >= 400) {
                                    str3 = "badUrl";
                                    try {
                                        String string4 = Integer.toString(responseCode);
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(string4).length() + 27);
                                        sb3.append("HTTP request failed. Code: ");
                                        sb3.append(string4);
                                        string = sb3.toString();
                                        try {
                                            StringBuilder sb4 = new StringBuilder(String.valueOf(responseCode).length() + 21 + String.valueOf(str6).length());
                                            sb4.append(str10);
                                            sb4.append(responseCode);
                                            sb4.append(str9);
                                            sb4.append(str6);
                                            throw new IOException(sb4.toString());
                                        } catch (IOException e10) {
                                            e = e10;
                                            fileOutputStream = null;
                                            r10 = str6;
                                            r7 = strConcat;
                                            if (e instanceof RuntimeException) {
                                                u7.k.C.f33314h.d("VideoStreamFullFileCache.preload", e);
                                            }
                                            fileOutputStream.close();
                                            if (this.f15869e) {
                                                String strJ = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 26), "Preload aborted for URL \"", r10, "\"");
                                                int i21 = z7.z.f37050b;
                                                a8.m.e(strJ);
                                            } else {
                                                String strJ2 = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 25), "Preload failed for URL \"", r10, "\"");
                                                int i22 = z7.z.f37050b;
                                                a8.m.g(strJ2, e);
                                            }
                                            if (file5.exists()) {
                                                a8.m.f("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                            }
                                            q(r10, file5.getAbsolutePath(), str3, string);
                                            f15867f.remove(r7);
                                            return false;
                                        } catch (RuntimeException e11) {
                                            e = e11;
                                            fileOutputStream = null;
                                            r10 = str6;
                                            r7 = strConcat;
                                            if (e instanceof RuntimeException) {
                                                u7.k.C.f33314h.d("VideoStreamFullFileCache.preload", e);
                                            }
                                            fileOutputStream.close();
                                            if (this.f15869e) {
                                                String strJ3 = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 26), "Preload aborted for URL \"", r10, "\"");
                                                int i23 = z7.z.f37050b;
                                                a8.m.e(strJ3);
                                            } else {
                                                String strJ4 = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 25), "Preload failed for URL \"", r10, "\"");
                                                int i24 = z7.z.f37050b;
                                                a8.m.g(strJ4, e);
                                            }
                                            if (file5.exists()) {
                                                a8.m.f("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                            }
                                            q(r10, file5.getAbsolutePath(), str3, string);
                                            f15867f.remove(r7);
                                            return false;
                                        }
                                    } catch (IOException e12) {
                                        e = e12;
                                        string = null;
                                        fileOutputStream = null;
                                        r10 = str6;
                                        r7 = strConcat;
                                        if (e instanceof RuntimeException) {
                                            u7.k.C.f33314h.d("VideoStreamFullFileCache.preload", e);
                                        }
                                        fileOutputStream.close();
                                        if (this.f15869e) {
                                            String strJ5 = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 26), "Preload aborted for URL \"", r10, "\"");
                                            int i25 = z7.z.f37050b;
                                            a8.m.e(strJ5);
                                        } else {
                                            String strJ6 = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 25), "Preload failed for URL \"", r10, "\"");
                                            int i26 = z7.z.f37050b;
                                            a8.m.g(strJ6, e);
                                        }
                                        if (file5.exists()) {
                                            a8.m.f("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                        }
                                        q(r10, file5.getAbsolutePath(), str3, string);
                                        f15867f.remove(r7);
                                        return false;
                                    } catch (RuntimeException e13) {
                                        e = e13;
                                        string = null;
                                        fileOutputStream = null;
                                        r10 = str6;
                                        r7 = strConcat;
                                        if (e instanceof RuntimeException) {
                                            u7.k.C.f33314h.d("VideoStreamFullFileCache.preload", e);
                                        }
                                        fileOutputStream.close();
                                        if (this.f15869e) {
                                            String strJ7 = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 26), "Preload aborted for URL \"", r10, "\"");
                                            int i27 = z7.z.f37050b;
                                            a8.m.e(strJ7);
                                        } else {
                                            String strJ8 = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 25), "Preload failed for URL \"", r10, "\"");
                                            int i28 = z7.z.f37050b;
                                            a8.m.g(strJ8, e);
                                        }
                                        if (file5.exists()) {
                                            a8.m.f("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                        }
                                        q(r10, file5.getAbsolutePath(), str3, string);
                                        f15867f.remove(r7);
                                        return false;
                                    }
                                }
                                try {
                                    int contentLength = httpURLConnectionK.getContentLength();
                                    if (contentLength < 0) {
                                        StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 55);
                                        sb5.append("Stream cache aborted, missing content-length header at ");
                                        sb5.append(str6);
                                        String string5 = sb5.toString();
                                        int i29 = z7.z.f37050b;
                                        a8.m.f(string5);
                                        q(str6, file5.getAbsolutePath(), "contentLengthMissing", null);
                                        set.remove(strConcat);
                                        return false;
                                    }
                                    DecimalFormat decimalFormat = C;
                                    str3 = " sec";
                                    String str11 = decimalFormat.format(contentLength);
                                    int iIntValue = ((Integer) rVar.f34169c.a(yl.f15307z)).intValue();
                                    String str12 = "File too big for full file cache. Size: ";
                                    if (contentLength > iIntValue) {
                                        StringBuilder sb6 = new StringBuilder(String.valueOf(str11).length() + 33 + String.valueOf(str6).length());
                                        sb6.append("Content length ");
                                        sb6.append(str11);
                                        sb6.append(" exceeds limit at ");
                                        sb6.append(str6);
                                        String string6 = sb6.toString();
                                        int i30 = z7.z.f37050b;
                                        a8.m.f(string6);
                                        StringBuilder sb7 = new StringBuilder(String.valueOf(str11).length() + 40);
                                        sb7.append("File too big for full file cache. Size: ");
                                        sb7.append(str11);
                                        q(str6, file5.getAbsolutePath(), "sizeExceeded", sb7.toString());
                                        set.remove(strConcat);
                                        return false;
                                    }
                                    StringBuilder sb8 = new StringBuilder(String.valueOf(str11).length() + 20 + String.valueOf(str6).length());
                                    sb8.append("Caching ");
                                    sb8.append(str11);
                                    sb8.append(" bytes from ");
                                    sb8.append(str6);
                                    String string7 = sb8.toString();
                                    int i31 = z7.z.f37050b;
                                    a8.m.a(string7);
                                    ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(httpURLConnectionK.getInputStream());
                                    FileOutputStream fileOutputStream3 = new FileOutputStream(file5);
                                    try {
                                        FileChannel channel = fileOutputStream3.getChannel();
                                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
                                        u7.k.C.f33316k.getClass();
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        try {
                                            long jLongValue = ((Long) rVar.f34169c.a(yl.f15193s0)).longValue();
                                            Object obj = new Object();
                                            long jLongValue2 = ((Long) rVar.f34169c.a(yl.f15177r0)).longValue();
                                            long j10 = Long.MIN_VALUE;
                                            int i32 = 0;
                                            strConcat = strConcat;
                                            ?? r14 = contentLength;
                                            while (true) {
                                                ?? r15 = readableByteChannelNewChannel.read(byteBufferAllocate);
                                                if (r15 < 0) {
                                                    String str13 = strConcat;
                                                    fileOutputStream3.close();
                                                    if (a8.m.j(3)) {
                                                        String str14 = decimalFormat.format(i32);
                                                        StringBuilder sb9 = new StringBuilder(String.valueOf(str14).length() + 22 + String.valueOf(str).length());
                                                        sb9.append("Preloaded ");
                                                        sb9.append(str14);
                                                        sb9.append(" bytes from ");
                                                        sb9.append(str);
                                                        a8.m.a(sb9.toString());
                                                    }
                                                    file5.setReadable(true, false);
                                                    if (fileS2.isFile()) {
                                                        fileS2.setLastModified(System.currentTimeMillis());
                                                    } else {
                                                        try {
                                                            fileS2.createNewFile();
                                                        } catch (IOException unused) {
                                                        }
                                                    }
                                                    a8.f.f287b.post(new vz((yz) this, str, file5.getAbsolutePath(), i32));
                                                    f15867f.remove(str13);
                                                    return true;
                                                }
                                                int i33 = i32 + r15;
                                                try {
                                                    if (i33 <= iIntValue) {
                                                        byteBufferAllocate.flip();
                                                        while (channel.write(byteBufferAllocate) > 0) {
                                                            fileOutputStream3 = fileOutputStream3;
                                                        }
                                                        byteBufferAllocate.clear();
                                                        if (System.currentTimeMillis() - jCurrentTimeMillis > 1000 * jLongValue2) {
                                                            r15 = str;
                                                            r14 = strConcat;
                                                            fileOutputStream2 = fileOutputStream3;
                                                            try {
                                                                String string8 = Long.toString(jLongValue2);
                                                                StringBuilder sb10 = new StringBuilder(String.valueOf(string8).length() + 29);
                                                                sb10.append("Timeout exceeded. Limit: ");
                                                                sb10.append(string8);
                                                                sb10.append(str3);
                                                                string2 = sb10.toString();
                                                                try {
                                                                    throw new IOException("stream cache time limit exceeded");
                                                                } catch (IOException | RuntimeException e14) {
                                                                    e = e14;
                                                                    str3 = "downloadTimeout";
                                                                }
                                                            } catch (IOException | RuntimeException e15) {
                                                                e = e15;
                                                                str3 = "downloadTimeout";
                                                                r11 = r14;
                                                                r12 = r15;
                                                                fileOutputStream = fileOutputStream2;
                                                                string = null;
                                                                r10 = r12;
                                                                r7 = r11;
                                                                if (e instanceof RuntimeException) {
                                                                    u7.k.C.f33314h.d("VideoStreamFullFileCache.preload", e);
                                                                }
                                                                fileOutputStream.close();
                                                                if (this.f15869e) {
                                                                    String strJ9 = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 26), "Preload aborted for URL \"", r10, "\"");
                                                                    int i210 = z7.z.f37050b;
                                                                    a8.m.e(strJ9);
                                                                } else {
                                                                    String strJ10 = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 25), "Preload failed for URL \"", r10, "\"");
                                                                    int i211 = z7.z.f37050b;
                                                                    a8.m.g(strJ10, e);
                                                                }
                                                                if (file5.exists()) {
                                                                    a8.m.f("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                                                }
                                                                q(r10, file5.getAbsolutePath(), str3, string);
                                                                f15867f.remove(r7);
                                                                return false;
                                                            }
                                                        } else {
                                                            if (this.f15869e) {
                                                                throw new IOException("abort requested");
                                                            }
                                                            synchronized (obj) {
                                                                try {
                                                                    u7.k.C.f33316k.getClass();
                                                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                    if (j10 + jLongValue > jElapsedRealtime) {
                                                                        z2 = false;
                                                                    } else {
                                                                        j10 = jElapsedRealtime;
                                                                        z2 = true;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    while (true) {
                                                                        try {
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            if (z2) {
                                                                String str15 = strConcat;
                                                                try {
                                                                    String str16 = str12;
                                                                    i10 = i33;
                                                                    fileOutputStream2 = fileOutputStream3;
                                                                    str5 = str16;
                                                                    r13 = r14;
                                                                    str4 = str15;
                                                                    str6 = str;
                                                                    try {
                                                                        try {
                                                                            a8.f.f287b.post(new rz(this, str6, file5.getAbsolutePath(), i10, r13 == true ? 1 : 0));
                                                                        } catch (RuntimeException e16) {
                                                                            e = e16;
                                                                        }
                                                                    } catch (IOException e17) {
                                                                        e = e17;
                                                                    }
                                                                } catch (IOException | RuntimeException e18) {
                                                                    e = e18;
                                                                    str4 = str15;
                                                                    fileOutputStream2 = fileOutputStream3;
                                                                    str6 = str;
                                                                }
                                                            } else {
                                                                r13 = r14;
                                                                fileOutputStream2 = fileOutputStream3;
                                                                str4 = strConcat;
                                                                str5 = str12;
                                                                i10 = i33;
                                                            }
                                                            i32 = i10;
                                                            str12 = str5;
                                                            strConcat = str4;
                                                            readableByteChannelNewChannel = readableByteChannelNewChannel;
                                                            iIntValue = iIntValue;
                                                            fileOutputStream3 = fileOutputStream2;
                                                            r14 = r13;
                                                        }
                                                    } else {
                                                        r15 = str;
                                                        r14 = strConcat;
                                                        String str17 = str12;
                                                        fileOutputStream2 = fileOutputStream3;
                                                        str3 = "sizeExceeded";
                                                        String string9 = Integer.toString(i33);
                                                        StringBuilder sb11 = new StringBuilder(String.valueOf(string9).length() + 40);
                                                        sb11.append(str17);
                                                        sb11.append(string9);
                                                        string2 = sb11.toString();
                                                        try {
                                                            throw new IOException("stream cache file size limit exceeded");
                                                        } catch (IOException e19) {
                                                            e = e19;
                                                        } catch (RuntimeException e20) {
                                                            e = e20;
                                                        }
                                                    }
                                                    r7 = r14;
                                                    string = string2;
                                                    fileOutputStream = fileOutputStream2;
                                                    r10 = r15;
                                                } catch (IOException e21) {
                                                    e = e21;
                                                } catch (RuntimeException e22) {
                                                    e = e22;
                                                }
                                                r11 = str4;
                                                str3 = str2;
                                                r12 = str6;
                                                fileOutputStream = fileOutputStream2;
                                                string = null;
                                                r10 = r12;
                                                r7 = r11;
                                            }
                                        } catch (IOException | RuntimeException e23) {
                                            e = e23;
                                            str6 = str;
                                            str4 = strConcat;
                                            fileOutputStream2 = fileOutputStream3;
                                        }
                                    } catch (IOException e24) {
                                        e = e24;
                                    } catch (RuntimeException e25) {
                                        e = e25;
                                    }
                                } catch (IOException | RuntimeException e26) {
                                    e = e26;
                                    str3 = str2;
                                    string = null;
                                    fileOutputStream = null;
                                    r10 = str6;
                                    r7 = strConcat;
                                }
                                if (e instanceof RuntimeException) {
                                    u7.k.C.f33314h.d("VideoStreamFullFileCache.preload", e);
                                }
                                try {
                                    fileOutputStream.close();
                                } catch (IOException | NullPointerException unused2) {
                                }
                                if (this.f15869e) {
                                    String strJ11 = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 26), "Preload aborted for URL \"", r10, "\"");
                                    int i212 = z7.z.f37050b;
                                    a8.m.e(strJ11);
                                } else {
                                    String strJ12 = a4.a.j(new StringBuilder(String.valueOf((Object) r10).length() + 25), "Preload failed for URL \"", r10, "\"");
                                    int i213 = z7.z.f37050b;
                                    a8.m.g(strJ12, e);
                                }
                                if (file5.exists() && !file5.delete()) {
                                    a8.m.f("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                }
                                q(r10, file5.getAbsolutePath(), str3, string);
                                f15867f.remove(r7);
                                return false;
                            } catch (IOException e27) {
                                e = e27;
                            } catch (RuntimeException e28) {
                                e = e28;
                            }
                        } catch (IOException | RuntimeException e29) {
                            e = e29;
                            str2 = "error";
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final void p() {
        this.f15869e = true;
    }

    public final File s(File file) {
        return new File(new File(this.f15868d, String.valueOf(file.getName()).concat(".done")).getPath());
    }
}
