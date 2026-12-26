package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.protobuf.CodedOutputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lz0 implements Runnable {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10397a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f10398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f10401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f10402f;

    public /* synthetic */ lz0(nz0 nz0Var, String str, r2.h hVar, boolean z2, String str2, byte[] bArr) {
        this.f10399c = nz0Var;
        this.f10400d = str;
        this.f10402f = hVar;
        this.f10398b = z2;
        this.f10401e = str2;
        this.C = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x0298  */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        byte[] byteArray;
        x9.e4 e4Var;
        AtomicReference atomicReference;
        switch (this.f10397a) {
            case 0:
                nz0 nz0Var = (nz0) this.f10399c;
                String str = (String) this.f10400d;
                r2.h hVar = (r2.h) this.f10402f;
                boolean z2 = this.f10398b;
                String str2 = (String) this.f10401e;
                byte[] bArr = (byte[]) this.C;
                HttpURLConnection httpURLConnection2 = null;
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) URI.create(str).toURL().openConnection();
                        try {
                            Objects.requireNonNull(httpURLConnection);
                            wr0 wr0Var = new wr0(httpURLConnection, 6);
                            ExecutorService executorService = nz0Var.f11062a;
                            r2.m mVar = hVar.f31261c;
                            if (mVar != null) {
                                mVar.a(wr0Var, executorService);
                            }
                            httpURLConnection.setRequestProperty("User-Agent", nz0Var.f11063b);
                            int i4 = (int) nz0Var.f11064c;
                            httpURLConnection.setConnectTimeout(i4);
                            httpURLConnection.setReadTimeout(i4);
                            if (z2) {
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setRequestMethod("POST");
                                if (str2 != null) {
                                    httpURLConnection.setRequestProperty("Content-Type", str2);
                                }
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream.write(bArr);
                                    bufferedOutputStream.close();
                                } catch (Throwable th2) {
                                    try {
                                        bufferedOutputStream.close();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                        throw th2;
                                    }
                                }
                            }
                            int responseCode = httpURLConnection.getResponseCode();
                            InputStream inputStream = responseCode < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    if (inputStream == null) {
                                        byteArray = new byte[0];
                                        byteArrayOutputStream.close();
                                    } else {
                                        byte[] bArr2 = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                                        while (true) {
                                            int i10 = inputStream.read(bArr2);
                                            if (i10 != -1) {
                                                byteArrayOutputStream.write(bArr2, 0, i10);
                                            } else {
                                                byteArray = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                inputStream.close();
                                            }
                                        }
                                    }
                                    hVar.a(new mz0(responseCode, byteArray));
                                } catch (Throwable th4) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th4;
                                    } catch (Throwable th5) {
                                        th4.addSuppressed(th5);
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th6) {
                                if (inputStream == null) {
                                    throw th6;
                                }
                                try {
                                    inputStream.close();
                                    throw th6;
                                } catch (Throwable th7) {
                                    th6.addSuppressed(th7);
                                    throw th6;
                                }
                            }
                        } catch (SocketTimeoutException e10) {
                            e = e10;
                            httpURLConnection2 = httpURLConnection;
                            String message = e.getMessage();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 9);
                            sb2.append("Timeout: ");
                            sb2.append(message);
                            hVar.b(new TimeoutException(sb2.toString()));
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                                return;
                            }
                            return;
                        } catch (Throwable th8) {
                            th = th8;
                            httpURLConnection2 = httpURLConnection;
                            hVar.b(th);
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th9) {
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        throw th9;
                    }
                } catch (SocketTimeoutException e11) {
                    e = e11;
                } catch (Throwable th10) {
                    th = th10;
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                    return;
                }
                return;
            case 1:
                Pair pair = (Pair) this.f10400d;
                ((jw1) ((pv1) this.f10399c).f11755b.F).f(((Integer) pair.first).intValue(), (vz1) pair.second, (nz1) this.f10401e, (sz1) this.f10402f, (IOException) this.C, this.f10398b);
                return;
            case 2:
                String str3 = (String) this.f10401e;
                String str4 = (String) this.f10400d;
                com.google.android.gms.internal.measurement.v6 v6Var = (com.google.android.gms.internal.measurement.v6) this.f10402f;
                x9.c3 c3Var = (x9.c3) this.C;
                Bundle bundle = new Bundle();
                try {
                    try {
                        x9.h0 h0Var = c3Var.f35411d;
                        x9.j1 j1Var = (x9.j1) c3Var.f20791a;
                        if (h0Var == null) {
                            x9.t0 t0Var = j1Var.f35599f;
                            x9.j1.l(t0Var);
                            t0Var.f35750f.g("Failed to get user properties; not connected to service", str4, str3);
                            e4Var = j1Var.E;
                            x9.j1.j(e4Var);
                            e4Var.q0(v6Var, bundle);
                            return;
                        }
                        List<x9.c4> listP0 = h0Var.P0(str4, str3, this.f10398b, (x9.g4) this.f10399c);
                        Bundle bundle2 = new Bundle();
                        if (listP0 != null) {
                            for (x9.c4 c4Var : listP0) {
                                String str5 = c4Var.f35418e;
                                String str6 = c4Var.f35415b;
                                if (str5 != null) {
                                    bundle2.putString(str6, str5);
                                } else {
                                    Long l10 = c4Var.f35417d;
                                    if (l10 != null) {
                                        bundle2.putLong(str6, l10.longValue());
                                    } else {
                                        Double d10 = c4Var.C;
                                        if (d10 != null) {
                                            bundle2.putDouble(str6, d10.doubleValue());
                                        }
                                    }
                                }
                            }
                        }
                        try {
                            c3Var.M();
                            x9.e4 e4Var2 = j1Var.E;
                            x9.j1.j(e4Var2);
                            e4Var2.q0(v6Var, bundle2);
                            return;
                        } catch (RemoteException e12) {
                            e = e12;
                            bundle = bundle2;
                            x9.t0 t0Var2 = ((x9.j1) c3Var.f20791a).f35599f;
                            x9.j1.l(t0Var2);
                            t0Var2.f35750f.g("Failed to get user properties; remote exception", str4, e);
                            e4Var = ((x9.j1) c3Var.f20791a).E;
                            x9.j1.j(e4Var);
                            e4Var.q0(v6Var, bundle);
                            return;
                        } catch (Throwable th11) {
                            th = th11;
                            bundle = bundle2;
                            x9.e4 e4Var3 = ((x9.j1) c3Var.f20791a).E;
                            x9.j1.j(e4Var3);
                            e4Var3.q0(v6Var, bundle);
                            throw th;
                        }
                    } catch (RemoteException e13) {
                        e = e13;
                    }
                } catch (Throwable th12) {
                    th = th12;
                }
                break;
            default:
                AtomicReference atomicReference2 = (AtomicReference) this.f10399c;
                synchronized (atomicReference2) {
                    try {
                        try {
                            x9.c3 c3Var2 = (x9.c3) this.C;
                            x9.h0 h0Var2 = c3Var2.f35411d;
                            if (h0Var2 == null) {
                                x9.t0 t0Var3 = ((x9.j1) c3Var2.f20791a).f35599f;
                                x9.j1.l(t0Var3);
                                t0Var3.f35750f.h("(legacy) Failed to get user properties; not connected to service", null, (String) this.f10400d, (String) this.f10401e);
                                atomicReference2.set(Collections.EMPTY_LIST);
                                atomicReference2.notify();
                                return;
                            }
                            if (TextUtils.isEmpty(null)) {
                                atomicReference2.set(h0Var2.P0((String) this.f10400d, (String) this.f10401e, this.f10398b, (x9.g4) this.f10402f));
                            } else {
                                atomicReference2.set(h0Var2.d0(null, (String) this.f10400d, (String) this.f10401e, this.f10398b));
                            }
                            c3Var2.M();
                            atomicReference = (AtomicReference) this.f10399c;
                            atomicReference.notify();
                            return;
                        } catch (RemoteException e14) {
                            x9.t0 t0Var4 = ((x9.j1) ((x9.c3) this.C).f20791a).f35599f;
                            x9.j1.l(t0Var4);
                            t0Var4.f35750f.h("(legacy) Failed to get user properties; remote exception", null, (String) this.f10400d, e14);
                            ((AtomicReference) this.f10399c).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.f10399c;
                        }
                    } catch (Throwable th13) {
                        ((AtomicReference) this.f10399c).notify();
                        throw th13;
                    }
                }
                break;
        }
    }

    public /* synthetic */ lz0(pv1 pv1Var, Pair pair, nz1 nz1Var, sz1 sz1Var, IOException iOException, boolean z2) {
        this.f10399c = pv1Var;
        this.f10400d = pair;
        this.f10401e = nz1Var;
        this.f10402f = sz1Var;
        this.C = iOException;
        this.f10398b = z2;
    }

    public lz0(x9.c3 c3Var, String str, String str2, x9.g4 g4Var, boolean z2, com.google.android.gms.internal.measurement.v6 v6Var) {
        this.f10400d = str;
        this.f10401e = str2;
        this.f10399c = g4Var;
        this.f10398b = z2;
        this.f10402f = v6Var;
        this.C = c3Var;
    }

    public lz0(x9.c3 c3Var, AtomicReference atomicReference, String str, String str2, x9.g4 g4Var, boolean z2) {
        this.f10399c = atomicReference;
        this.f10400d = str;
        this.f10401e = str2;
        this.f10402f = g4Var;
        this.f10398b = z2;
        this.C = c3Var;
    }
}
