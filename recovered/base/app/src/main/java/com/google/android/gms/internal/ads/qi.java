package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.AEADBadTagException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class qi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f12057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f12058c;

    public qi(int i4) {
        this.f12056a = i4;
        switch (i4) {
            case 1:
                my myVar = new my();
                this.f12057b = myVar;
                this.f12058c = new AtomicInteger(0);
                ry0 ry0Var = new ry0(this, 11);
                myVar.a(new ka1(0, myVar, ry0Var), ky.f9970h);
                break;
            case 8:
                this.f12058c = new int[2];
                break;
            default:
                this.f12057b = null;
                this.f12058c = new Object();
                break;
        }
    }

    public static byte[] l(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i4 = iRemaining % 16;
        int i10 = (i4 == 0 ? iRemaining : (iRemaining + 16) - i4) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i10 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i10);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    public abstract int[] a(int i4);

    public int[] b(int i4, int i10) {
        if (i4 < 0 || i10 < 0 || i4 == i10) {
            return null;
        }
        int[] iArr = (int[]) this.f12058c;
        iArr[0] = i4;
        iArr[1] = i10;
        return iArr;
    }

    public abstract Object c(IBinder iBinder);

    public Object d(Context context) throws e9.c {
        Context contextCreatePackageContext;
        if (this.f12058c == null) {
            w8.z.h(context);
            int i4 = v8.i.f34215e;
            try {
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                contextCreatePackageContext = null;
            }
            if (contextCreatePackageContext == null) {
                throw new e9.c("Could not get remote context.");
            }
            try {
                this.f12058c = c((IBinder) contextCreatePackageContext.getClassLoader().loadClass((String) this.f12057b).newInstance());
            } catch (ClassNotFoundException e10) {
                throw new e9.c("Could not load creator class.", e10);
            } catch (IllegalAccessException e11) {
                throw new e9.c("Could not access creator.", e11);
            } catch (InstantiationException e12) {
                throw new e9.c("Could not instantiate creator.", e12);
            }
        }
        return this.f12058c;
    }

    public String e() {
        String str = (String) this.f12057b;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.m.l("text");
        throw null;
    }

    public abstract String f();

    public abstract int[] g(int i4);

    public abstract be1 h(int i4, byte[] bArr);

    public String i(String str, String str2) {
        return ((String) this.f12057b) + str + "?key=" + str2;
    }

    public void j(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        be1 be1Var = (be1) this.f12057b;
        be1Var.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        be1Var.c(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
        int iPosition2 = byteBuffer.position();
        byteBuffer.position(iPosition);
        byteBuffer.limit(iPosition2);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        byte[] bArr4 = new byte[32];
        ((be1) this.f12058c).b(0, bArr).get(bArr4);
        byte[] bArrQ = com.google.android.gms.internal.p000firebaseauthapi.b8.Q(bArr4, l(bArr3, byteBuffer));
        byteBuffer.limit(iLimit);
        byteBuffer.position(iPosition2);
        byteBuffer.put(bArrQ);
    }

    public byte[] k(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((be1) this.f12058c).b(0, bArr).get(bArr4);
            if (!MessageDigest.isEqual(com.google.android.gms.internal.p000firebaseauthapi.b8.Q(bArr4, l(bArr2, byteBuffer)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(iPosition);
            be1 be1Var = (be1) this.f12057b;
            be1Var.getClass();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            be1Var.c(bArr, byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        } catch (GeneralSecurityException e10) {
            throw new AEADBadTagException(e10.toString());
        }
    }

    public abstract be1 m(int i4, byte[] bArr);

    public MessageDigest n() {
        synchronized (this.f12058c) {
            MessageDigest messageDigest = (MessageDigest) this.f12057b;
            if (messageDigest != null) {
                return messageDigest;
            }
            for (int i4 = 0; i4 < 2; i4++) {
                try {
                    this.f12057b = MessageDigest.getInstance("MD5");
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return (MessageDigest) this.f12057b;
        }
    }

    public byte[] o(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((be1) this.f12058c).f(0, bArr).get(bArr4);
            int length = bArr2.length;
            int i4 = length & 15;
            int i10 = i4 == 0 ? length : (length + 16) - i4;
            int iRemaining = byteBuffer.remaining();
            int i11 = iRemaining % 16;
            int i12 = (i11 == 0 ? iRemaining : (iRemaining + 16) - i11) + i10;
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(i12 + 16).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put(bArr2);
            byteBufferOrder.position(i10);
            byteBufferOrder.put(byteBuffer);
            byteBufferOrder.position(i12);
            byteBufferOrder.putLong(length);
            byteBufferOrder.putLong(iRemaining);
            if (!MessageDigest.isEqual(r41.p(bArr4, byteBufferOrder.array()), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(iPosition);
            be1 be1Var = (be1) this.f12057b;
            be1Var.getClass();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            if (bArr.length != be1Var.e()) {
                int iE = be1Var.e();
                throw new GeneralSecurityException(s.f0.m(iE, "The nonce length (in bytes) must be ", new StringBuilder(String.valueOf(iE).length() + 36)));
            }
            int iRemaining2 = byteBuffer.remaining();
            int i13 = iRemaining2 / 64;
            for (int i14 = 0; i14 < i13 + 1; i14++) {
                ByteBuffer byteBufferF = be1Var.f(be1Var.f6552b + i14, bArr);
                if (i14 == i13) {
                    xm1.g(byteBufferAllocate, byteBuffer, byteBufferF, iRemaining2 % 64);
                } else {
                    xm1.g(byteBufferAllocate, byteBuffer, byteBufferF, 64);
                }
            }
            return byteBufferAllocate.array();
        } catch (GeneralSecurityException e10) {
            throw new AEADBadTagException(e10.toString());
        }
    }

    public void p(oy oyVar, ny nyVar) {
        oa0 oa0Var = new oa0(24, this, oyVar, nyVar);
        my myVar = (my) this.f12057b;
        myVar.a(new ka1(0, myVar, oa0Var), ky.f9970h);
    }

    public void q() {
        switch (this.f12056a) {
            case 1:
                ((my) this.f12057b).c(new Exception());
                break;
            default:
                try {
                    ((v7.s0) this.f12057b).v(((p7.a) this.f12058c).f29733a);
                } catch (RemoteException e10) {
                    a8.m.i("#007 Could not call remote method.", e10);
                    return;
                }
                break;
        }
    }

    public void r(String str, Throwable th2) {
        ((my) this.f12057b).c(th2);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.S8)).booleanValue()) {
            u7.k.C.f33314h.e(str, th2);
        }
    }

    public qi(bc0 bc0Var, z7.b0 b0Var) {
        this.f12056a = 2;
        this.f12058c = bc0Var;
        this.f12057b = b0Var;
    }

    public qi(String str) {
        this.f12056a = 6;
        this.f12057b = str;
    }

    public qi(Context context, p7.a aVar) {
        this.f12056a = 7;
        this.f12057b = p7.u.c(context);
        context.getApplicationContext();
        this.f12058c = aVar;
    }

    public qi(byte[] bArr, int i4) throws GeneralSecurityException {
        this.f12056a = i4;
        switch (i4) {
            case 5:
                if (hc.c(1)) {
                    this.f12057b = m(1, bArr);
                    this.f12058c = m(0, bArr);
                    return;
                }
                throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
            default:
                if (bp1.t(1)) {
                    this.f12057b = h(1, bArr);
                    this.f12058c = h(0, bArr);
                    return;
                }
                throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
    }

    public qi(String str, we.d dVar) {
        this.f12056a = 4;
        this.f12057b = str;
        this.f12058c = dVar;
    }

    public qi(od.a aVar) {
        this.f12056a = 9;
        this.f12057b = aVar;
        this.f12058c = new ze.f(aVar);
    }
}
