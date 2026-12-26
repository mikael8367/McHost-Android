package com.google.android.gms.internal.p000firebaseauthapi;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f16688a = new Object();

    public static boolean b(String str) {
        synchronized (f16688a) {
            try {
                String strU = b8.u(str);
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    if (keyStore.containsAlias(strU)) {
                        return false;
                    }
                    KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(strU, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build();
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                    keyGenerator.init(keyGenParameterSpecBuild);
                    keyGenerator.generateKey();
                    return true;
                } catch (IOException e10) {
                    throw new GeneralSecurityException(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final n7 a(String str) {
        n7 n7Var;
        try {
            synchronized (f16688a) {
                try {
                    n7Var = new n7(b8.u(str));
                    byte[] bArrA = v8.a(10);
                    byte[] bArr = new byte[0];
                    if (!Arrays.equals(bArrA, n7Var.a(n7Var.b(bArrA, bArr), bArr))) {
                        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return n7Var;
        } catch (IOException e10) {
            throw new GeneralSecurityException(e10);
        }
    }
}
