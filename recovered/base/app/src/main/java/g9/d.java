package g9;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import bf.x0;
import cf.g1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q9.b0;
import q9.d0;
import q9.i0;
import q9.j0;
import q9.n;
import q9.n0;
import q9.o0;
import q9.p0;
import q9.q0;
import q9.r0;
import q9.s0;
import q9.t0;
import q9.v0;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends f {
    public static final Parcelable.Creator<d> CREATOR = new q(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f22144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f22145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f22146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f22147d;

    public d(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        z.h(bArr);
        j0 j0VarI = j0.i(bArr.length, bArr);
        z.h(bArr2);
        j0 j0VarI2 = j0.i(bArr2.length, bArr2);
        z.h(bArr3);
        j0 j0VarI3 = j0.i(bArr3.length, bArr3);
        this.f22144a = j0VarI;
        this.f22145b = j0VarI2;
        this.f22146c = j0VarI3;
        z.h(strArr);
        this.f22147d = strArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return z.l(this.f22144a, dVar.f22144a) && z.l(this.f22145b, dVar.f22145b) && z.l(this.f22146c, dVar.f22146c);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0145 A[Catch: JSONException -> 0x0021, s0 -> 0x01a9, TRY_LEAVE, TryCatch #4 {s0 -> 0x01a9, blocks: (B:41:0x0111, B:47:0x0134, B:49:0x0145, B:54:0x015b, B:57:0x0177, B:59:0x018c, B:61:0x0191, B:64:0x01ac, B:65:0x01b1, B:66:0x01b2, B:67:0x01b9, B:72:0x01c6, B:74:0x01d3, B:76:0x01e0, B:77:0x01f5, B:78:0x01fa, B:79:0x01fb, B:80:0x0200, B:86:0x0222, B:87:0x0227), top: B:125:0x0111, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d3 A[Catch: JSONException -> 0x0021, s0 -> 0x01a9, TryCatch #4 {s0 -> 0x01a9, blocks: (B:41:0x0111, B:47:0x0134, B:49:0x0145, B:54:0x015b, B:57:0x0177, B:59:0x018c, B:61:0x0191, B:64:0x01ac, B:65:0x01b1, B:66:0x01b2, B:67:0x01b9, B:72:0x01c6, B:74:0x01d3, B:76:0x01e0, B:77:0x01f5, B:78:0x01fa, B:79:0x01fb, B:80:0x0200, B:86:0x0222, B:87:0x0227), top: B:125:0x0111, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01e0 A[Catch: JSONException -> 0x0021, s0 -> 0x01a9, TryCatch #4 {s0 -> 0x01a9, blocks: (B:41:0x0111, B:47:0x0134, B:49:0x0145, B:54:0x015b, B:57:0x0177, B:59:0x018c, B:61:0x0191, B:64:0x01ac, B:65:0x01b1, B:66:0x01b2, B:67:0x01b9, B:72:0x01c6, B:74:0x01d3, B:76:0x01e0, B:77:0x01f5, B:78:0x01fa, B:79:0x01fb, B:80:0x0200, B:86:0x0222, B:87:0x0227), top: B:125:0x0111, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01f5 A[Catch: JSONException -> 0x0021, s0 -> 0x01a9, TryCatch #4 {s0 -> 0x01a9, blocks: (B:41:0x0111, B:47:0x0134, B:49:0x0145, B:54:0x015b, B:57:0x0177, B:59:0x018c, B:61:0x0191, B:64:0x01ac, B:65:0x01b1, B:66:0x01b2, B:67:0x01b9, B:72:0x01c6, B:74:0x01d3, B:76:0x01e0, B:77:0x01f5, B:78:0x01fa, B:79:0x01fb, B:80:0x0200, B:86:0x0222, B:87:0x0227), top: B:125:0x0111, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01fb A[Catch: JSONException -> 0x0021, s0 -> 0x01a9, TryCatch #4 {s0 -> 0x01a9, blocks: (B:41:0x0111, B:47:0x0134, B:49:0x0145, B:54:0x015b, B:57:0x0177, B:59:0x018c, B:61:0x0191, B:64:0x01ac, B:65:0x01b1, B:66:0x01b2, B:67:0x01b9, B:72:0x01c6, B:74:0x01d3, B:76:0x01e0, B:77:0x01f5, B:78:0x01fa, B:79:0x01fb, B:80:0x0200, B:86:0x0222, B:87:0x0227), top: B:125:0x0111, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0221  */
    public final JSONObject g() {
        t0 t0Var;
        t0 t0Var2;
        j0 j0Var;
        String[] strArr = this.f22147d;
        try {
            JSONObject jSONObject = new JSONObject();
            j0 j0Var2 = this.f22145b;
            if (j0Var2 != null) {
                jSONObject.put("clientDataJSON", b9.b.f(j0Var2.j()));
            }
            j0 j0Var3 = this.f22146c;
            if (j0Var3 != null) {
                jSONObject.put("attestationObject", b9.b.f(j0Var3.j()));
            }
            JSONArray jSONArray = new JSONArray();
            for (int i4 = 0; i4 < strArr.length; i4++) {
                if (strArr[i4].equals("cable")) {
                    jSONArray.put(i4, "hybrid");
                } else {
                    jSONArray.put(i4, strArr[i4]);
                }
            }
            jSONObject.put("transports", jSONArray);
            try {
                try {
                    t0 t0Var3 = (t0) ((q0) t0.d(j0Var3.j()).b(q0.class)).f30434b.get(new r0("authData"));
                    if (t0Var3 == null) {
                        throw new IllegalArgumentException("attestation object missing authData");
                    }
                    j0 j0Var4 = ((n0) t0Var3.b(n0.class)).f30427a;
                    byte[] bArr = j0Var4.f30414b;
                    ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(bArr, 0, j0Var4.e()).asReadOnlyBuffer();
                    try {
                        byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 32);
                        if ((byteBufferAsReadOnlyBuffer.get() & 64) == 0) {
                            throw new IllegalArgumentException("authData does not include credential data");
                        }
                        byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 4);
                        byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 16);
                        byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + byteBufferAsReadOnlyBuffer.getShort());
                        try {
                            try {
                                int iPosition = byteBufferAsReadOnlyBuffer.position();
                                int iH = j0.h(iPosition, bArr.length, j0Var4.e());
                                v0 v0Var = new v0((iH == 0 ? j0.f30412c : new i0(bArr, iPosition, iH)).g());
                                try {
                                    t0 t0VarK = q9.a.k(v0Var);
                                    try {
                                        v0Var.close();
                                    } catch (IOException unused) {
                                    }
                                    n nVar = ((q0) t0VarK.b(q0.class)).f30434b;
                                    t0 t0Var4 = (t0) nVar.get(new p0(3L));
                                    t0 t0Var5 = (t0) nVar.get(new p0(1L));
                                    if (t0Var4 == null || t0Var5 == null) {
                                        throw new IllegalArgumentException("COSE key missing required fields");
                                    }
                                    try {
                                        long j = ((p0) t0Var4.b(p0.class)).f30432a;
                                        long j10 = ((p0) t0Var5.b(p0.class)).f30432a;
                                        byte[] bArrJ = null;
                                        if (j10 == 1) {
                                            t0Var = (t0) nVar.get(new p0(-1L));
                                            if (t0Var != null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j11 = ((p0) t0Var.b(p0.class)).f30432a;
                                            if (j10 != 2 && j11 == 1) {
                                                t0 t0Var6 = (t0) nVar.get(new p0(-2L));
                                                t0 t0Var7 = (t0) nVar.get(new p0(-3L));
                                                if (t0Var6 == null || t0Var7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                j0 j0Var5 = ((n0) t0Var6.b(n0.class)).f30427a;
                                                j0 j0Var6 = ((n0) t0Var7.b(n0.class)).f30427a;
                                                if (j0Var5.f30414b.length != 32 || j0Var6.f30414b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArrJ = q9.a.j(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), j0Var5.j(), j0Var6.j());
                                            } else if (j10 == 1 && j11 == 6) {
                                                t0Var2 = (t0) nVar.get(new p0(-2L));
                                                if (t0Var2 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                j0Var = ((n0) t0Var2.b(n0.class)).f30427a;
                                                if (j0Var.f30414b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArrJ = q9.a.j(Base64.decode("MCowBQYDK2VwAyEA", 0), j0Var.j());
                                            }
                                        } else if (j10 == 2) {
                                            j10 = 2;
                                            t0Var = (t0) nVar.get(new p0(-1L));
                                            if (t0Var != null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j12 = ((p0) t0Var.b(p0.class)).f30432a;
                                            if (j10 != 2) {
                                                if (j10 == 1) {
                                                    t0Var2 = (t0) nVar.get(new p0(-2L));
                                                    if (t0Var2 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    j0Var = ((n0) t0Var2.b(n0.class)).f30427a;
                                                    if (j0Var.f30414b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArrJ = q9.a.j(Base64.decode("MCowBQYDK2VwAyEA", 0), j0Var.j());
                                                }
                                            } else if (j10 == 1) {
                                                t0Var2 = (t0) nVar.get(new p0(-2L));
                                                if (t0Var2 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                j0Var = ((n0) t0Var2.b(n0.class)).f30427a;
                                                if (j0Var.f30414b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArrJ = q9.a.j(Base64.decode("MCowBQYDK2VwAyEA", 0), j0Var.j());
                                            }
                                        }
                                        byte[] bArr2 = bArrJ;
                                        jSONObject.put("authenticatorData", b9.b.f(j0Var4.j()));
                                        jSONObject.put("publicKeyAlgorithm", j);
                                        if (bArr2 != null) {
                                            jSONObject.put("publicKey", Base64.encodeToString(bArr2, 11));
                                        }
                                        return jSONObject;
                                    } catch (s0 e10) {
                                        throw new IllegalArgumentException("COSE key ill-formed", e10);
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        v0Var.close();
                                    } catch (IOException unused2) {
                                    }
                                    throw th2;
                                }
                            } catch (s0 e11) {
                                e = e11;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (o0 e12) {
                            e = e12;
                            throw new IllegalArgumentException("failed to parse COSE key", e);
                        }
                    } catch (IllegalArgumentException e13) {
                        throw new IllegalArgumentException("ill-formed authenticator data", e13);
                    }
                } catch (s0 e14) {
                    throw new IllegalArgumentException("authData value has wrong type", e14);
                }
            } catch (o0 e15) {
                e = e15;
                throw new IllegalArgumentException("failed to parse attestation object", e);
            } catch (s0 e16) {
                e = e16;
                throw new IllegalArgumentException("failed to parse attestation object", e);
            }
        } catch (JSONException e17) {
            throw new RuntimeException("Error encoding AuthenticatorAttestationResponse to JSON object", e17);
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.f22144a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f22145b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f22146c}))});
    }

    public final String toString() {
        x0 x0Var = new x0(getClass().getSimpleName());
        b0 b0Var = d0.f30390d;
        byte[] bArrJ = this.f22144a.j();
        x0Var.C(b0Var.c(bArrJ.length, bArrJ), "keyHandle");
        byte[] bArrJ2 = this.f22145b.j();
        x0Var.C(b0Var.c(bArrJ2.length, bArrJ2), "clientDataJSON");
        byte[] bArrJ3 = this.f22146c.j();
        x0Var.C(b0Var.c(bArrJ3.length, bArrJ3), "attestationObject");
        x0Var.C(Arrays.toString(this.f22147d), "transports");
        return x0Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.w(parcel, 2, this.f22144a.j());
        g1.w(parcel, 3, this.f22145b.j());
        g1.w(parcel, 4, this.f22146c.j());
        g1.E(parcel, 5, this.f22147d);
        g1.L(parcel, iK);
    }
}
