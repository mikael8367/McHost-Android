package hg;

import af.d0;
import androidx.room.p0;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import s5.r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends a.a {
    public static String A(File file) {
        Charset charset = sg.a.f32172a;
        kotlin.jvm.internal.m.f(file, "<this>");
        kotlin.jvm.internal.m.f(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strN = p0.n(inputStreamReader);
            inputStreamReader.close();
            return strN;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(inputStreamReader, th2);
                throw th3;
            }
        }
    }

    public static File B(File file, File base) {
        kotlin.jvm.internal.m.f(file, "<this>");
        kotlin.jvm.internal.m.f(base, "base");
        return new File(D(file, base));
    }

    public static File C(File file) {
        File file2 = new File("image_cache");
        String path = file2.getPath();
        kotlin.jvm.internal.m.e(path, "getPath(...)");
        if (a.a.f(path) > 0) {
            return file2;
        }
        String string = file.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        if (string.length() != 0) {
            char c10 = File.separatorChar;
            if (!sg.k.j0(string, c10)) {
                return new File(string + c10 + file2);
            }
        }
        return new File(string + file2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    public static final String D(File file, File base) {
        kotlin.jvm.internal.m.f(file, "<this>");
        kotlin.jvm.internal.m.f(base, "base");
        c cVarX = x(a.a.m(file));
        ?? r7 = cVarX.f23434b;
        c cVarX2 = x(a.a.m(base));
        ?? r10 = cVarX2.f23434b;
        boolean zEquals = cVarX.f23433a.equals(cVarX2.f23433a);
        String string = null;
        if (zEquals) {
            int size = r10.size();
            int size2 = r7.size();
            int iMin = Math.min(size2, size);
            int i4 = 0;
            while (i4 < iMin && kotlin.jvm.internal.m.a(r7.get(i4), r10.get(i4))) {
                i4++;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = size - 1;
            if (i4 <= i10) {
                while (true) {
                    if (!kotlin.jvm.internal.m.a(((File) r10.get(i10)).getName(), "..")) {
                        sb2.append("..");
                        if (i10 != i4) {
                            sb2.append(File.separatorChar);
                        }
                        if (i10 != i4) {
                            i10--;
                        } else {
                            if (i4 < size2) {
                                if (i4 < size) {
                                    sb2.append(File.separatorChar);
                                }
                                List listG0 = wf.m.g0(i4, (List) r7);
                                String separator = File.separator;
                                kotlin.jvm.internal.m.e(separator, "separator");
                                wf.m.r0(listG0, sb2, separator, null, 124);
                            }
                            string = sb2.toString();
                        }
                    }
                }
            } else {
                if (i4 < size2) {
                    if (i4 < size) {
                        sb2.append(File.separatorChar);
                    }
                    List listG1 = wf.m.g0(i4, (List) r7);
                    String separator2 = File.separator;
                    kotlin.jvm.internal.m.e(separator2, "separator");
                    wf.m.r0(listG1, sb2, separator2, null, 124);
                }
                string = sb2.toString();
            }
        }
        if (string != null) {
            return string;
        }
        throw new IllegalArgumentException("this and base files have different roots: " + file + " and " + base + '.');
    }

    public static final j E(File file, k kVar) {
        kotlin.jvm.internal.m.f(file, "<this>");
        return new j(file, kVar, null, null, Integer.MAX_VALUE);
    }

    public static j F(File file) {
        kotlin.jvm.internal.m.f(file, "<this>");
        return E(file, k.f23454a);
    }

    public static void G(File file, byte[] array) throws IOException {
        kotlin.jvm.internal.m.f(array, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(array);
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    public static void H(File file, String text) {
        Charset charset = sg.a.f32172a;
        kotlin.jvm.internal.m.f(file, "<this>");
        kotlin.jvm.internal.m.f(text, "text");
        kotlin.jvm.internal.m.f(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            I(fileOutputStream, text, charset);
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    public static final void I(FileOutputStream fileOutputStream, String text, Charset charset) throws IOException {
        kotlin.jvm.internal.m.f(text, "text");
        if (text.length() < 16384) {
            byte[] bytes = text.getBytes(charset);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        kotlin.jvm.internal.m.c(charsetEncoderOnUnmappableCharacter);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192 * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        kotlin.jvm.internal.m.e(byteBufferAllocate, "allocate(...)");
        int i4 = 0;
        int i10 = 0;
        while (i4 < text.length()) {
            int iMin = Math.min(8192 - i10, text.length() - i4);
            int i11 = i4 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            kotlin.jvm.internal.m.e(cArrArray, "array(...)");
            text.getChars(i4, i11, cArrArray, i10);
            charBufferAllocate.limit(iMin + i10);
            i10 = 1;
            if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, i11 == text.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i10 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i4 = i11;
        }
    }

    public static void r(File file, String text) {
        Charset charset = sg.a.f32172a;
        kotlin.jvm.internal.m.f(file, "<this>");
        kotlin.jvm.internal.m.f(text, "text");
        kotlin.jvm.internal.m.f(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            I(fileOutputStream, text, charset);
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    public static void s(File file, File file2) {
        gf.c cVar = new gf.c(12);
        if (!file.exists()) {
            cVar.invoke(file, new a(file, 2));
            throw null;
        }
        try {
            j jVarF = F(file);
            h hVar = new h(new j(jVarF.f23449a, jVarF.f23450b, null, new d0(cVar, 6), Integer.MAX_VALUE));
            while (hVar.hasNext()) {
                File file3 = (File) hVar.next();
                if (!file3.exists()) {
                    cVar.invoke(file3, new a(file3, 2));
                    throw null;
                }
                File file4 = new File(file2, D(file3, file));
                if (file4.exists() && (!file3.isDirectory() || !file4.isDirectory())) {
                    cVar.invoke(file4, new a(file3, file4, "The destination file already exists."));
                    throw null;
                }
                if (file3.isDirectory()) {
                    file4.mkdirs();
                } else {
                    t(file3, file4, false, 4);
                    if (file4.length() != file3.length()) {
                        cVar.invoke(file3, new IOException("Source file wasn't copied completely, length of destination file differs."));
                        throw null;
                    }
                }
            }
        } catch (p unused) {
        }
    }

    public static void t(File file, File target, boolean z2, int i4) {
        if ((i4 & 2) != 0) {
            z2 = false;
        }
        kotlin.jvm.internal.m.f(file, "<this>");
        kotlin.jvm.internal.m.f(target, "target");
        if (!file.exists()) {
            throw new a(file, 2);
        }
        if (target.exists()) {
            if (!z2) {
                throw new a(file, target, "The destination file already exists.");
            }
            if (!target.delete()) {
                throw new a(file, target, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (!target.mkdirs()) {
                throw new androidx.datastore.preferences.protobuf.l(file, target, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(target);
            try {
                r.g(fileInputStream, fileOutputStream, 8192);
                fileOutputStream.close();
                fileInputStream.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(fileInputStream, th4);
                throw th5;
            }
        }
    }

    public static boolean u(File file) {
        kotlin.jvm.internal.m.f(file, "<this>");
        h hVar = new h(E(file, k.f23455b));
        while (true) {
            boolean z2 = true;
            while (hVar.hasNext()) {
                File file2 = (File) hVar.next();
                if (file2.delete() || !file2.exists()) {
                    if (z2) {
                    }
                }
                z2 = false;
            }
            return z2;
        }
    }

    public static String v(File file) {
        kotlin.jvm.internal.m.f(file, "<this>");
        String name = file.getName();
        kotlin.jvm.internal.m.e(name, "getName(...)");
        return sg.k.M0('.', name, "");
    }

    public static String w(File file) {
        char c10 = File.separatorChar;
        String path = file.getPath();
        kotlin.jvm.internal.m.e(path, "getPath(...)");
        return c10 != '/' ? sg.r.U(path, c10, '/') : path;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    public static final c x(c cVar) {
        File file = cVar.f23433a;
        ?? r7 = cVar.f23434b;
        ArrayList arrayList = new ArrayList(r7.size());
        for (File file2 : r7) {
            String name = file2.getName();
            if (!kotlin.jvm.internal.m.a(name, ".")) {
                if (!kotlin.jvm.internal.m.a(name, "..")) {
                    arrayList.add(file2);
                } else if (arrayList.isEmpty() || kotlin.jvm.internal.m.a(((File) wf.m.t0(arrayList)).getName(), "..")) {
                    arrayList.add(file2);
                }
            }
        }
        return new c(file, arrayList);
    }

    public static byte[] y(File file) {
        kotlin.jvm.internal.m.f(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i4 = (int) length;
            byte[] bArrCopyOf = new byte[i4];
            int i10 = i4;
            int i11 = 0;
            while (i10 > 0) {
                int i12 = fileInputStream.read(bArrCopyOf, i11, i10);
                if (i12 < 0) {
                    break;
                }
                i10 -= i12;
                i11 += i12;
            }
            if (i10 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i11);
                kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
            } else {
                int i13 = fileInputStream.read();
                if (i13 != -1) {
                    b bVar = new b(8193);
                    bVar.write(i13);
                    r.g(fileInputStream, bVar, 8192);
                    int size = bVar.size() + i4;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrK = bVar.k();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
                    wf.l.w(i4, 0, bVar.size(), bArrK, bArrCopyOf);
                }
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(fileInputStream, th2);
                throw th3;
            }
        }
    }

    public static ArrayList z(File file) {
        Charset charset = sg.a.f32172a;
        kotlin.jvm.internal.m.f(charset, "charset");
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
        try {
            for (String it : (rg.a) p0.j(bufferedReader)) {
                kotlin.jvm.internal.m.f(it, "it");
                arrayList.add(it);
            }
            bufferedReader.close();
            return arrayList;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(bufferedReader, th2);
                throw th3;
            }
        }
    }
}
