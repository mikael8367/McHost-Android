package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class vw0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f13995a = Pattern.compile(".*\\.so$", 2);

    public static boolean a(lh lhVar) {
        int iOrdinal = lhVar.ordinal();
        return iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0032  */
    public static final lh b(Context context, kw0 kw0Var) {
        lh lhVar;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        boolean zExists = file.exists();
        lh lhVar2 = lh.X86;
        lh lhVar3 = lh.ARM7;
        lh lhVar4 = lh.X86_64;
        lh lhVar5 = lh.ARM64;
        lh lhVar6 = lh.RISCV64;
        lh lhVar7 = lh.UNKNOWN;
        lh lhVar8 = lh.UNSUPPORTED;
        if (zExists) {
            File[] fileArrListFiles = file.listFiles(new n81(f13995a));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                if (kw0Var != null) {
                    kw0Var.d(5017, "No .so");
                } else {
                    kw0Var = null;
                }
                lhVar = lhVar7;
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileArrListFiles[0]);
                    try {
                        byte[] bArr = new byte[20];
                        if (fileInputStream.read(bArr) == 20) {
                            byte[] bArr2 = {0, 0};
                            if (bArr[5] == 2) {
                                c(bArr, null, kw0Var);
                            } else {
                                bArr2[0] = bArr[19];
                                bArr2[1] = bArr[18];
                                short s3 = ByteBuffer.wrap(bArr2).getShort();
                                if (s3 == 3) {
                                    lhVar = lhVar2;
                                } else if (s3 == 40) {
                                    lhVar = lhVar3;
                                } else if (s3 == 62) {
                                    lhVar = lhVar4;
                                } else if (s3 == 183) {
                                    lhVar = lhVar5;
                                } else if (s3 != 243) {
                                    c(bArr, null, kw0Var);
                                    lhVar = lhVar8;
                                } else {
                                    lhVar = lhVar6;
                                }
                                fileInputStream.close();
                            }
                        }
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IOException e10) {
                    c(null, e10.toString(), kw0Var);
                }
                lhVar = lhVar8;
            }
        } else {
            if (kw0Var != null) {
                kw0Var.d(5017, "No lib/");
            } else {
                kw0Var = null;
            }
            lhVar = lhVar7;
        }
        if (lhVar == lhVar7) {
            HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
            String property = System.getProperty("os.arch");
            if (TextUtils.isEmpty(property) || !hashSet.contains(property)) {
                try {
                    String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
                    if (strArr == null || strArr.length <= 0) {
                        property = Build.CPU_ABI;
                        if (property == null) {
                            property = Build.CPU_ABI2;
                        }
                    } else {
                        property = strArr[0];
                    }
                } catch (IllegalAccessException e11) {
                    if (kw0Var != null) {
                        kw0Var.c(2024, 0L, e11);
                    }
                } catch (NoSuchFieldException e12) {
                    if (kw0Var != null) {
                        kw0Var.c(2024, 0L, e12);
                    }
                }
            }
            if (TextUtils.isEmpty(property)) {
                c(null, "Empty dev arch", kw0Var);
            } else if (!property.equalsIgnoreCase("i686") && !property.equalsIgnoreCase("x86")) {
                if (property.equalsIgnoreCase("x86_64")) {
                    lhVar2 = lhVar4;
                } else if (property.equalsIgnoreCase("arm64-v8a")) {
                    lhVar2 = lhVar5;
                } else if (property.equalsIgnoreCase("armeabi-v7a") || property.equalsIgnoreCase("armv71")) {
                    lhVar2 = lhVar3;
                } else if (property.equalsIgnoreCase("riscv64")) {
                    lhVar2 = lhVar6;
                } else {
                    c(null, property, kw0Var);
                }
            }
            lhVar2 = lhVar8;
        } else {
            lhVar2 = lhVar;
        }
        if (kw0Var != null) {
            kw0Var.d(5018, lhVar2.name());
        }
        return lhVar2;
    }

    public static final void c(byte[] bArr, String str, kw0 kw0Var) {
        if (kw0Var == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("os.arch:");
        sb2.append(System.getProperty("os.arch"));
        sb2.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb2.append("supported_abis:");
                sb2.append(Arrays.toString(strArr));
                sb2.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb2.append("CPU_ABI:");
        sb2.append(Build.CPU_ABI);
        sb2.append(";CPU_ABI2:");
        sb2.append(Build.CPU_ABI2);
        sb2.append(";");
        if (bArr != null) {
            sb2.append("ELF:");
            sb2.append(Arrays.toString(bArr));
            sb2.append(";");
        }
        if (str != null) {
            sb2.append("dbg:");
            sb2.append(str);
            sb2.append(";");
        }
        kw0Var.d(4007, sb2.toString());
    }
}
