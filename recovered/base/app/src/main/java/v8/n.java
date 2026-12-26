package v8;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import w8.n0;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends com.google.android.gms.internal.play_billing.h implements n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34224b;

    public n(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 5);
        z.b(bArr.length == 25);
        this.f34224b = Arrays.hashCode(bArr);
    }

    public static byte[] G1(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean J0(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            e9.a aVarZzd = zzd();
            parcel2.writeNoException();
            p9.g.b(parcel2, aVarZzd);
            return true;
        }
        if (i4 != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f34224b);
        return true;
    }

    public final boolean equals(Object obj) {
        e9.a aVarZzd;
        if (obj instanceof n0) {
            try {
                n0 n0Var = (n0) obj;
                if (n0Var.zze() == this.f34224b && (aVarZzd = n0Var.zzd()) != null) {
                    return Arrays.equals(z1(), (byte[]) e9.b.G1(aVarZzd));
                }
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f34224b;
    }

    public abstract byte[] z1();

    @Override // w8.n0
    public final e9.a zzd() {
        return new e9.b(z1());
    }

    @Override // w8.n0
    public final int zze() {
        return this.f34224b;
    }
}
